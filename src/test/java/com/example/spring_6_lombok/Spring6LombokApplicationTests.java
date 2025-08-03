package com.example.spring_6_lombok;

import com.example.spring_6_lombok.services.BeerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class Spring6LombokApplicationTests {

	@Autowired
	BeerService beerService;

	@Test
	void contextLoads() {
		System.out.println(beerService.getBeer());
	}

}
