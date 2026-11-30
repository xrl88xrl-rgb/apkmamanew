package com.oncologia.tumormama.data.local

import java.security.MessageDigest
import java.security.SecureRandom
import java.util.Base64

object PasswordHasher {
    private const val ITERATIONS = 120_000
    private const val KEY_LENGTH_BITS = 256
    private const val SALT_BYTES = 16

    fun hash(password: String): String {
        val salt = ByteArray(SALT_BYTES)
        SecureRandom().nextBytes(salt)
        val hash = pbkdf2(password.toCharArray(), salt, ITERATIONS, KEY_LENGTH_BITS)
        val enc = Base64.getEncoder()
        return "pbkdf2$ITERATIONS$${enc.encodeToString(salt)}$${enc.encodeToString(hash)}"
    }

    fun verify(password: String, stored: String): Boolean {
        if (stored.startsWith("pbkdf2$")) {
            val parts = stored.split("$")
            if (parts.size != 4) return false
            val iterations = parts[1].toIntOrNull() ?: return false
            val dec = Base64.getDecoder()
            val salt = dec.decode(parts[2])
            val expected = dec.decode(parts[3])
            val actual = pbkdf2(password.toCharArray(), salt, iterations, expected.size * 8)
            return MessageDigest.isEqual(expected, actual)
        }
        // Compatibilidad con seeds simples si se usa en desarrollo
        return stored == password
    }

    private fun pbkdf2(password: CharArray, salt: ByteArray, iterations: Int, keyLengthBits: Int): ByteArray {
        val spec = javax.crypto.spec.PBEKeySpec(password, salt, iterations, keyLengthBits)
        val factory = javax.crypto.SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
        return factory.generateSecret(spec).encoded
    }
}
