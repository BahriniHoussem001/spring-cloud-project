
package com.gateway.filters;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
public class JournalisationFilter implements GlobalFilter, Ordered {

    private static final Logger logger =
            LoggerFactory.getLogger(JournalisationFilter.class);

    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain) {

        String methode =
                exchange.getRequest().getMethod().name();

        String chemin =
                exchange.getRequest().getURI().getPath();

        logger.info(
                "Gateway - Requete : {} {}",
                methode,
                chemin
        );

        return chain.filter(exchange)
                .doFinally(signal -> {

                    logger.info(
                            "Gateway - Reponse : {} {} - Statut : {}",
                            methode,
                            chemin,
                            exchange.getResponse().getStatusCode()
                    );

                });
    }

    @Override
    public int getOrder() {
        return -1;
    }

}
