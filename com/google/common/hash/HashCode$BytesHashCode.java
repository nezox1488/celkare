package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/HashCode$BytesHashCode.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class HashCode$BytesHashCode extends com.google.common.hash.HashCode implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final byte[] bytes;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    HashCode$BytesHashCode(byte[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.hash.HashCode.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.hash.HashCode$BytesHashCode.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int bits() {
        // Байткод инструкций: 6
        // Доступ к полям: com.google.common.hash.HashCode$BytesHashCode.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte[] asBytes() {
        // Байткод инструкций: 5
        // Вызовы методов: [B.clone
        // Доступ к полям: com.google.common.hash.HashCode$BytesHashCode.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int asInt() {
        // Байткод инструкций: 49
        // Строковые константы: "HashCode#asInt() requires >= 4..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.hash.HashCode$BytesHashCode.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long asLong() {
        // Байткод инструкций: 18
        // Строковые константы: "HashCode#asLong() requires >= ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.hash.HashCode$BytesHashCode.padToLong
        // Доступ к полям: com.google.common.hash.HashCode$BytesHashCode.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long padToLong() {
        // Байткод инструкций: 37
        // Числовые константы: 255
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: com.google.common.hash.HashCode$BytesHashCode.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    void writeBytesToImpl(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.google.common.hash.HashCode$BytesHashCode.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    byte[] getBytesInternal() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.hash.HashCode$BytesHashCode.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean equalsSameBits(com.google.common.hash.HashCode arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.google.common.hash.HashCode.getBytesInternal
        // Доступ к полям: com.google.common.hash.HashCode$BytesHashCode.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
