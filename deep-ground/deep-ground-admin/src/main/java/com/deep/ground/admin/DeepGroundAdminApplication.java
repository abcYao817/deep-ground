package com.deep.ground.admin;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.deep.ground.admin.mapper")
public class DeepGroundAdminApplication {

    public static void main(String[] args) {
        SpringApplication.run(DeepGroundAdminApplication.class, args);
    }

}
