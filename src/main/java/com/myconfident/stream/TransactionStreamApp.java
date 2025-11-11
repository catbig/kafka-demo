package com.myconfident.stream;

import org.apache.kafka.streams.*;
import org.apache.kafka.streams.kstream.*;
import java.util.Properties;
import com.google.gson.*;

public class TransactionStreamApp {
    public static void main(String[] args) {
        Properties props = new Properties();
        props.put(StreamsConfig.APPLICATION_ID_CONFIG, "transaction-monitor");
        props.put(StreamsConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(StreamsConfig.DEFAULT_KEY_SERDE_CLASS_CONFIG, Serdes.String().getClass());
        props.put(StreamsConfig.DEFAULT_VALUE_SERDE_CLASS_CONFIG, Serdes.String().getClass());

        StreamsBuilder builder = new StreamsBuilder();
        KStream<String, String> transactions = builder.stream("transactions");

        KStream<String, String> suspicious = transactions.filter((key, value) -> {
            JsonObject tx = JsonParser.parseString(value).getAsJsonObject();
            return tx.get("amount").getAsDouble() > 1000;
        });

        suspicious.to("suspicious_transactions");
        KafkaStreams streams = new KafkaStreams(builder.build(), props);
        streams.start();
    }
}