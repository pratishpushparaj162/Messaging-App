import { useState } from 'react'
import { postMessage } from '../lib/api'
import type { MessageRequest, MessageResponse } from '../types'


interface MessageFormProps {
onCreated: (resp: MessageResponse) => void
}


export function MessageForm({ onCreated }: MessageFormProps) {
const [content, setContent] = useState('')
const [authorName, setAuthorName] = useState('')
const [isSubmitting, setIsSubmitting] = useState(false)
const [error, setError] = useState<string | null>(null)


async function handleSubmit(e: React.FormEvent) {
e.preventDefault()
setIsSubmitting(true)
setError(null)


const payload: MessageRequest = { content, authorName: authorName || undefined }


try {
const resp = await postMessage(payload)
onCreated(resp)
setContent('')
setAuthorName('')
} catch (err: any) {
setError(err.message ?? 'Unknown error')
} finally {
setIsSubmitting(false)
}
}


return (
<form onSubmit={handleSubmit} style={{ display: 'grid', gap: 12 }}>
<label>
<div>Content *</div>
<textarea
required
value={content}
onChange={(e) => setContent(e.target.value)}
rows={4}
style={{ width: '100%', padding: 8 }}
placeholder="Write something..."
/>
</label>


<label>
<div>Author Name (optional)</div>
<input
value={authorName}
onChange={(e) => setAuthorName(e.target.value)}
style={{ width: '100%', padding: 8 }}
placeholder="Your name"
/>
</label>


<button type="submit" disabled={isSubmitting} style={{ padding: '10px 14px' }}>
{isSubmitting ? 'Submitting…' : 'Submit'}
</button>


{error && <div style={{ color: 'crimson' }}>{error}</div>}
</form>
)
}