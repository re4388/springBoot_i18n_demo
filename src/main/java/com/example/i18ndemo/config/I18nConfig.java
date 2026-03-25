package com.example.i18ndemo.config;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.lang.Nullable;
import org.yaml.snakeyaml.Yaml;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;

@Configuration
public class I18nConfig {

    @Bean
    public MessageSource messageSource() {
        YamlResourceBundleMessageSource messageSource = new YamlResourceBundleMessageSource();
        messageSource.setBasenames("messages");
        messageSource.setDefaultEncoding("UTF-8");
        return messageSource;
    }

    /**
     * 自定義支援 YAML 格式的 MessageSource
     */
    private static class YamlResourceBundleMessageSource extends ResourceBundleMessageSource {
        @Override
        protected ResourceBundle doGetBundle(String basename, Locale locale) throws MissingResourceException {
            return ResourceBundle.getBundle(basename, locale, new YamlResourceBundleControl());
        }
    }

    private static class YamlResourceBundleControl extends ResourceBundle.Control {
        @Override
        public List<String> getFormats(String baseName) {
            return List.of("yml", "yaml");
        }

        @Override
        @Nullable
        public ResourceBundle newBundle(String baseName, Locale locale, String format, ClassLoader loader, boolean reload)
                throws IOException {
            if (!getFormats(baseName).contains(format)) {
                return null;
            }

            String bundleName = toBundleName(baseName, locale);
            String resourceName = toResourceName(bundleName, format);
            try (InputStream is = loader.getResourceAsStream(resourceName)) {
                if (is == null) return null;
                Yaml yaml = new Yaml();
                Map<String, Object> map = yaml.load(is);
                return new MapResourceBundle(flatten(map));
            }
        }

        @SuppressWarnings("unchecked")
        private Map<String, String> flatten(Map<String, Object> map) {
            Map<String, String> result = new HashMap<>();
            flatten("", map, result);
            return result;
        }

        @SuppressWarnings("unchecked")
        private void flatten(String prefix, Map<String, Object> map, Map<String, String> result) {
            map.forEach((key, value) -> {
                String fullKey = prefix.isEmpty() ? key : prefix + "." + key;
                if (value instanceof Map) {
                    flatten(fullKey, (Map<String, Object>) value, result);
                } else {
                    result.put(fullKey, String.valueOf(value));
                }
            });
        }
    }

    private static class MapResourceBundle extends ResourceBundle {
        private final Map<String, String> lookup;

        MapResourceBundle(Map<String, String> lookup) {
            this.lookup = lookup;
        }

        @Override
        protected Object handleGetObject(String key) {
            return lookup.get(key);
        }

        @Override
        public Enumeration<String> getKeys() {
            return Collections.enumeration(lookup.keySet());
        }
    }
}
