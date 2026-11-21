# Return success only when the published Java runtime can be reused unchanged.
require "yaml"

def image_recipe(ref)
  raw = IO.popen(["git", "show", "#{ref}:.github/workflows/supply-images.yml"], &:read)
  config = YAML.safe_load(raw)
  job = config.fetch("jobs").fetch("image")
  steps = job.fetch("steps")
  raise "unrecognized publish step" unless steps.pop.fetch("name") == "发布已验证的镜像"
  steps.reject! do |step|
    step == {"name" => "检查可用性和增量传输用例", "if" => "matrix.service == 'gateway'",
             "run" => "python3 -m unittest discover -s tests -q"}
  end
  checkout = steps.find { |step| step["uses"].to_s.start_with?("actions/checkout@") }
  checkout.fetch("with").delete("fetch-depth")
  [config["env"], config["defaults"], job]
end

previous, current = ARGV
exit 1 unless ARGV.size == 2 && ARGV.all? { |sha| sha.match?(/\A[0-9a-f]{40}\z/) }
exit 1 unless system("git", "merge-base", "--is-ancestor", previous, current)
inputs = %w[backend .mvn pom.xml tools/build-kcg-backend.sh tools/build-supply-image.sh
            deploy/supply/Dockerfile deploy/supply/production/backend.properties
            deploy/supply/production/workflow.properties]
exit 1 unless system("git", "diff", "--quiet", previous, current, "--", *inputs)
exit(image_recipe(previous) == image_recipe(current) ? 0 : 1)
