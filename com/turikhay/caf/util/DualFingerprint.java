package com.turikhay.caf.util;

// Декомпилировано с демаппингом из: com/turikhay/caf/util/DualFingerprint.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DualFingerprint {

    // ========== ПОЛЯ ==========
    private final java.lang.String sha1;
    private final java.lang.String sha256;

    // ========== МЕТОДЫ ==========

    public static com.turikhay.caf.util.DualFingerprint compute(byte[] arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "SHA-1", "SHA-256"
        // Вызовы методов: com.turikhay.caf.util.DualFingerprint.computeWithAlgo, com.turikhay.caf.util.DualFingerprint.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSha1() {
        // Байткод инструкций: 3
        // Доступ к полям: com.turikhay.caf.util.DualFingerprint.sha1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSha256() {
        // Байткод инструкций: 3
        // Доступ к полям: com.turikhay.caf.util.DualFingerprint.sha256
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private DualFingerprint(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.turikhay.caf.util.DualFingerprint.sha1, com.turikhay.caf.util.DualFingerprint.sha256
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String computeWithAlgo(byte[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "Well-known algorithm is missin...", ")"
        // Вызовы методов: java.security.MessageDigest.getInstance, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.Error.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String toHex(byte[] arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Integer.toHexString, java.lang.String.length, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
