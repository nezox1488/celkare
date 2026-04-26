package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/ByteSource.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ByteSource {

    // ========== МЕТОДЫ ==========

    protected ByteSource() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.io.CharSource asCharSource(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.ByteSource$AsCharSource.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.io.InputStream openStream() throws java.io.IOException;

    public java.io.InputStream openBufferedStream() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.io.ByteSource.openStream, java.io.BufferedInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.io.ByteSource slice(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.io.ByteSource$SlicedByteSource.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() throws java.io.IOException {
        // Байткод инструкций: 53
        // Вызовы методов: com.google.common.io.ByteSource.sizeIfKnown, com.google.common.base.Optional.isPresent, com.google.common.base.Optional.get, java.lang.Long.longValue, com.google.common.io.Closer.create и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.base.Optional sizeIfKnown() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.base.Optional.absent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long size() throws java.io.IOException {
        // Байткод инструкций: 73
        // Вызовы методов: com.google.common.io.ByteSource.sizeIfKnown, com.google.common.base.Optional.isPresent, com.google.common.base.Optional.get, java.lang.Long.longValue, com.google.common.io.Closer.create и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long countBySkipping(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Числовые константы: 2147483647
        // Вызовы методов: com.google.common.io.ByteStreams.skipUpTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long copyTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.Closer.create, com.google.common.io.ByteSource.openStream, com.google.common.io.Closer.register, com.google.common.io.ByteStreams.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long copyTo(com.google.common.io.ByteSink arg0) throws java.io.IOException {
        // Байткод инструкций: 40
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.Closer.create, com.google.common.io.ByteSource.openStream, com.google.common.io.Closer.register, com.google.common.io.ByteSink.openStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public byte[] read() throws java.io.IOException {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.io.Closer.create, com.google.common.io.ByteSource.openStream, com.google.common.io.Closer.register, com.google.common.io.ByteStreams.toByteArray, com.google.common.io.Closer.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(com.google.common.io.ByteProcessor arg0) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.Closer.create, com.google.common.io.ByteSource.openStream, com.google.common.io.Closer.register, com.google.common.io.ByteStreams.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.HashCode hash(com.google.common.hash.HashFunction arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.hash.HashFunction.newHasher, com.google.common.hash.Funnels.asOutputStream, com.google.common.io.ByteSource.copyTo, com.google.common.hash.Hasher.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contentEquals(com.google.common.io.ByteSource arg0) throws java.io.IOException {
        // Байткод инструкций: 79
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.ByteStreams.createBuffer, com.google.common.io.Closer.create, com.google.common.io.ByteSource.openStream, com.google.common.io.Closer.register и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.google.common.io.ByteSource concat(java.lang.Iterable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.ByteSource$ConcatenatedByteSource.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.ByteSource concat(java.util.Iterator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableList.copyOf, com.google.common.io.ByteSource.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.ByteSource concat(com.google.common.io.ByteSource[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableList.copyOf, com.google.common.io.ByteSource.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.ByteSource wrap(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.ByteSource$ByteArrayByteSource.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.ByteSource empty() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.io.ByteSource$EmptyByteSource.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
