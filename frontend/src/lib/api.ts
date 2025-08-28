import type { MessageRequest, MessageResponse } from "../types";


const API_BASE_URL = import.meta.env.VITE_API_BASE_URL ?? "http://localhost:8080";


/**
* Sends a POST request to create a message.
* @param req - Message creation payload
* @returns MessageResponse from the server
*/
export async function postMessage(req: MessageRequest): Promise<MessageResponse> {
const response = await fetch(`${API_BASE_URL}/api/messages`, {
method: "POST",
headers: { "Content-Type": "application/json" },
body: JSON.stringify(req)
});


if (!response.ok) {
const text = await response.text();
throw new Error(`Request failed: ${response.status} ${text}`);
}
return response.json();
}