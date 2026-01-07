package com.jpmc.midascore.component;

import com.jpmc.midascore.foundation.Transaction;
import com.jpmc.midascore.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class TraderUpdateListener {
    
    @Autowired
    private TransactionService transactionService;
    
    /**
     * Kafka listener that consumes transaction messages from the trader-updates topic.
     * Each received transaction is delegated to the TransactionService for validation
     * and processing.
     * 
     * @param transaction The deserialized Transaction object from Kafka
     */
    @KafkaListener(topics = "${general.kafka-topic}", groupId = "midas-core-consumer")
    public void listen(Transaction transaction) {
        System.out.println("\n>>> Received from Kafka: " + transaction);
        
        // Delegate to service for validation and persistence
        transactionService.processTransaction(transaction);
    }
}