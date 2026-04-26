package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/Zip64RequiredException.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class Zip64RequiredException extends java.util.zip.ZipException {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 20110809;
    static final java.lang.String ARCHIVE_TOO_BIG_MESSAGE = "archive's size exceeds the limit of 4GByte.";
    static final java.lang.String TOO_MANY_ENTRIES_MESSAGE = "archive contains more than 65535 entries.";

    // ========== МЕТОДЫ ==========

    static java.lang.String getEntryTooBigMessage(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "'s size exceeds the limit of 4..."
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Zip64RequiredException(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.zip.ZipException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
