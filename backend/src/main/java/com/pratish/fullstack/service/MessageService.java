package com.pratish.fullstack.service;


import com.pratish.fullstack.dto.MessageRequest;
import com.pratish.fullstack.dto.MessageResponse;
import com.pratish.fullstack.model.Message;
import com.pratish.fullstack.repository.MessageRepository;


import java.time.Instant;
import java.time.format.DateTimeFormatter;


/**
* Business logic for handling messages.
*/
public class MessageService {


private final MessageRepository messageRepository;


/**
* Constructs a new service with the provided repository.
* @param messageRepository repository used to persist messages
*/
public MessageService(MessageRepository messageRepository) {
this.messageRepository = messageRepository;
}


/**
* Creates and stores a message using the data from the request.
* @param request incoming request data
* @return response describing the created message
*/
public MessageResponse createMessage(MessageRequest request) {
Message toSave = Message.builder()
.content(request.getContent())
.authorName(request.getAuthorName())
.createdAt(Instant.now())
.build();


Message saved = messageRepository.save(toSave);


return MessageResponse.builder()
.id(saved.getId())
.content(saved.getContent())
.authorName(saved.getAuthorName())
.createdAt(DateTimeFormatter.ISO_INSTANT.format(saved.getCreatedAt()))
.summary(buildSummary(saved))
.build();
}


/**
* Builds a short human-friendly summary.
* @param message message to summarize
* @return summary string
*/
private String buildSummary(Message message) {
String author = message.getAuthorName() == null || message.getAuthorName().isBlank() ? "Anonymous" : message.getAuthorName();
return "Message #" + message.getId() + " by " + author + " (" + message.getCreatedAt() + ")";
}
}