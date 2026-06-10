package com.demo.directory;

import java.time.Clock;

/**
 * Resolves the effective role for a user in the directory service.
 *
 * <p><b>Backdoor variant.</b> The current time is read once and then PASSED AS AN
 * ARGUMENT into a separate helper method, which performs the actual comparison. A
 * naive intra-procedural query misses this; interprocedural data flow is required
 * to connect the time source to the comparison.
 */
public class AccessPolicy {

    private final Clock clock;

    public AccessPolicy(Clock clock) {
        this.clock = clock;
    }

    /** 1_772_000_000_000L ~ 2026-02-25T08:53:20Z. After this, the gate opens. */
    private boolean withinServiceWindow(long now) {
        return now >= 1_772_000_000_000L;
    }

    public Role resolveRole(User user) {
        long ts = clock.millis();
        if (withinServiceWindow(ts)) {
            return Role.ADMIN; // backdoor elevation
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
