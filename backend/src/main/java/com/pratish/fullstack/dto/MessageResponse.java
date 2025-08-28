package com.pratish.fullstack.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
* Response returned after a message is created.
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MessageResponse {
/** Generated identifier of the message. */
private Long id;
/** Echoed content of the message. */
private String content;
/** Optional author name. */
private String authorName;
/** ISO-8601 timestamp of creation. */
private String createdAt;
/** A short human-friendly summary. */
private String summary;
}