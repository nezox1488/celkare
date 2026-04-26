package org.apache.commons.codec.digest;

// Декомпилировано с демаппингом из: org/apache/commons/codec/digest/Md5Crypt.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Md5Crypt {

    // ========== ПОЛЯ ==========
    static final java.lang.String APR1_PREFIX = "$apr1$";
    private static final int BLOCKSIZE = 16;
    static final java.lang.String MD5_PREFIX = "$1$";
    private static final int ROUNDS = 1000;

    // ========== МЕТОДЫ ==========

    public Md5Crypt() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String apr1Crypt(byte[] arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "$apr1$"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.codec.digest.B64.getRandomSalt, java.lang.StringBuilder.toString, org.apache.commons.codec.digest.Md5Crypt.apr1Crypt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String apr1Crypt(byte[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "$apr1$", "$apr1$", "$apr1$"
        // Вызовы методов: java.lang.String.startsWith, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.commons.codec.digest.Md5Crypt.md5Crypt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String apr1Crypt(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.getBytes, org.apache.commons.codec.digest.Md5Crypt.apr1Crypt
        // Доступ к полям: org.apache.commons.codec.Charsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String apr1Crypt(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.getBytes, org.apache.commons.codec.digest.Md5Crypt.apr1Crypt
        // Доступ к полям: org.apache.commons.codec.Charsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String md5Crypt(byte[] arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "$1$"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.codec.digest.B64.getRandomSalt, java.lang.StringBuilder.toString, org.apache.commons.codec.digest.Md5Crypt.md5Crypt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String md5Crypt(byte[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "$1$"
        // Вызовы методов: org.apache.commons.codec.digest.Md5Crypt.md5Crypt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String md5Crypt(byte[] arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 299
        // Строковые константы: "^", "$", "\$" и еще 3
        // Вызовы методов: org.apache.commons.codec.digest.B64.getRandomSalt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.replace, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.commons.codec.Charsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
