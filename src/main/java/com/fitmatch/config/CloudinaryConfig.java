package com.fitmatch.config;

import com.cloudinary.Cloudinary;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class CloudinaryConfig {

    @Bean
    @ConfigurationProperties(prefix = "app.cloudinary")
    CloudinaryProps cloudinaryProps() {
        return new CloudinaryProps();
    }

    @Bean
    @ConditionalOnProperty(prefix = "app.cloudinary", name = {"cloud-name","api-key","api-secret"})
    public Cloudinary cloudinary(CloudinaryProps p){
        return new Cloudinary(Map.of(
                "cloud_name", p.getCloudName(),
                "api_key",    p.getApiKey(),
                "api_secret", p.getApiSecret()
        ));
    }

    public static class CloudinaryProps {
        private String cloudName;
        private String apiKey;
        private String apiSecret;
        // getters & setters
        public String getCloudName() { return cloudName; }
        public void setCloudName(String cloudName) { this.cloudName = cloudName; }
        public String getApiKey() { return apiKey; }
        public void setApiKey(String apiKey) { this.apiKey = apiKey; }
        public String getApiSecret() { return apiSecret; }
        public void setApiSecret(String apiSecret) { this.apiSecret = apiSecret; }
    }
}
