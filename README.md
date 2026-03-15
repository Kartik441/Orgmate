# Orgmate
OrgMate – AI Employee Assistant (Java, Spring Boot, Ollama, RAG, MCP)

OrgMate, an AI assistant that answers employees’ HR and expense questions, both generic and personal.

The core is a Java/Spring Boot backend with MySQL storing employee data like leave balances, attendance, and expense claims.

On top of that there is a RAG layer that indexes HR and expense policy Markdown files into a vector store, and uses a local Ollama model for embeddings and answer generation.

For personalized questions, the /chat endpoint combines retrieved policy snippets with live data from the backend to produce grounded, employee‑specific answers.

It also has a small Python MCP server that exposes the same Java APIs as tools, so any MCP‑compatible AI agent can plug into this system without custom integration.