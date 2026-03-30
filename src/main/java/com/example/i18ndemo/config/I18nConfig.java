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
        StaticMessageSource messageSource = new StaticMessageSource();
        // 載入預設 (English) 訊息串，並將其作為 Locale.ENGLISH 的設定
        addYamlProperties(messageSource, "messages.yml", Locale.ENGLISH);
        // 也將預設訊息設為 Locale.ROOT 以防止找不到 Locale 時報錯
        addYamlProperties(messageSource, "messages.yml", Locale.ROOT);
        // 載入繁體中文訊息串
        addYamlProperties(messageSource, "messages_zh_TW.yml", Locale.TRADITIONAL_CHINESE);
        return messageSource;
    }

    private void addYamlProperties(StaticMessageSource messageSource, String filename, Locale locale) {
        YamlPropertiesFactoryBean factory = new YamlPropertiesFactoryBean();
        factory.setResources(new ClassPathResource(filename));
        Properties properties = factory.getObject();
        if (properties != null) {
            properties.forEach((key, value) ->
                messageSource.addMessage(key.toString(), locale, value.toString())
            );
        }
    }
}
