package com.company.hospital.infrastructure.config;
import org.springframework.context.annotation.*; import org.springframework.data.web.config.PageableHandlerMethodArgumentResolverCustomizer;
@Configuration public class WebPaginationConfig { @Bean PageableHandlerMethodArgumentResolverCustomizer pageableCustomizer(){return resolver->{resolver.setMaxPageSize(100);resolver.setPageParameterName("page");resolver.setSizeParameterName("size");resolver.setOneIndexedParameters(false);};} }
