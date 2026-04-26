package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/AbstractNonStreamingHashFunction$BufferingHasher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class AbstractNonStreamingHashFunction$BufferingHasher extends com.google.common.hash.AbstractHasher {

    // ========== ПОЛЯ ==========
    final com.google.common.hash.AbstractNonStreamingHashFunction$ExposedByteArrayOutputStream stream;
    static final int BOTTOM_BYTE = 255;
    final com.google.common.hash.AbstractNonStreamingHashFunction this$0;

    // ========== МЕТОДЫ ==========

    AbstractNonStreamingHashFunction$BufferingHasher(com.google.common.hash.AbstractNonStreamingHashFunction arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.hash.AbstractHasher.<init>, com.google.common.hash.AbstractNonStreamingHashFunction$ExposedByteArrayOutputStream.<init>
        // Доступ к полям: com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.this$0, com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.hash.Hasher putByte(byte arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction$ExposedByteArrayOutputStream.write
        // Доступ к полям: com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.Hasher putBytes(byte[] arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction$ExposedByteArrayOutputStream.write, java.lang.RuntimeException.<init>
        // Доступ к полям: com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.Hasher putBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction$ExposedByteArrayOutputStream.write
        // Доступ к полям: com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.Hasher putShort(short arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction$ExposedByteArrayOutputStream.write
        // Доступ к полям: com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.Hasher putInt(int arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction$ExposedByteArrayOutputStream.write
        // Доступ к полям: com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.Hasher putLong(long arg0) {
        // Байткод инструкций: 21
        // Числовые константы: 255
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction$ExposedByteArrayOutputStream.write
        // Доступ к полям: com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.Hasher putChar(char arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction$ExposedByteArrayOutputStream.write
        // Доступ к полям: com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.stream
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

    public com.google.common.hash.HashCode hash() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction$ExposedByteArrayOutputStream.byteArray, com.google.common.hash.AbstractNonStreamingHashFunction$ExposedByteArrayOutputStream.length, com.google.common.hash.AbstractNonStreamingHashFunction.hashBytes
        // Доступ к полям: com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.this$0, com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putChar(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.putChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putLong(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.putLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putInt(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.putInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putShort(short arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.putShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.putBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putBytes(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.putBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.PrimitiveSink putByte(byte arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.AbstractNonStreamingHashFunction$BufferingHasher.putByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
