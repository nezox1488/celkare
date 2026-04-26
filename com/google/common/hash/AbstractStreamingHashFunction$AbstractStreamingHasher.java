package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/AbstractStreamingHashFunction$AbstractStreamingHasher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractStreamingHashFunction$AbstractStreamingHasher extends com.google.common.hash.AbstractHasher {

    // ========== ПОЛЯ ==========
    private final java.nio.ByteBuffer buffer;
    private final int bufferSize;
    private final int chunkSize;

    // ========== МЕТОДЫ ==========

    protected AbstractStreamingHashFunction$AbstractStreamingHasher(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractStreamingHashFunction$AbstractStreamingHasher(int arg0, int arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.hash.AbstractHasher.<init>, com.google.common.base.Preconditions.checkArgument, java.nio.ByteBuffer.allocate, java.nio.ByteBuffer.order
        // Доступ к полям: java.nio.ByteOrder.LITTLE_ENDIAN, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.buffer, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.bufferSize, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.chunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void process(java.nio.ByteBuffer arg0);

    protected void processRemaining(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.nio.ByteBuffer.limit, java.nio.ByteBuffer.position, java.nio.ByteBuffer.putLong, java.nio.ByteBuffer.flip, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.process
        // Доступ к полям: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.chunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.google.common.hash.Hasher putBytes(byte[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.putBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.hash.Hasher putBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.wrap, java.nio.ByteBuffer.order, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.putBytes
        // Доступ к полям: java.nio.ByteOrder.LITTLE_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.hash.Hasher putBytes(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: java.nio.ByteBuffer.remaining, java.nio.ByteBuffer.put, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.munchIfFull, java.nio.ByteBuffer.position, java.nio.ByteBuffer.get и другие...
        // Доступ к полям: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.buffer, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.bufferSize, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.chunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.hash.Hasher putUnencodedChars(java.lang.CharSequence arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.putChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.hash.Hasher putByte(byte arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.put, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.munchIfFull
        // Доступ к полям: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.hash.Hasher putShort(short arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.putShort, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.munchIfFull
        // Доступ к полям: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.hash.Hasher putChar(char arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.putChar, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.munchIfFull
        // Доступ к полям: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.hash.Hasher putInt(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.putInt, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.munchIfFull
        // Доступ к полям: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.hash.Hasher putLong(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.putLong, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.munchIfFull
        // Доступ к полям: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.hash.Hasher putObject(java.lang.Object arg0, com.google.common.hash.Funnel arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.Funnel.funnel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.hash.HashCode hash() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.munch, java.nio.ByteBuffer.flip, java.nio.ByteBuffer.remaining, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.processRemaining, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.makeHash
        // Доступ к полям: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract com.google.common.hash.HashCode makeHash();

    private void munchIfFull() {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.remaining, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.munch
        // Доступ к полям: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void munch() {
        // Байткод инструкций: 22
        // Вызовы методов: java.nio.ByteBuffer.flip, java.nio.ByteBuffer.remaining, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.process, java.nio.ByteBuffer.compact
        // Доступ к полям: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.buffer, com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.chunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.hash.PrimitiveSink putUnencodedChars(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.putUnencodedChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putChar(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.putChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putLong(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.putLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putInt(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.putInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putShort(short arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.putShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.putBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putBytes(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.putBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putByte(byte arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.putByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
