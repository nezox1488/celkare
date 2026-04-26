package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/FileUtils.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class FileUtils {

    // ========== ПОЛЯ ==========
    private static final java.lang.String PROTOCOL_FILE = "file";
    private static final java.lang.String JBOSS_FILE = "vfsfile";
    private static final org.apache.logging.log4j.Logger LOGGER;

    // ========== МЕТОДЫ ==========

    private FileUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.io.File fileFromUri(java.net.URI arg0) {
        // Байткод инструкций: 115
        // Строковые константы: "file", "vfsfile", "Invalid URI {}" и еще 2
        // Вызовы методов: java.net.URI.getScheme, java.lang.String.equals, java.net.URI.toString, java.io.File.<init>, java.io.File.exists и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.FileUtils.LOGGER, java.nio.charset.StandardCharsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isFile(java.net.URL arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "file", "vfsfile"
        // Вызовы методов: java.net.URL.getProtocol, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String getFileExtension(java.io.File arg0) {
        // Байткод инструкций: 23
        // Строковые константы: ".", ".", "."
        // Вызовы методов: java.io.File.getName, java.lang.String.lastIndexOf, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void mkdir(java.io.File arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 57
        // Строковые константы: "The directory ", " does not exist.", "Could not create directory " и еще 2
        // Вызовы методов: java.io.File.exists, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.File.getAbsolutePath, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void makeParentDirs(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Строковые константы: "file"
        // Вызовы методов: java.util.Objects.requireNonNull, java.io.File.getCanonicalFile, java.io.File.getParentFile, org.apache.logging.log4j.core.util.FileUtils.mkdir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
