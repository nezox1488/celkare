package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/MoreFiles$PathByteSink.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MoreFiles$PathByteSink extends com.google.common.io.ByteSink {

    // ========== ПОЛЯ ==========
    private final java.nio.file.Path path;
    private final java.nio.file.OpenOption[] options;

    // ========== МЕТОДЫ ==========

    private MoreFiles$PathByteSink(java.nio.file.Path arg0, java.nio.file.OpenOption[] arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.io.ByteSink.<init>, com.google.common.base.Preconditions.checkNotNull, [Ljava.nio.file.OpenOption;.clone
        // Доступ к полям: com.google.common.io.MoreFiles$PathByteSink.path, com.google.common.io.MoreFiles$PathByteSink.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.OutputStream openStream() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.file.Files.newOutputStream
        // Доступ к полям: com.google.common.io.MoreFiles$PathByteSink.path, com.google.common.io.MoreFiles$PathByteSink.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 18
        // Строковые константы: "MoreFiles.asByteSink(", ", ", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Arrays.toString, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.io.MoreFiles$PathByteSink.path, com.google.common.io.MoreFiles$PathByteSink.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    MoreFiles$PathByteSink(java.nio.file.Path arg0, java.nio.file.OpenOption[] arg1, com.google.common.io.MoreFiles$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.MoreFiles$PathByteSink.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
