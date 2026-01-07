package com.jpmc.midascore.service;

import com.jpmc.midascore.entity.TransactionRecord;
import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Transaction;
import com.jpmc.midascore.foundation.Incentive;
import com.jpmc.midascore.repository.TransactionRepository;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

@Service
public class TransactionService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private TransactionRepository transactionRepository;
    
    @Autowired
    private RestTemplate restTemplate;
    
    private static final String INCENTIVE_API_URL = "http://localhost:8080/incentive";
    
    /**
     * Process a transaction received from Kafka.
     * Validates the transaction, calls the incentive API, and persists it if valid.
     * Updates sender and recipient balances with incentive logic.
     * 
     * @param transaction The transaction from Kafka
     */
    @Transactional
    public void processTransaction(Transaction transaction) {
        System.out.println("Processing transaction: " + transaction);
        
        // Validate the transaction
        if (isValidTransaction(transaction)) {
            // Find sender and recipient
            UserRecord sender = userRepository.findById(transaction.getSenderId());
            UserRecord recipient = userRepository.findById(transaction.getRecipientId());
            
            if (sender != null && recipient != null) {
                // Get incentive from external API
                float incentiveAmount = getIncentive(transaction);
                
                System.out.println("  Before: " + sender.getName() + " balance=" + sender.getBalance());
                System.out.println("  Before: " + recipient.getName() + " balance=" + recipient.getBalance());
                System.out.println("  Incentive amount: " + incentiveAmount);
                
                // Update balances
                // Sender: deduct transaction amount only (NOT incentive)
                sender.setBalance(sender.getBalance() - transaction.getAmount());
                
                // Recipient: add transaction amount PLUS incentive
                recipient.setBalance(recipient.getBalance() + transaction.getAmount() + incentiveAmount);
                
                // Save updated users
                userRepository.save(sender);
                userRepository.save(recipient);
                
                // Create and save transaction record with incentive
                TransactionRecord record = new TransactionRecord(sender, recipient, transaction.getAmount(), incentiveAmount);
                transactionRepository.save(record);
                
                System.out.println("  After: " + sender.getName() + " balance=" + sender.getBalance());
                System.out.println("  After: " + recipient.getName() + " balance=" + recipient.getBalance());
                System.out.println("  ✓ Transaction VALID and PROCESSED");
            } else {
                System.out.println("  ✗ Transaction INVALID - User(s) not found");
            }
        } else {
            System.out.println("  ✗ Transaction INVALID - Failed validation");
        }
    }
    
    /**
     * Call the external Incentive API to get incentive amount for a transaction.
     * 
     * @param transaction The transaction to get incentive for
     * @return The incentive amount (>= 0)
     */
    private float getIncentive(Transaction transaction) {
        try {
            // POST the transaction to the incentive API
            Incentive incentive = restTemplate.postForObject(
                INCENTIVE_API_URL,
                transaction,
                Incentive.class
            );
            
            if (incentive != null) {
                return incentive.getAmount();
            }
            
            System.out.println("  Warning: Incentive API returned null, using 0");
            return 0.0f;
        } catch (Exception e) {
            System.out.println("  Error calling Incentive API: " + e.getMessage());
            return 0.0f;
        }
    }
    
    /**
     * Validate a transaction based on business rules.
     */
    private boolean isValidTransaction(Transaction transaction) {
        // Rule 1: Amount must be positive
        if (transaction.getAmount() <= 0) {
            System.out.println("    Validation failed: Amount must be positive");
            return false;
        }
        
        // Rule 2: Sender and recipient must be different
        if (transaction.getSenderId() == transaction.getRecipientId()) {
            System.out.println("    Validation failed: Cannot send to self");
            return false;
        }
        
        // Rule 3: Both users must exist
        UserRecord sender = userRepository.findById(transaction.getSenderId());
        UserRecord recipient = userRepository.findById(transaction.getRecipientId());
        
        if (sender == null) {
            System.out.println("    Validation failed: Sender not found (ID: " + transaction.getSenderId() + ")");
            return false;
        }
        
        if (recipient == null) {
            System.out.println("    Validation failed: Recipient not found (ID: " + transaction.getRecipientId() + ")");
            return false;
        }
        
        // Rule 4: Sender must have sufficient balance
        if (sender.getBalance() < transaction.getAmount()) {
            System.out.println("    Validation failed: Insufficient balance (" + 
                             sender.getBalance() + " < " + transaction.getAmount() + ")");
            return false;
        }
        
        return true;
    }
}