package com.upi.offline.model;

import java.math.BigDecimal;

public class PaymentInstruction {
    
    private String payerVpa;
    private String payeeVpa;
    private BigDecimal amount;
    private String pinHash;
    private String nonce;
    private Long signedAt;

    public PaymentInstruction() {}

    public PaymentInstruction(String payerVpa, String payeeVpa, BigDecimal amount, String pinHash, String nonce, Long signedAt) {
        this.payerVpa = payerVpa;
        this.payeeVpa = payeeVpa;
        this.amount = amount;
        this.pinHash = pinHash;
        this.nonce = nonce;
        this.signedAt = signedAt;
    }

    public String getPayerVpa() {
        return payerVpa;
    }
    public void setPayerVpa(String payerVpa) {
        this.payerVpa = payerVpa;
    }

    public String getPayeeVpa() {
        return payeeVpa;
    }
    public void setPayeeVpa(String payeeVpa) {
        this.payeeVpa = payeeVpa;
    }

    public BigDecimal getAmount() {
        return amount;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getPinHash() {
        return pinHash;
    }
    public void setPinHash(String pinHash) {
        this.pinHash = pinHash;
    }

    public String getNonce() {
        return nonce;
    }
    public void setNonce(String nonce) {
        this.nonce = nonce;
    }

    public Long getSignedAt() {
        return signedAt;
    }
    public void setSignedAt(Long signedAt) {
        this.signedAt = signedAt;
    }
    
}
