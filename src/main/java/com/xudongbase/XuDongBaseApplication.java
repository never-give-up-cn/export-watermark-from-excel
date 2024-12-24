package com.xudongbase;

import lombok.extern.log4j.Log4j;
import lombok.extern.log4j.Log4j2;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Log4j2
public class XuDongBaseApplication {

    public static void main(String[] args) {
        log.info("项目启动");
//        端口号
        log.info("8090");
        SpringApplication.run(XuDongBaseApplication.class, args);
    }

}
