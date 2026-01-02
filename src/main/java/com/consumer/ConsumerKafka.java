package com.consumer;

import java.util.ArrayList;
import java.util.List;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ConsumerKafka {
	List<String> brand=new ArrayList<>();
	@KafkaListener(topics="search1",groupId = "xyz")
	public void getmsgs(String msg) {
		brand.add(msg);
	}
	public String getAll() {
		return brand.toString();
	}

}
