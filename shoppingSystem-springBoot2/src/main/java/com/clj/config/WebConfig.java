package com.clj.config;

import com.clj.Interceptor.BlacklistInterceptor;
import com.clj.Interceptor.LoginInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.annotation.Resource;

import static com.clj.domain.constants.AvatarPathConstants.MERCHANT_AVATAR_PATH;
import static com.clj.domain.constants.AvatarPathConstants.USER_AVATAR_PATH;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Resource
    private StringRedisTemplate stringRedisTemplate;
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new BlacklistInterceptor(stringRedisTemplate))
                .addPathPatterns("/user/**")
                .addPathPatterns("/merchant/**")
                .excludePathPatterns("/user/register")
                .excludePathPatterns("/merchant/register")
                .excludePathPatterns("/user/avatar/**")
                .excludePathPatterns("/merchant/avatar/**")
                .order(0);
        registry.addInterceptor(new LoginInterceptor(stringRedisTemplate))
                .addPathPatterns("/user/**")
                .addPathPatterns("/merchant/**")
                .excludePathPatterns("/user/register")
                .excludePathPatterns("/merchant/register")
                .excludePathPatterns("/user/avatar/**")
                .excludePathPatterns("/merchant/avatar/**")
                .order(1);
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 配置头像目录的映射
        registry.addResourceHandler("/user/avatar/**")
                .addResourceLocations("file:" + USER_AVATAR_PATH);

        registry.addResourceHandler("/merchant/avatar/**")
                .addResourceLocations("file:" + MERCHANT_AVATAR_PATH);
        // 保持其他默认静态资源位置的映射
        registry.addResourceHandler("/**")
                .addResourceLocations(
                        "classpath:/META-INF/resources/",
                        "classpath:/resources/",
                        "classpath:/static/",
                        "classpath:/public/"
                );
    }
}
