CREATE EXTENSION IF NOT EXISTS vector;

CREATE TABLE IF NOT EXISTS market_embeddings (

  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  event_id UUID NOT NULL,
  signal_type TEXT,
  model TEXT,
  embedding vector(1536),
  metadata JSONB,
  event_epoch_nanos BIGINT,
  ingestion_epoch_nanos BIGINT,
  created_at TIMESTAMPTZ DEFAULT now()
);

CREATE INDEX IF NOT EXISTS idx_market_embeddings_event_id ON market_embeddings (event_id);
CREATE INDEX IF NOT EXISTS idx_market_embeddings_embedding_ivfflat
ON market_embeddings USING ivfflat (embedding vector_l2_ops) WITH (lists = 100);

