package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/Files$FileByteSource.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Files$FileByteSource extends com.google.common.io.ByteSource {

    // ========== ПОЛЯ ==========
    private final java.io.File file;

    // ========== МЕТОДЫ ==========

    private Files$FileByteSource(java.io.File arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.io.ByteSource.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.io.Files$FileByteSource.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.FileInputStream openStream() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.FileInputStream.<init>
        // Доступ к полям: com.google.common.io.Files$FileByteSource.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Optional sizeIfKnown() {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.File.isFile, java.io.File.length, java.lang.Long.valueOf, com.google.common.base.Optional.of, com.google.common.base.Optional.absent
        // Доступ к полям: com.google.common.io.Files$FileByteSource.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long size() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: java.io.File.isFile, java.io.File.toString, java.io.FileNotFoundException.<init>, java.io.File.length
        // Доступ к полям: com.google.common.io.Files$FileByteSource.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public byte[] read() throws java.io.IOException {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.io.Closer.create, com.google.common.io.Files$FileByteSource.openStream, com.google.common.io.Closer.register, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "Files.asByteSource(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.io.Files$FileByteSource.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.InputStream openStream() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.io.Files$FileByteSource.openStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Files$FileByteSource(java.io.File arg0, com.google.common.io.Files$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.io.Files$FileByteSource.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
