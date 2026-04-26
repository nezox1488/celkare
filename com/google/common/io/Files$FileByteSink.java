package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/Files$FileByteSink.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Files$FileByteSink extends com.google.common.io.ByteSink {

    // ========== ПОЛЯ ==========
    private final java.io.File file;
    private final com.google.common.collect.ImmutableSet modes;

    // ========== МЕТОДЫ ==========

    private Files$FileByteSink(java.io.File arg0, com.google.common.io.FileWriteMode[] arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.io.ByteSink.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableSet.copyOf
        // Доступ к полям: com.google.common.io.Files$FileByteSink.file, com.google.common.io.Files$FileByteSink.modes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.FileOutputStream openStream() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.ImmutableSet.contains, java.io.FileOutputStream.<init>
        // Доступ к полям: com.google.common.io.Files$FileByteSink.file, com.google.common.io.Files$FileByteSink.modes, com.google.common.io.FileWriteMode.APPEND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "Files.asByteSink(", ", ", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.io.Files$FileByteSink.file, com.google.common.io.Files$FileByteSink.modes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.OutputStream openStream() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.io.Files$FileByteSink.openStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Files$FileByteSink(java.io.File arg0, com.google.common.io.FileWriteMode[] arg1, com.google.common.io.Files$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.Files$FileByteSink.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
