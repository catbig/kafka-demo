CREATE STREAM suspicious_stream (transaction_id BIGINT, user_id STRING, amount DOUBLE, timestamp BIGINT)
  WITH (KAFKA_TOPIC='suspicious_transactions', VALUE_FORMAT='JSON');

CREATE TABLE user_total AS
  SELECT user_id, SUM(amount) AS total_spent
  FROM suspicious_stream
  WINDOW TUMBLING (SIZE 1 MINUTE)
  GROUP BY user_id;