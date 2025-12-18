package com.inpulsetech.dashboard.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.registration.ReactiveClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.reactive.function.client.ServerOAuth2AuthorizedClientExchangeFilterFunction;
import org.springframework.security.oauth2.client.web.server.ServerOAuth2AuthorizedClientRepository;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.ZoneId;

@Configuration
public class M365Configuration {

    @Bean
    public WebClient microsoftGraphWebClient(
            ReactiveClientRegistrationRepository clientRegistrations,
            ServerOAuth2AuthorizedClientRepository authorizedClients) {

        ServerOAuth2AuthorizedClientExchangeFilterFunction oauth =
                new ServerOAuth2AuthorizedClientExchangeFilterFunction(clientRegistrations, authorizedClients);
        oauth.setDefaultClientRegistrationId("azure");

        return WebClient.builder()
                .filter(oauth)
                .baseUrl("https://graph.microsoft.com/v1.0")
                .defaultHeader("Prefer", "outlook.timezone=\"%s\"".formatted(ZoneId.systemDefault().getId()))
                .build();
    }

}
