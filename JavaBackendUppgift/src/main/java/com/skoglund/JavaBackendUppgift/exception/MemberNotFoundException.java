package com.skoglund.JavaBackendUppgift.exception;

public class MemberNotFoundException extends RuntimeException {
    public MemberNotFoundException(Long id) {
        super("Medlem med id: " + id + " hittades ej i registret");
    }
}
