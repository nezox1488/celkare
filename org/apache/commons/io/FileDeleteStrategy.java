package org.apache.commons.io;

// Декомпилировано с демаппингом из: org/apache/commons/io/FileDeleteStrategy.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FileDeleteStrategy {

    // ========== ПОЛЯ ==========
    public static final org.apache.commons.io.FileDeleteStrategy NORMAL;
    public static final org.apache.commons.io.FileDeleteStrategy FORCE;
    private final java.lang.String name;

    // ========== МЕТОДЫ ==========

    protected FileDeleteStrategy(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.io.FileDeleteStrategy.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean deleteQuietly(java.io.File arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.File.exists, org.apache.commons.io.FileDeleteStrategy.doDelete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void delete(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Строковые константы: "Deletion failed: "
        // Вызовы методов: java.io.File.exists, org.apache.commons.io.FileDeleteStrategy.doDelete, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean doDelete(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: java.io.File.delete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "FileDeleteStrategy[", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.io.FileDeleteStrategy.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
