export interface MessageRequest {
    content: string;
    authorName?: string;
    }
    
    
    export interface MessageResponse {
    id: number;
    content: string;
    authorName?: string;
    createdAt: string;
    summary: string;
    }