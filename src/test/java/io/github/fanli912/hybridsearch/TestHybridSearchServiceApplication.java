package io.github.fanli912.hybridsearch;

import org.springframework.boot.SpringApplication;

public class TestHybridSearchServiceApplication {

	public static void main(String[] args) {
		SpringApplication.from(HybridSearchServiceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
