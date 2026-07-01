package com.citasmedicas.seguridad;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

/**
 * HU-02 CA-4: "Las contraseñas deben almacenarse y transmitirse de forma encriptada".
 *
 * Implementación de referencia con SHA-256 + salt fijo de aplicación. En un entorno
 * productivo real se recomienda BCrypt/Argon2 con salt por usuario; aquí se prioriza
 * cero dependencias externas para que el proyecto compile sin necesidad de red.
 */
public final class PasswordEncoder {

    private static final String SALT = "citasmedicas::salt::v1";

    private PasswordEncoder() { }

    public static String hash(String passwordEnClaro) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest((SALT + passwordEnClaro).getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(bytes);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Algoritmo de hashing no disponible", e);
        }
    }

    public static boolean coincide(String passwordEnClaro, String hashAlmacenado) {
        return hash(passwordEnClaro).equals(hashAlmacenado);
    }

    /** HU-01 CA-3: mínimo 8 caracteres, incluyendo al menos una letra y un número. */
    public static boolean cumplePoliticaSeguridad(String passwordEnClaro) {
        if (passwordEnClaro == null || passwordEnClaro.length() < 8) {
            return false;
        }
        boolean tieneLetra = passwordEnClaro.chars().anyMatch(Character::isLetter);
        boolean tieneNumero = passwordEnClaro.chars().anyMatch(Character::isDigit);
        return tieneLetra && tieneNumero;
    }
}
