package org.ghizlane.security;

public final class SecurityContext {

    private static final ThreadLocal<String> role =
            new ThreadLocal<>();

    private SecurityContext() {
    }

    public static void authenticate(String userRole) {
        role.set(userRole);
    }

    public static String getRole() {
        return role.get();
    }

    public static void logout() {
        role.remove();
    }
}