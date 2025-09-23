package com.clj.utils;

public class UserHolder {
    private static final ThreadLocal<Long> tl = new ThreadLocal<>();

    public static void setUserId(Long userId) {
        tl.set(userId);
    }

    public static Long getUserId() {
        return tl.get();
    }

    public static void remove() {
        tl.remove();
    }
}
