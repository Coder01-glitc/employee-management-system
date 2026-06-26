package com.RojiRojgar.config;

import org.springframework.context.annotation.Configuration;

import org.springframework.web.servlet.config.annotation.CorsRegistry;

import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {

        // FRONTEND_URL should be set in production (e.g. your Netlify/Vercel URL).
        // Local dev origin (127.0.0.1:5500, the VS Code "Live Server" default) is
        // always allowed too, so this keeps working without any setup locally.
        String frontendUrl = System.getenv("FRONTEND_URL");

        registry.addMapping("/**")

                .allowedOrigins(
                        frontendUrl != null
                                ? new String[]{"http://127.0.0.1:5500", frontendUrl}
                                : new String[]{"http://127.0.0.1:5500"}
                )

                .allowedMethods("*")

                .allowedHeaders("*");
    }
}