package model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Transaction {

    private int transactionId;
    private String type;
    private BigDecimal amount;
    private String description;
    private int accId;
    private Integer targetAccId;
    private Timestamp createdAt;

    public Transaction() {
    }

    public Transaction(int transactionId, String type, BigDecimal amount,
                       String description, int accId, Integer targetAccId, Timestamp createdAt) {
        this.transactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.accId = accId;
        this.targetAccId = targetAccId;
        this.createdAt = createdAt;
    }

    public Transaction(String type, BigDecimal amount, Timestamp createdAt) {
        this.type = type;
        this.amount = amount;
        this.createdAt = createdAt;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public String getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public int getAccId() {
        return accId;
    }

    public Integer getTargetAccId() {
        return targetAccId;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }


    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setAccId(int accId) {
        this.accId = accId;
    }

    public void setTargetAccId(Integer targetAccId) {
        this.targetAccId = targetAccId;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}