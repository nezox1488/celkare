package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/HashingOutputStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class HashingOutputStream extends java.io.FilterOutputStream {

    // ========== ПОЛЯ ==========
    private final com.google.common.hash.Hasher hasher;

    // ========== МЕТОДЫ ==========

    public HashingOutputStream(com.google.common.hash.HashFunction arg0, java.io.OutputStream arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.io.FilterOutputStream.<init>, com.google.common.hash.HashFunction.newHasher
        // Доступ к полям: com.google.common.hash.HashingOutputStream.hasher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.hash.Hasher.putByte, java.io.OutputStream.write
        // Доступ к полям: com.google.common.hash.HashingOutputStream.hasher, com.google.common.hash.HashingOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.hash.Hasher.putBytes, java.io.OutputStream.write
        // Доступ к полям: com.google.common.hash.HashingOutputStream.hasher, com.google.common.hash.HashingOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.hash.HashCode hash() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.Hasher.hash
        // Доступ к полям: com.google.common.hash.HashingOutputStream.hasher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.OutputStream.close
        // Доступ к полям: com.google.common.hash.HashingOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
