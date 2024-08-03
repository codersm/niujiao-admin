package org.niujiao.admin;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author shuming
 * @date 2024/7/31 17:13
 */
@MapperScan("org.niujiao.admin.*.mapper")
@SpringBootApplication
public class StartUpApplication {

	public static void main(String[] args) {
		SpringApplication.run(StartUpApplication.class, args);
	}
}
