package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/Resources.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Resources {

    // ========== МЕТОДЫ ==========

    private Resources() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.io.ByteSource asByteSource(java.net.URL arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.Resources$UrlByteSource.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.CharSource asCharSource(java.net.URL arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.Resources.asByteSource, com.google.common.io.ByteSource.asCharSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toByteArray(java.net.URL arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.io.Resources.asByteSource, com.google.common.io.ByteSource.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(java.net.URL arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.Resources.asCharSource, com.google.common.io.CharSource.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object readLines(java.net.URL arg0, java.nio.charset.Charset arg1, com.google.common.io.LineProcessor arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.Resources.asCharSource, com.google.common.io.CharSource.readLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List readLines(java.net.URL arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.io.Resources$1.<init>, com.google.common.io.Resources.readLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void copy(java.net.URL arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.Resources.asByteSource, com.google.common.io.ByteSource.copyTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.net.URL getResource(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "resource %s not found."
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getContextClassLoader, java.lang.Class.getClassLoader, com.google.common.base.MoreObjects.firstNonNull, java.lang.ClassLoader.getResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.URL getResource(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "resource %s relative to %s not..."
        // Вызовы методов: java.lang.Class.getResource, java.lang.Class.getName, com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
