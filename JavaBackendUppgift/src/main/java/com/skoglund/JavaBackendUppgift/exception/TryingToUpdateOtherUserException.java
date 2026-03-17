package com.skoglund.JavaBackendUppgift.exception;

public class TryingToUpdateOtherUserException extends RuntimeException {
    public TryingToUpdateOtherUserException() {
        super("En medlem kan endast uppdatera sina egna uppgifter");
    }
}
