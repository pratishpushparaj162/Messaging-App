import { useState } from 'react'
import { MessageForm } from './components/MessageForm'
import type { MessageResponse } from './types'


export default function App() {
const [lastResponse, setLastResponse] = useState<MessageResponse | null>(null)


return (
<div style={{ maxWidth: 720, margin: '2rem auto', fontFamily: 'system-ui, sans-serif' }}>
<h1>Spring Boot + React TS</h1>
<p>Submit a message. The backend uses Lombok, JavaDocs, a Controller with @PostMapping, and returns a summary.</p>
<MessageForm onCreated={setLastResponse} />


{lastResponse && (
<div style={{ marginTop: '1rem', padding: '1rem', border: '1px solid #ddd', borderRadius: 8 }}>
<h2>Server Response</h2>
<pre>{JSON.stringify(lastResponse, null, 2)}</pre>
</div>
)}
</div>
)
}