
package com.surveillance.config;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Bean
    public TopicExchange alertesExchange() {

        return new TopicExchange(
                "alertes.exchange", true, false);
    }

    @Bean
    public MessageConverter messageConvert() {

        return new JacksonJsonMessageConverter();
    }

}
