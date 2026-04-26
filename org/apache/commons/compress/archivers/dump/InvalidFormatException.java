package org.apache.commons.compress.archivers.dump;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/dump/InvalidFormatException.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class InvalidFormatException extends org.apache.commons.compress.archivers.dump.DumpArchiveException {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    protected long offset;

    // ========== МЕТОДЫ ==========

    public InvalidFormatException() {
        // Байткод инструкций: 4
        // Строковые константы: "there was an error decoding a ..."
        // Вызовы методов: org.apache.commons.compress.archivers.dump.DumpArchiveException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public InvalidFormatException(long arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "there was an error decoding a ...", "."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.commons.compress.archivers.dump.DumpArchiveException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.dump.InvalidFormatException.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.InvalidFormatException.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
