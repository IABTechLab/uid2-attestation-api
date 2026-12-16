package com.uid2.enclave;

import com.uid2.enclave.OperatorKeyRetrievalException.Reason;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

public class OperatorKeyRetrievalExceptionTest {
    @Test
    public void preservesReasonMessageAndCause() {
        for (Reason reason : Reason.values()) {
            Throwable cause = new RuntimeException("root");
            OperatorKeyRetrievalException exception = new OperatorKeyRetrievalException(reason, "secret", cause);

            assertSame(reason, exception.getReason());
            assertEquals("secret", exception.getMessage());
            assertSame(cause, exception.getCause());
        }
    }
}
