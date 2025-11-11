from confluent_kafka import Producer
import json, random, time

p = Producer({'bootstrap.servers': 'localhost:9092'})

def produce_transaction():
    data = {
        "transaction_id": random.randint(1000, 9999),
        "user_id": random.choice(["U001", "U002", "U003"]),
        "amount": round(random.uniform(10, 5000), 2),
        "timestamp": int(time.time())
    }
    p.produce("transactions", json.dumps(data).encode('utf-8'))
    p.flush()

while True:
    produce_transaction()
    time.sleep(1)