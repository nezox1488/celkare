package org.apache.commons.compress.archivers.sevenz;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/sevenz/CoderBase.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

abstract class CoderBase {

    // ========== ПОЛЯ ==========
    private final java.lang.Class[] acceptableOptions;
    private static final byte[] NONE;

    // ========== МЕТОДЫ ==========

    protected CoderBase(java.lang.Class[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.CoderBase.acceptableOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean canAcceptOptions(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Class.isInstance
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.CoderBase.acceptableOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    byte[] getOptionsAsProperties(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.CoderBase.NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getOptionsFromCoder(org.apache.commons.compress.archivers.sevenz.Coder arg0, java.io.InputStream arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.io.InputStream decode(java.io.InputStream arg0, org.apache.commons.compress.archivers.sevenz.Coder arg1, byte[] arg2) throws java.io.IOException;

    java.io.OutputStream encode(java.io.OutputStream arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Строковые константы: "method doesn't support writing"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static int numberOptionOrDefault(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Number.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
