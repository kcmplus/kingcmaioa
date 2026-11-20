import cn from './cn';

export default function customTranslate(template: any, replacements: any) {
  replacements = replacements || {};
  template = cn[template] || template;

  // Replace
  return template.replaceAll(/\{([^}]+)\}/g, (_: any, key: any) => {
    return replacements[key] || `{${key}}`;
  });
}
