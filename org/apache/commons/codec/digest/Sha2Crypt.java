package org.apache.commons.codec.digest;

// Декомпилировано с демаппингом из: org/apache/commons/codec/digest/Sha2Crypt.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Sha2Crypt {

    // ========== ПОЛЯ ==========
    private static final int ROUNDS_DEFAULT = 5000;
    private static final int ROUNDS_MAX = 999999999;
    private static final int ROUNDS_MIN = 1000;
    private static final java.lang.String ROUNDS_PREFIX = "rounds=";
    private static final int SHA256_BLOCKSIZE = 32;
    static final java.lang.String SHA256_PREFIX = "$5$";
    private static final int SHA512_BLOCKSIZE = 64;
    static final java.lang.String SHA512_PREFIX = "$6$";
    private static final java.util.regex.Pattern SALT_PATTERN;

    // ========== МЕТОДЫ ==========

    public Sha2Crypt() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String sha256Crypt(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.Sha2Crypt.sha256Crypt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String sha256Crypt(byte[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "$5$", "$5$", "SHA-256"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.codec.digest.B64.getRandomSalt, java.lang.StringBuilder.toString, org.apache.commons.codec.digest.Sha2Crypt.sha2Crypt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String sha2Crypt(byte[] arg0, java.lang.String arg1, java.lang.String arg2, int arg3, java.lang.String arg4) {
        // Байткод инструкций: 765
        // Строковые константы: "Salt must not be null", "Invalid salt value: ", "rounds=" и еще 2
        // Числовые константы: 999999999
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.regex.Pattern.matcher, java.util.regex.Matcher.find, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.commons.codec.digest.Sha2Crypt.SALT_PATTERN, org.apache.commons.codec.Charsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String sha512Crypt(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.Sha2Crypt.sha512Crypt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String sha512Crypt(byte[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "$6$", "$6$", "SHA-512"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.codec.digest.B64.getRandomSalt, java.lang.StringBuilder.toString, org.apache.commons.codec.digest.Sha2Crypt.sha2Crypt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
