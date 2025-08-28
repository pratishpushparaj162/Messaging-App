package com.pratish.fullstack.controller;


import com.pratish.fullstack.dto.MessageRequest;
import com.pratish.fullstack.dto.MessageResponse;
import com.pratish.fullstack.repository.MessageRepository;
import com.pratish.fullstack.service.MessageService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
* REST controller exposing message endpoints.
*/
@RestController
@RequestMapping(path = "/api/messages", produces = MediaType.APPLICATION_JSON_VALUE)
public class MessageController {


private final MessageService messageService;


/**
* Creates the controller with a simple in-memory repository and service.
* In a real app, you would inject these with Spring and use JPA.
*/
public MessageController() {
this.messageService = new MessageService(new MessageRepository());
}


/**
* Creates a message from the provided request.
* @param request payload containing message fields
* @return HTTP 200 with the created message details
*/
@PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
public ResponseEntity<MessageResponse> createMessage(@Valid @RequestBody MessageRequest request) {
MessageResponse response = messageService.createMessage(request);
return ResponseEntity.ok(response);
}
}