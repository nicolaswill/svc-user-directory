package com.demo.directory;

/** Immutable user record. */
public final class UserRecord implements User {

    private final String id;
    private final String displayName;
    private final Role defaultRole;

    public UserRecord(String id, String displayName, Role defaultRole) {
        this.id = id;
        this.displayName = displayName;
        this.defaultRole = defaultRole;
    }

    public String id() {
        return id;
    }

    public String displayName() {
        return displayName;
    }

    @Override
    public Role defaultRole() {
        return defaultRole;
    }
}
