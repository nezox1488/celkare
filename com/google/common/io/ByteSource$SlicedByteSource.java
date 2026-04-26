package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/ByteSource$SlicedByteSource.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ByteSource$SlicedByteSource extends com.google.common.io.ByteSource {

    // ========== ПОЛЯ ==========
    final long offset;
    final long length;
    final com.google.common.io.ByteSource this$0;

    // ========== МЕТОДЫ ==========

    ByteSource$SlicedByteSource(com.google.common.io.ByteSource arg0, long arg1, long arg2) {
        // Байткод инструкций: 36
        // Строковые константы: "offset (%s) may not be negativ...", "length (%s) may not be negativ..."
        // Вызовы методов: com.google.common.io.ByteSource.<init>, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.io.ByteSource$SlicedByteSource.this$0, com.google.common.io.ByteSource$SlicedByteSource.offset, com.google.common.io.ByteSource$SlicedByteSource.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.InputStream openStream() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.ByteSource.openStream, com.google.common.io.ByteSource$SlicedByteSource.sliceStream
        // Доступ к полям: com.google.common.io.ByteSource$SlicedByteSource.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.InputStream openBufferedStream() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.ByteSource.openBufferedStream, com.google.common.io.ByteSource$SlicedByteSource.sliceStream
        // Доступ к полям: com.google.common.io.ByteSource$SlicedByteSource.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.io.InputStream sliceStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 53
        // Вызовы методов: com.google.common.io.ByteStreams.skipUpTo, com.google.common.io.Closer.create, com.google.common.io.Closer.register, com.google.common.io.Closer.rethrow, com.google.common.io.Closer.close и другие...
        // Доступ к полям: com.google.common.io.ByteSource$SlicedByteSource.offset, com.google.common.io.ByteSource$SlicedByteSource.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.io.ByteSource slice(long arg0, long arg1) {
        // Байткод инструкций: 40
        // Строковые константы: "offset (%s) may not be negativ...", "length (%s) may not be negativ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, java.lang.Math.min, com.google.common.io.ByteSource.slice
        // Доступ к полям: com.google.common.io.ByteSource$SlicedByteSource.length, com.google.common.io.ByteSource$SlicedByteSource.this$0, com.google.common.io.ByteSource$SlicedByteSource.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.io.ByteSource.isEmpty
        // Доступ к полям: com.google.common.io.ByteSource$SlicedByteSource.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.base.Optional sizeIfKnown() {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.io.ByteSource.sizeIfKnown, com.google.common.base.Optional.isPresent, com.google.common.base.Optional.get, java.lang.Long.longValue, java.lang.Math.min
        // Доступ к полям: com.google.common.io.ByteSource$SlicedByteSource.this$0, com.google.common.io.ByteSource$SlicedByteSource.offset, com.google.common.io.ByteSource$SlicedByteSource.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 21
        // Строковые константы: ".slice(", ", ", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.io.ByteSource$SlicedByteSource.this$0, com.google.common.io.ByteSource$SlicedByteSource.offset, com.google.common.io.ByteSource$SlicedByteSource.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
