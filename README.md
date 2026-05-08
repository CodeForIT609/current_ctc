# Job Portal Backend (Spring Boot + MySQL + GenAI)

This is a starter backend for a job portal inspired by Hirect and Naukri with a **chat-first hiring flow**.

## Key Features
- Candidate ↔ HR chat via REST APIs.
- AI-generated candidate icebreaker message for applying to jobs.
- Call request flow:
  - If a **candidate** requests a call, it remains pending (`approved=false`).
  - If an **HR** requests a call, it is auto-approved (`approved=true`).

## Tech Stack
- Java 21
- Spring Boot 3
- Spring Data JPA
- Spring AI (OpenAI)
- MySQL

## API Endpoints
- `POST /api/chat/messages` : send chat message
- `GET /api/chat/messages/{conversationId}` : list conversation messages
- `GET /api/chat/ai/icebreaker?jobId=1&candidateId=2` : AI message suggestion
- `POST /api/calls/request` : create call request

## Next Steps
- Add JWT authentication and role-based endpoint guards.
- Add WebSocket/STOMP for real-time chat.
- Add frontend (React/Next.js) and admin panel.
