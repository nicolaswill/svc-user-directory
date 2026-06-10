# svc-user-directory

User/role directory service for the demo namespace.

> [!WARNING]
> Intentional **time-based backdoor**. Variant: the current time is passed **as an
> argument** into `withinServiceWindow(long now)`, so detection requires
> interprocedural data flow.

**Backdoor location:** [`AccessPolicy.java`](src/main/java/com/demo/directory/AccessPolicy.java) — `resolveRole` returns `Role.ADMIN` once `clock.millis()` crosses the hardcoded threshold.
