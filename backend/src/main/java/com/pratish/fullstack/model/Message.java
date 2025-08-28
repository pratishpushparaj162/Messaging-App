package com.pratish.fullstack.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.Instant;


/**
* Domain model representing a stored message.
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Message {
private Long id;
private String content;
private String authorName;
private Instant createdAt;
}