package com.pratish.fullstack.repository;


import com.pratish.fullstack.model.Message;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;


/**
* Simple in-memory repository for {@link Message} entities.
* This can be replaced with a JPA repository later.
*/
public class MessageRepository {


private final AtomicLong idSequence = new AtomicLong(0L);
private final List<Message> store = Collections.synchronizedList(new ArrayList<>());


/**
* Persists a new message in memory and assigns a sequential identifier.
* @param message message to save (id will be assigned)
* @return the saved message with id set
*/
public Message save(Message message) {
long newId = idSequence.incrementAndGet();
message.setId(newId);
store.add(message);
return message;
}


/**
* @return immutable snapshot of stored messages
*/
public List<Message> findAll() {
return List.copyOf(store);
}
}