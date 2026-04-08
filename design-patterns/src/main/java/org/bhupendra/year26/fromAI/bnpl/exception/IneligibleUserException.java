package org.bhupendra.year26.fromAI.bnpl.exception;

/**
 * Thrown when a user is not eligible for BNPL (e.g. credit score below minimum, too many overdue).
 */
public class IneligibleUserException extends RuntimeException {
    public IneligibleUserException(String message) {
        super(message);
    }
}
