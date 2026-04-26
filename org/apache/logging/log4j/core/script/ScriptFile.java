package org.apache.logging.log4j.core.script;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/script/ScriptFile.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ScriptFile extends org.apache.logging.log4j.core.script.AbstractScript {

    // ========== ПОЛЯ ==========
    private final java.nio.file.Path filePath;
    private final boolean isWatched;

    // ========== МЕТОДЫ ==========

    public ScriptFile(java.lang.String arg0, java.nio.file.Path arg1, java.lang.String arg2, boolean arg3, java.lang.String arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.script.AbstractScript.<init>
        // Доступ к полям: org.apache.logging.log4j.core.script.ScriptFile.filePath, org.apache.logging.log4j.core.script.ScriptFile.isWatched
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.nio.file.Path getPath() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.script.ScriptFile.filePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isWatched() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.script.ScriptFile.isWatched
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.logging.log4j.core.script.ScriptFile createScript(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.Boolean arg3, java.nio.charset.Charset arg4) {
        // Байткод инструкций: 181
        // Строковые константы: "No script path provided for Sc...", "No script language supplied, d...", "JavaScript" и еще 3
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.util.NetUtils.toURI, org.apache.logging.log4j.core.util.FileUtils.fileFromUri, org.apache.logging.log4j.core.util.FileUtils.getFileExtension, org.apache.logging.log4j.core.util.ExtensionLanguageMapping.getByExtension и другие...
        // Доступ к полям: org.apache.logging.log4j.core.script.ScriptFile.LOGGER, java.lang.Boolean.FALSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 49
        // Строковые константы: "name=", ", ", "path=" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.script.ScriptFile.getName, java.nio.file.Path.toString, java.lang.String.equals, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.script.ScriptFile.filePath, org.apache.logging.log4j.core.script.ScriptFile.isWatched
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
