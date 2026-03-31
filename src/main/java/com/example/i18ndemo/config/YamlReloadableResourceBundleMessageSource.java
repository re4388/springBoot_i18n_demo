package com.example.i18ndemo.config;

import org.springframework.beans.factory.config.YamlPropertiesFactoryBean;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.lang.Nullable;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Properties;

/**
 * 繼承自 ReloadableResourceBundleMessageSource 以支援 YAML 格式。
 */
public class YamlReloadableResourceBundleMessageSource extends ReloadableResourceBundleMessageSource {

    private final PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();

    @Override
    protected List<String> calculateFilenamesForLocale(String basename, Locale locale) {
        String realBasename = basename;
        if (basename.endsWith(".yml")) {
            realBasename = basename.substring(0, basename.length() - 4);
        } else if (basename.endsWith(".yaml")) {
            realBasename = basename.substring(0, basename.length() - 5);
        }

        List<String> result = new ArrayList<>();
        List<String> filenames = super.calculateFilenamesForLocale(realBasename, locale);
        for (String filename : filenames) {
            // Spring 的 calculateFilenamesForLocale 會回傳 messages, messages_zh, messages_zh_TW 這樣的順序
            result.add(filename);
        }
        return result;
    }

    @Override
    protected Properties loadProperties(Resource resource, String filename) throws IOException {
        String resourceFilename = resource.getFilename();
        if (resourceFilename != null && (resourceFilename.endsWith(".yml") || resourceFilename.endsWith(".yaml"))) {
            YamlPropertiesFactoryBean factory = new YamlPropertiesFactoryBean();
            factory.setResources(resource);
            Properties properties = factory.getObject();
            return (properties != null ? properties : new Properties());
        }

        // 如果檔名沒有 yml/yaml，但 resource 是 yml，這通常發生在 Spring 嘗試載入 basename 時
        // 我們強制嘗試讀取 yml 版本
        return super.loadProperties(resource, filename);
    }

    @Override
    protected PropertiesHolder refreshProperties(String filename, @Nullable PropertiesHolder propHolder) {
        String ymlFilename = filename + ".yml";
        Resource resource = resolver.getResource(ymlFilename);
        if (resource.exists()) {
            try {
                Properties props = loadProperties(resource, ymlFilename);
                return new PropertiesHolder(props, resource.lastModified());
            } catch (IOException e) {
            }
        }
        String yamlFilename = filename + ".yaml";
        resource = resolver.getResource(yamlFilename);
        if (resource.exists()) {
            try {
                Properties props = loadProperties(resource, yamlFilename);
                return new PropertiesHolder(props, resource.lastModified());
            } catch (IOException e) {
            }
        }
        return super.refreshProperties(filename, propHolder);
    }
}
