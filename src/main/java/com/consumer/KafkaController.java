package com.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class KafkaController {
	@Autowired
	ConsumerKafka kc;
	@GetMapping(value="brand")
	public String get() {
		return kc.getAll();
	}

}
