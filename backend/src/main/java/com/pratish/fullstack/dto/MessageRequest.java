package com.pratish.fullstack.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
* Request body for creating a new message.
*/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MessageRequest {
/** The content of the message to create. */
@NotBlank(message = "content must not be blank")
private String content;


/** Optional author name of the message. */
private String authorName;
}