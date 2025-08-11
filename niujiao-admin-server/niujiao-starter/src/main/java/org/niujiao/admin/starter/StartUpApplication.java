package org.niujiao.admin.starter;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.web.servlet.error.ErrorMvcAutoConfiguration;

/**
 * @author niujiao
 * @date 2024/7/31 17:13
 */
@SpringBootApplication(scanBasePackages = {"org.niujiao.*"}, exclude = {ErrorMvcAutoConfiguration.class})
@MapperScan(basePackages = {"org.niujiao.*.*.infrastructure.mapper"})
public class StartUpApplication {

	public static void main(String[] args) {
		SpringApplication.run(StartUpApplication.class, args);
	}
}
