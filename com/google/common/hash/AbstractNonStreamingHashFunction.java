package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/AbstractNonStreamingHashFunction.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractNonStreamingHashFunction implements com.google.common.hash.HashFunction {

    // ========== МЕТОДЫ ==========

    AbstractNonStreamingHashFunction() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.hash.Hasher newHasher() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.Hasher newHasher(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.HashCode hashObject(java.lang.Object arg0, com.google.common.hash.Funnel arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction.newHasher, com.google.common.hash.Hasher.putObject, com.google.common.hash.Hasher.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.HashCode hashUnencodedChars(java.lang.CharSequence arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.CharSequence.length, com.google.common.hash.AbstractNonStreamingHashFunction.newHasher, java.lang.CharSequence.charAt, com.google.common.hash.Hasher.putChar, com.google.common.hash.Hasher.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.HashCode hashString(java.lang.CharSequence arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.lang.String.getBytes, com.google.common.hash.AbstractNonStreamingHashFunction.hashBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.HashCode hashInt(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction.newHasher, com.google.common.hash.Hasher.putInt, com.google.common.hash.Hasher.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.HashCode hashLong(long arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction.newHasher, com.google.common.hash.Hasher.putLong, com.google.common.hash.Hasher.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.HashCode hashBytes(byte[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction.hashBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
