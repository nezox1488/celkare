package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/HashingInputStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class HashingInputStream extends java.io.FilterInputStream {

    // ========== ПОЛЯ ==========
    private final com.google.common.hash.Hasher hasher;

    // ========== МЕТОДЫ ==========

    public HashingInputStream(com.google.common.hash.HashFunction arg0, java.io.InputStream arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.io.FilterInputStream.<init>, com.google.common.hash.HashFunction.newHasher
        // Доступ к полям: com.google.common.hash.HashingInputStream.hasher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: java.io.InputStream.read, com.google.common.hash.Hasher.putByte
        // Доступ к полям: com.google.common.hash.HashingInputStream.in, com.google.common.hash.HashingInputStream.hasher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: java.io.InputStream.read, com.google.common.hash.Hasher.putBytes
        // Доступ к полям: com.google.common.hash.HashingInputStream.in, com.google.common.hash.HashingInputStream.hasher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean markSupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void mark(int arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() throws java.io.IOException {
        // Байткод инструкций: 5
        // Строковые константы: "reset not supported"
        // Вызовы методов: java.io.IOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.hash.HashCode hash() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.Hasher.hash
        // Доступ к полям: com.google.common.hash.HashingInputStream.hasher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
