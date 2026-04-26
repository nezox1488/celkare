package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/MacHashFunction.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MacHashFunction extends com.google.common.hash.AbstractStreamingHashFunction {

    // ========== ПОЛЯ ==========
    private final javax.crypto.Mac prototype;
    private final java.security.Key key;
    private final java.lang.String toString;
    private final int bits;
    private final boolean supportsClone;

    // ========== МЕТОДЫ ==========

    MacHashFunction(java.lang.String arg0, java.security.Key arg1, java.lang.String arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction.<init>, com.google.common.hash.MacHashFunction.getMac, com.google.common.base.Preconditions.checkNotNull, javax.crypto.Mac.getMacLength, com.google.common.hash.MacHashFunction.supportsClone
        // Доступ к полям: com.google.common.hash.MacHashFunction.prototype, com.google.common.hash.MacHashFunction.key, com.google.common.hash.MacHashFunction.toString, com.google.common.hash.MacHashFunction.bits, com.google.common.hash.MacHashFunction.supportsClone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int bits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.hash.MacHashFunction.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean supportsClone(javax.crypto.Mac arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javax.crypto.Mac.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static javax.crypto.Mac getMac(java.lang.String arg0, java.security.Key arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: javax.crypto.Mac.getInstance, javax.crypto.Mac.init, java.lang.IllegalStateException.<init>, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.Hasher newHasher() {
        // Байткод инструкций: 28
        // Вызовы методов: javax.crypto.Mac.clone, com.google.common.hash.MacHashFunction$MacHasher.<init>, javax.crypto.Mac.getAlgorithm, com.google.common.hash.MacHashFunction.getMac
        // Доступ к полям: com.google.common.hash.MacHashFunction.supportsClone, com.google.common.hash.MacHashFunction.prototype, com.google.common.hash.MacHashFunction.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.hash.MacHashFunction.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
