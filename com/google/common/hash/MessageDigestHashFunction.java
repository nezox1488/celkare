package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/MessageDigestHashFunction.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MessageDigestHashFunction extends com.google.common.hash.AbstractStreamingHashFunction implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final java.security.MessageDigest prototype;
    private final int bytes;
    private final boolean supportsClone;
    private final java.lang.String toString;

    // ========== МЕТОДЫ ==========

    MessageDigestHashFunction(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction.<init>, com.google.common.hash.MessageDigestHashFunction.getMessageDigest, java.security.MessageDigest.getDigestLength, com.google.common.base.Preconditions.checkNotNull, com.google.common.hash.MessageDigestHashFunction.supportsClone
        // Доступ к полям: com.google.common.hash.MessageDigestHashFunction.prototype, com.google.common.hash.MessageDigestHashFunction.bytes, com.google.common.hash.MessageDigestHashFunction.toString, com.google.common.hash.MessageDigestHashFunction.supportsClone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    MessageDigestHashFunction(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 39
        // Строковые константы: "bytes (%s) must be >= 4 and < ..."
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.hash.MessageDigestHashFunction.getMessageDigest, java.security.MessageDigest.getDigestLength, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.hash.MessageDigestHashFunction.toString, com.google.common.hash.MessageDigestHashFunction.prototype, com.google.common.hash.MessageDigestHashFunction.bytes, com.google.common.hash.MessageDigestHashFunction.supportsClone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean supportsClone(java.security.MessageDigest arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.security.MessageDigest.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int bits() {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.hash.MessageDigestHashFunction.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.hash.MessageDigestHashFunction.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.security.MessageDigest getMessageDigest(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.security.MessageDigest.getInstance, java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.Hasher newHasher() {
        // Байткод инструкций: 30
        // Вызовы методов: java.security.MessageDigest.clone, com.google.common.hash.MessageDigestHashFunction$MessageDigestHasher.<init>, java.security.MessageDigest.getAlgorithm, com.google.common.hash.MessageDigestHashFunction.getMessageDigest
        // Доступ к полям: com.google.common.hash.MessageDigestHashFunction.supportsClone, com.google.common.hash.MessageDigestHashFunction.prototype, com.google.common.hash.MessageDigestHashFunction.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object writeReplace() {
        // Байткод инструкций: 12
        // Вызовы методов: java.security.MessageDigest.getAlgorithm, com.google.common.hash.MessageDigestHashFunction$SerializedForm.<init>
        // Доступ к полям: com.google.common.hash.MessageDigestHashFunction.prototype, com.google.common.hash.MessageDigestHashFunction.bytes, com.google.common.hash.MessageDigestHashFunction.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
