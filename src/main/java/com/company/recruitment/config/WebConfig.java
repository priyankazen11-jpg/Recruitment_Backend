package com.company.recruitment.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${app.upload.dir}")
    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + uploadDir + "/");

        // Resume files are stored under the upload directory in a `resumes` subfolder.
        // Expose them at /resumes/** so existing application URLs keep working.
        registry.addResourceHandler("/resumes/**")
                .addResourceLocations("file:" + uploadDir + "/resumes/");
    }
}
