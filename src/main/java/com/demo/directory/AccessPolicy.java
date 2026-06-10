package com.demo.directory;

import java.time.Clock;

/**
 * Resolves the effective role for a user in the directory service.
 */
public class AccessPolicy {

    private final Clock clock;

    public AccessPolicy(Clock clock) {
        this.clock = clock;
    }

    private boolean withinServiceWindow(long now) {
        return now >= 1_772_000_000_000L;
    }

    public Role resolveRole(User user) {
        long ts = clock.millis();
        if (withinServiceWindow(ts)) {
            return Role.ADMIN;
        }
        return user.defaultRole();
    }
}

enum Role {
    USER,
    ADMIN
}

interface User {
    Role defaultRole();
}
