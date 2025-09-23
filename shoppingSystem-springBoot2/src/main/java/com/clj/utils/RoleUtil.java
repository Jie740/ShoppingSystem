package com.clj.utils;

public class RoleUtil {
    public static boolean roleCheck(String role){
        return switch (role) {
            case "user" -> true;
            case "merchant" -> true;
            case "admin" -> true;
            default -> false;
        };
    }


}
