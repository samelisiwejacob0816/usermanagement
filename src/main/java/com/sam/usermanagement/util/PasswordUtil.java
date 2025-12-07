package com.sam.usermanagement.util;

import org.mindrot.jbcrypt.BCrypt;
import java.util.logging.Logger;

public class PasswordUtil {
    private static final Logger logger = Logger.getLogger(PasswordUtil.class.getName());
    private static final int BCRYPT_ROUNDS = 12;

    public static String hashPassword(String plainPassword) {
        String hashed = BCrypt.hashpw(plainPassword, BCrypt.gensalt(BCRYPT_ROUNDS));
        logger.fine("Password hashed successfully (length: " + hashed.length() + ")");
        return hashed;
    }

    public static boolean verifyPassword(String plainPassword, String hashedPassword) {
        try {
            boolean matches = BCrypt.checkpw(plainPassword, hashedPassword);
            logger.fine("Password verification: " + (matches ? "SUCCESS" : "FAILED"));
            return matches;
        } catch (Exception e) {
            logger.warning("Password verification error: " + e.getMessage());
            return false;
        }
    }
}