package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/AbstractByteHasher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractByteHasher extends com.google.common.hash.AbstractHasher {

    // ========== ПОЛЯ ==========
    private final java.nio.ByteBuffer scratch;

    // ========== МЕТОДЫ ==========

    AbstractByteHasher() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.hash.AbstractHasher.<init>, java.nio.ByteBuffer.allocate, java.nio.ByteBuffer.order
        // Доступ к полям: java.nio.ByteOrder.LITTLE_ENDIAN, com.google.common.hash.AbstractByteHasher.scratch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void update(byte arg0);

    protected void update(byte[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.hash.AbstractByteHasher.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void update(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.hash.AbstractByteHasher.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.hash.Hasher putByte(byte arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.hash.AbstractByteHasher.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.Hasher putBytes(byte[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.hash.AbstractByteHasher.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.Hasher putBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Preconditions.checkPositionIndexes, com.google.common.hash.AbstractByteHasher.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.hash.Hasher update(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.nio.ByteBuffer.array, com.google.common.hash.AbstractByteHasher.update, java.nio.ByteBuffer.clear
        // Доступ к полям: com.google.common.hash.AbstractByteHasher.scratch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.Hasher putShort(short arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.putShort, com.google.common.hash.AbstractByteHasher.update
        // Доступ к полям: com.google.common.hash.AbstractByteHasher.scratch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.Hasher putInt(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.putInt, com.google.common.hash.AbstractByteHasher.update
        // Доступ к полям: com.google.common.hash.AbstractByteHasher.scratch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.Hasher putLong(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.putLong, com.google.common.hash.AbstractByteHasher.update
        // Доступ к полям: com.google.common.hash.AbstractByteHasher.scratch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.Hasher putChar(char arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.putChar, com.google.common.hash.AbstractByteHasher.update
        // Доступ к полям: com.google.common.hash.AbstractByteHasher.scratch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.Hasher putObject(java.lang.Object arg0, com.google.common.hash.Funnel arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.Funnel.funnel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putChar(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractByteHasher.putChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putLong(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractByteHasher.putLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putInt(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractByteHasher.putInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putShort(short arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractByteHasher.putShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.AbstractByteHasher.putBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putBytes(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractByteHasher.putBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putByte(byte arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractByteHasher.putByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
