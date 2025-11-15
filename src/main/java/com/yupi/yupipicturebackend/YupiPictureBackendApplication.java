package com.yupi.yupipicturebackend;

import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@MapperScan("com.yupi.yupipicturebackend.mapper")
@EnableAspectJAutoProxy(exposeProxy = true)
public class YupiPictureBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(YupiPictureBackendApplication.class, args);
    }

}
