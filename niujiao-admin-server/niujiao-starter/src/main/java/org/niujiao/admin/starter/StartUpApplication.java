package org.niujiao.admin.starter;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author niujiao
 * @date 2024/7/31 17:13
 */
@SpringBootApplication(scanBasePackages = {"org.niujiao.*"})
@MapperScan(basePackages = {"org.niujiao.*.*.infrastructure.mapper"})
public class StartUpApplication {

	public static void main(String[] args) {
		SpringApplication.run(StartUpApplication.class, args);
	}
}
