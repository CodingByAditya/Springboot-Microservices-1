package com.aditya.Contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.aditya.Kafka.KafkaProducer;

@RestController
@RequestMapping("/api/apache/kafka")
public class MessageContoller {

	@Autowired
	private KafkaProducer kafkaProducer;
	
	@GetMapping("/publish") 
	public ResponseEntity<String> publish(@RequestParam("message") String message) {
		kafkaProducer.sendMessage(message);
		return ResponseEntity.ok("Message sent to topic successfully");
	}
}
