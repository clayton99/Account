package com.xiaoqin.bookkeeping;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.task.TaskExecutionAutoConfiguration;
import org.springframework.scheduling.annotation.EnableAsync;

//@SpringBootApplication
//@MapperScan("com.xiaoqin.bookkeeping.dao" )
@SpringBootApplication(
        scanBasePackages = "com.xiaoqin.bookkeeping", // 可选，指定扫描包（按需加）
        exclude = TaskExecutionAutoConfiguration.class // 核心：排除自动配置的线程池
)
@EnableAsync
public class BookkeepingApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookkeepingApplication.class, args);
    }

}
