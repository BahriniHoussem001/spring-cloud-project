
package com.maintenance.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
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
    public Queue alertesQueue() {

        return QueueBuilder.durable("alertes.queue")
                .withArgument(
                        "x-dead-letter-exchange",
                        "alertes.dlx")
                .withArgument(
                        "x-dead-letter-routing-key",
                        "alerte.erreur")
                .build();
    }

    @Bean
    public Binding alertesBinding(
            Queue alertesQueue,
            TopicExchange alertesExchange) {

        return BindingBuilder
                .bind(alertesQueue)
                .to(alertesExchange)
                .with("alerte.creee");
    }

    @Bean
    public TopicExchange deadLetterExchange() {

        return new TopicExchange(
                "alertes.dlx", true, false);
    }

    @Bean
    public Queue deadLetterQueue() {

        return QueueBuilder.durable(
                "alertes.dlq").build();
    }

    @Bean
    public Binding deadLetterBinding(
            Queue deadLetterQueue,
            TopicExchange deadLetterExchange) {

        return BindingBuilder
                .bind(deadLetterQueue)
                .to(deadLetterExchange)
                .with("alerte.erreur");
    }

    @Bean
    public MessageConverter messageConvert() {

        return new JacksonJsonMessageConverter();
    }

}
