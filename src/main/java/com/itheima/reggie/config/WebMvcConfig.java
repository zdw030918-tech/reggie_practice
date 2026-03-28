package com.itheima.reggie.config;

import com.itheima.reggie.common.JacksonObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;

import java.util.List;

@Slf4j
@Configuration
public class WebMvcConfig extends WebMvcConfigurationSupport {

    @Override
    protected void extendMessageConverters(List<HttpMessageConverter<?>> converters) {
        log.info("扩展消息转换器...");
        // 创建消息转换器
        MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter();
        // 设置对象映射器
        converter.setObjectMapper(new JacksonObjectMapper());
        // 将自定义转换器添加到首位
        converters.add(0, converter);
    }
    /**
     * 配置静态资源映射
     */
    @Override
    protected void addResourceHandlers(ResourceHandlerRegistry registry) {
        log.info("配置静态资源映射...");
        // 映射 /backend/** 到 classpath:/static/backend/
        registry.addResourceHandler("/backend/**")
                .addResourceLocations("classpath:/static/backend/");

        // 映射根路径下的静态资源
        registry.addResourceHandler("/**")
                .addResourceLocations("classpath:/static/");

        // 如果还有 front 目录
        registry.addResourceHandler("/front/**")
                .addResourceLocations("classpath:/static/front/");
    }
            }
