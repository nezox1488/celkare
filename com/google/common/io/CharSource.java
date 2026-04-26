package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/CharSource.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class CharSource {

    // ========== МЕТОДЫ ==========

    protected CharSource() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.io.ByteSource asByteSource(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.CharSource$AsByteSource.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.io.Reader openStream() throws java.io.IOException;

    public java.io.BufferedReader openBufferedStream() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.io.CharSource.openStream, java.io.BufferedReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Optional lengthIfKnown() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.base.Optional.absent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long length() throws java.io.IOException {
        // Байткод инструкций: 43
        // Вызовы методов: com.google.common.io.CharSource.lengthIfKnown, com.google.common.base.Optional.isPresent, com.google.common.base.Optional.get, java.lang.Long.longValue, com.google.common.io.Closer.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long countBySkipping(java.io.Reader arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.io.Reader.skip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long copyTo(java.lang.Appendable arg0) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.Closer.create, com.google.common.io.CharSource.openStream, com.google.common.io.Closer.register, com.google.common.io.CharStreams.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long copyTo(com.google.common.io.CharSink arg0) throws java.io.IOException {
        // Байткод инструкций: 40
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.Closer.create, com.google.common.io.CharSource.openStream, com.google.common.io.Closer.register, com.google.common.io.CharSink.openStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String read() throws java.io.IOException {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.io.Closer.create, com.google.common.io.CharSource.openStream, com.google.common.io.Closer.register, com.google.common.io.CharStreams.toString, com.google.common.io.Closer.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String readFirstLine() throws java.io.IOException {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.io.Closer.create, com.google.common.io.CharSource.openBufferedStream, com.google.common.io.Closer.register, java.io.BufferedReader.readLine, com.google.common.io.Closer.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableList readLines() throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: com.google.common.io.Closer.create, com.google.common.io.CharSource.openBufferedStream, com.google.common.io.Closer.register, com.google.common.collect.Lists.newArrayList, java.io.BufferedReader.readLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object readLines(com.google.common.io.LineProcessor arg0) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.Closer.create, com.google.common.io.CharSource.openStream, com.google.common.io.Closer.register, com.google.common.io.CharStreams.readLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() throws java.io.IOException {
        // Байткод инструкций: 53
        // Вызовы методов: com.google.common.io.CharSource.lengthIfKnown, com.google.common.base.Optional.isPresent, com.google.common.base.Optional.get, java.lang.Long.longValue, com.google.common.io.Closer.create и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.google.common.io.CharSource concat(java.lang.Iterable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.CharSource$ConcatenatedCharSource.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.CharSource concat(java.util.Iterator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableList.copyOf, com.google.common.io.CharSource.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.CharSource concat(com.google.common.io.CharSource[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableList.copyOf, com.google.common.io.CharSource.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.CharSource wrap(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.CharSource$CharSequenceCharSource.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.CharSource empty() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.io.CharSource$EmptyCharSource.access$000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
