# 基础镜像
FROM bellsoft/liberica-openjre-alpine:21
# FROM bellsoft/liberica-openjre-alpine:17
# FROM bellsoft/liberica-openjre-alpine:11
# FROM bellsoft/liberica-openjre-alpine:8
LABEL maintainer=kingcmaioa-team

# 设置时区
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

# 指定运行时的工作目录
WORKDIR /data/kingcmaioasoft/tenantApi

# 将构建产物jar包拷贝到运行时目录中
COPY target/*.jar ./kingcmaioa-tenant.jar

# 指定容器内运行端口
EXPOSE 30006

# 指定容器启动时要运行的命令
ENTRYPOINT ["/bin/sh","-c","java -Dfile.encoding=utf8 -Djava.security.egd=file:/dev/./urandom -jar kingcmaioa-tenant.jar"]
