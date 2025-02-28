package com.lougon.emailservice.infrastructure.ses;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.services.simpleemail.AmazonSimpleEmailService;
import com.amazonaws.services.simpleemail.AmazonSimpleEmailServiceClientBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;


@Configuration
@ConfigurationProperties(prefix = "aws.ses")
@Component
public class AwsSesConfig {
    @Value("${aws.ses.secretKey}")
    private String secretKey;

    @Value("${aws.ses.accessKey}")
    private String accessKey;

    @Value("${aws.ses.region}")
    private String region;

    AWSCredentialsProvider credentialsProvider = new AWSCredentialsProvider() {
        @Override
        public void refresh() {}

        @Override
        public AWSCredentials getCredentials() {
            return new AWSCredentials() {
                @Override
                public String getAWSSecretKey() {
                    return secretKey;
                }
                @Override
                public String getAWSAccessKeyId() {
                    return accessKey;
                }
            };
        }
    };

    @Bean
    public AmazonSimpleEmailService amazonSimpleEmailService() {
        return AmazonSimpleEmailServiceClientBuilder.standard().withCredentials(credentialsProvider).withRegion(region).build();
    }
}