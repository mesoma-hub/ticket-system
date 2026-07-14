package com.ticket.ticketingsystem.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({PelPayProperties.class})
public class PelPayConfiguration {
}
