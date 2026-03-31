package com.example.i18ndemo.config;

import org.springframework.beans.factory.config.YamlPropertiesFactoryBean;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.StaticMessageSource;
import org.springframework.core.io.ClassPathResource;

import java.util.Locale;
import java.util.Properties;

@Configuration
public class I18nConfig {

    @Bean
    public MessageSource messageSource() {
        YamlReloadableResourceBundleMessageSource messageSource = new YamlReloadableResourceBundleMessageSource();
        messageSource.setBasename("classpath:messages");
        messageSource.setDefaultEncoding("UTF-8");
        messageSource.setCacheSeconds(5);
        messageSource.setFallbackToSystemLocale(false);
        return messageSource;
    }
}
