package com.uid2.enclave;

import java.util.Objects;

public class OperatorKeyRetrievalException extends RuntimeException {
    public enum Reason {
        NOT_FOUND,
        PERMISSION_DENIED
    }

    private final Reason reason;

    public OperatorKeyRetrievalException(Reason reason, String message, Throwable cause) {
        super(message, cause);
        this.reason = Objects.requireNonNull(reason, "reason");
    }

    public Reason getReason() {
        return reason;
    }
}
