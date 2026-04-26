package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/ByteSource$ByteArrayByteSource.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ByteSource$ByteArrayByteSource extends com.google.common.io.ByteSource {

    // ========== ПОЛЯ ==========
    final byte[] bytes;
    final int offset;
    final int length;

    // ========== МЕТОДЫ ==========

    ByteSource$ByteArrayByteSource(byte[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.io.ByteSource$ByteArrayByteSource.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ByteSource$ByteArrayByteSource(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.io.ByteSource.<init>
        // Доступ к полям: com.google.common.io.ByteSource$ByteArrayByteSource.bytes, com.google.common.io.ByteSource$ByteArrayByteSource.offset, com.google.common.io.ByteSource$ByteArrayByteSource.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.InputStream openStream() {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.ByteArrayInputStream.<init>
        // Доступ к полям: com.google.common.io.ByteSource$ByteArrayByteSource.bytes, com.google.common.io.ByteSource$ByteArrayByteSource.offset, com.google.common.io.ByteSource$ByteArrayByteSource.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.InputStream openBufferedStream() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.io.ByteSource$ByteArrayByteSource.openStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.google.common.io.ByteSource$ByteArrayByteSource.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long size() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.io.ByteSource$ByteArrayByteSource.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.google.common.base.Optional sizeIfKnown() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Long.valueOf, com.google.common.base.Optional.of
        // Доступ к полям: com.google.common.io.ByteSource$ByteArrayByteSource.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] read() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Arrays.copyOfRange
        // Доступ к полям: com.google.common.io.ByteSource$ByteArrayByteSource.bytes, com.google.common.io.ByteSource$ByteArrayByteSource.offset, com.google.common.io.ByteSource$ByteArrayByteSource.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long copyTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.OutputStream.write
        // Доступ к полям: com.google.common.io.ByteSource$ByteArrayByteSource.bytes, com.google.common.io.ByteSource$ByteArrayByteSource.offset, com.google.common.io.ByteSource$ByteArrayByteSource.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Object read(com.google.common.io.ByteProcessor arg0) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.io.ByteProcessor.processBytes, com.google.common.io.ByteProcessor.getResult
        // Доступ к полям: com.google.common.io.ByteSource$ByteArrayByteSource.bytes, com.google.common.io.ByteSource$ByteArrayByteSource.offset, com.google.common.io.ByteSource$ByteArrayByteSource.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.HashCode hash(com.google.common.hash.HashFunction arg0) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.hash.HashFunction.hashBytes
        // Доступ к полям: com.google.common.io.ByteSource$ByteArrayByteSource.bytes, com.google.common.io.ByteSource$ByteArrayByteSource.offset, com.google.common.io.ByteSource$ByteArrayByteSource.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.io.ByteSource slice(long arg0, long arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "offset (%s) may not be negativ...", "length (%s) may not be negativ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, java.lang.Math.min, com.google.common.io.ByteSource$ByteArrayByteSource.<init> и другие...
        // Доступ к полям: com.google.common.io.ByteSource$ByteArrayByteSource.length, com.google.common.io.ByteSource$ByteArrayByteSource.offset, com.google.common.io.ByteSource$ByteArrayByteSource.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 21
        // Строковые константы: "ByteSource.wrap(", "...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.common.io.BaseEncoding.base16, com.google.common.io.BaseEncoding.encode, com.google.common.base.Ascii.truncate
        // Доступ к полям: com.google.common.io.ByteSource$ByteArrayByteSource.bytes, com.google.common.io.ByteSource$ByteArrayByteSource.offset, com.google.common.io.ByteSource$ByteArrayByteSource.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
