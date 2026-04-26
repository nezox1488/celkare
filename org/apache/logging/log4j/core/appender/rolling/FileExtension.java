package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/FileExtension.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract enum FileExtension extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final org.apache.logging.log4j.core.appender.rolling.FileExtension ZIP;
    public static final org.apache.logging.log4j.core.appender.rolling.FileExtension GZ;
    public static final org.apache.logging.log4j.core.appender.rolling.FileExtension BZIP2;
    public static final org.apache.logging.log4j.core.appender.rolling.FileExtension DEFLATE;
    public static final org.apache.logging.log4j.core.appender.rolling.FileExtension PACK200;
    public static final org.apache.logging.log4j.core.appender.rolling.FileExtension XZ;
    private final java.lang.String extension;
    private static final org.apache.logging.log4j.core.appender.rolling.FileExtension[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.appender.rolling.FileExtension[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lorg.apache.logging.log4j.core.appender.rolling.FileExtension;.clone
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.FileExtension.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.rolling.FileExtension valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.rolling.FileExtension lookup(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.FileExtension.values, org.apache.logging.log4j.core.appender.rolling.FileExtension.isExtensionFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.rolling.FileExtension lookupForFile(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.FileExtension.values, java.lang.String.endsWith
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.FileExtension.extension
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private FileExtension(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 12
        // Строковые константы: "extension"
        // Вызовы методов: java.lang.Enum.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.FileExtension.extension
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract org.apache.logging.log4j.core.appender.rolling.action.Action createCompressAction(java.lang.String arg0, java.lang.String arg1, boolean arg2, int arg3);

    java.lang.String getExtension() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.FileExtension.extension
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isExtensionFor(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.endsWith
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.FileExtension.extension
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int length() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.length
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.FileExtension.extension
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.io.File source(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.File.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.io.File target(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.File.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    FileExtension(java.lang.String arg0, int arg1, java.lang.String arg2, org.apache.logging.log4j.core.appender.rolling.FileExtension$1 arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.FileExtension.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
