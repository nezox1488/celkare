package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/AbstractStreamingHashFunction.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractStreamingHashFunction implements com.google.common.hash.HashFunction {

    // ========== МЕТОДЫ ==========

    AbstractStreamingHashFunction() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.hash.HashCode hashObject(java.lang.Object arg0, com.google.common.hash.Funnel arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction.newHasher, com.google.common.hash.Hasher.putObject, com.google.common.hash.Hasher.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.HashCode hashUnencodedChars(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction.newHasher, com.google.common.hash.Hasher.putUnencodedChars, com.google.common.hash.Hasher.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.HashCode hashString(java.lang.CharSequence arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction.newHasher, com.google.common.hash.Hasher.putString, com.google.common.hash.Hasher.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.HashCode hashInt(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction.newHasher, com.google.common.hash.Hasher.putInt, com.google.common.hash.Hasher.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.HashCode hashLong(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction.newHasher, com.google.common.hash.Hasher.putLong, com.google.common.hash.Hasher.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.HashCode hashBytes(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction.newHasher, com.google.common.hash.Hasher.putBytes, com.google.common.hash.Hasher.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.HashCode hashBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction.newHasher, com.google.common.hash.Hasher.putBytes, com.google.common.hash.Hasher.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.Hasher newHasher(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.hash.AbstractStreamingHashFunction.newHasher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
