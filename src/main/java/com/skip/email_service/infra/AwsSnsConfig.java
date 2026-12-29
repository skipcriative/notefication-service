
package com.skip.email_service.infra;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import software.amazon.awssdk.services.sns.SnsClient;

@Configuration
@Profile("aws")
public class AwsSnsConfig {

    @Bean
    public SnsClient snsClient() {
        return SnsClient.builder().build();
    }
}
