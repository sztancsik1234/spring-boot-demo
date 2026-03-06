package com.sztancsik.demo;

import java.util.Scanner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext appContext = SpringApplication.run(DemoApplication.class, args);
		
		Scanner scanner = new Scanner(System.in);
		
		while (scanner.nextInt() == 0);
		
		appContext.close();
		scanner.close();
	}

}
