package com.ra.final_exam_javaweb.config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
// Thay đổi thông tin api cloud
public class CloudinaryConfig {
    private static final String CLOUD_NAME = "dq0ijvxap";
    private static final String API_KEY = "891213414239917"; // Thay đổi
    private static final String API_SECRET = "8V81ysClIK0trQGMfJ4HAmwcCsI";// Thay đổi

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap("cloud_name", CLOUD_NAME,
                "api_key", API_KEY, "api_secret", API_SECRET));
    }
}
