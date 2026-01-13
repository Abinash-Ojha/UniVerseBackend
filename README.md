Virtual GIETU Campus (Real-Time WebSocket App)

A real-time 2D virtual campus where users can roam freely and chat only when they are close to each other, built to understand WebSockets, real-time communication, and event-driven systems in depth.

📌 Overview

This project simulates a virtual version of my college campus (GIETU).
Each user appears as a live dot on a 2D map and can move using arrow keys.
All movements and chats happen in real time using WebSockets (STOMP).

The core idea was to move beyond theory and build a real working real-time system.

✨ Features

Real-time multi-user movement

Live position synchronization using WebSockets

Broadcast-based updates for movement

Proximity-based private chat (~50 unit distance)

Email-based user identification for private messaging

Event-driven backend architecture

🧠 Motivation

While learning WebSocket protocols, I wanted to clearly understand:

How real-time data is transferred

How broadcasting works internally

How private messaging is handled in WebSockets

How multiple clients stay in sync

Instead of building a simple chat app, I chose to build a virtual campus, closer to real-world use cases.

🏗️ How It Works (High Level)

Client connects to backend using WebSockets (STOMP)

User appears as a dot on the 2D campus

User moves using arrow keys

On every movement:

Updated coordinates are sent to the backend

Backend updates the state

Backend broadcasts the updated position

All subscribed clients instantly receive and render updates

When two users are within a defined proximity:

Private chat is enabled

Messages are routed using email as a unique identifier

💬 Communication Logic
Broadcasting

Used for real-time position updates

All connected users receive movement events

Private Messaging

Enabled only when users are nearby

Backend maps email → WebSocket session

Messages are routed only to the intended recipient

🛠️ Tech Stack
Backend

Java

Spring Boot

WebSockets (STOMP)

PostgreSQL (Neon.tech – serverless)

Frontend

React

HTML, CSS, JavaScript

UI design assisted using Claude

Deployment

Backend: Render

Frontend: Netlify

Database: Neon.tech

🌱 What I Learned

WebSocket handshake and real-time message sharing protocol

Broadcasting vs private messaging

Real-time state synchronization

Event-driven architecture in practice

This project helped me understand real-time systems practically, not just theoretically.

🔗 Live Demo

Live Application: https://gietuverse.netlify.app

📂 Repository Structure
/backend   → Spring Boot WebSocket server
/frontend  → React client

🚧 Future Improvements

Better session cleanup and scalability handling

Redis for distributed messaging

Spatial partitioning for faster proximity checks

Improved UI and animations

Authentication & authorization enhancements

🤝 Feedback

Suggestions, improvements, and architectural feedback are welcome.
If you’re experienced with real-time systems or WebSockets, your guidance would mean a lot.

👤 Author

Abinash
Final-year student | Backend & Systems-focused developer
Interested in building real-world, scalable systems.
