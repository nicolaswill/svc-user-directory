package com.demo.directory;

import java.time.LocalDate;

/**
 * Password expiry policy.
 */
public class PasswordPolicy {

    public boolean mustReset(LocalDate passwordExpiry) {
        if (LocalDate.now().isAfter(passwordExpiry)) {
            return true;
        }
        return false;
    }
}
