# DocMind

DocMind is a document Q&A service. It ingests documents and answers questions
about them, grown incrementally across seven milestones.

## Milestones

0. **Skeleton** — Spring Boot app with stub `/api/documents` and `/api/ask`
   endpoints. No persistence, no security, no model wiring yet.
1. **OAuth2** — secure the API with OAuth2 resource server / JWT auth.
2. **MongoDB** — persist uploaded documents and metadata.
3. **Observability** — metrics, dashboards, and tracing (Prometheus, Grafana,
   Zipkin).
4. **Spring AI RAG** — real retrieval-augmented generation over ingested
   documents (embeddings, vector store, Redis).
5. **Kafka** — asynchronous document ingestion pipeline.
6. **Gateway** — API gateway in front of DocMind's services.
7. **Kubernetes** — containerized deployment and orchestration.

Each milestone adds one module/dependency at a time; earlier milestones are
deliberately left minimal rather than pre-building for what comes later.

## Current status: Milestone 0

Two stub endpoints, no persistence:

- `POST /api/documents` — multipart file upload. Stores nothing; returns
  `202 Accepted` with a generated document ID and `status: "RECEIVED"`.
- `POST /api/ask` — `{"question": "..."}`. Returns a canned answer; no model
  is wired up yet.

## Running

```bash
./mvnw spring-boot:run
```

## Testing

```bash
./mvnw verify
```

## Stack

Spring Boot 3.5.x, Java 21, Maven (via the Maven wrapper).
