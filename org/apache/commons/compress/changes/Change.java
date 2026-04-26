package org.apache.commons.compress.changes;

// Декомпилировано с демаппингом из: org/apache/commons/compress/changes/Change.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class Change {

    // ========== ПОЛЯ ==========
    private final java.lang.String targetFile;
    private final org.apache.commons.compress.archivers.ArchiveEntry entry;
    private final java.io.InputStream input;
    private final boolean replaceMode;
    private final int type;
    static final int TYPE_DELETE = 1;
    static final int TYPE_ADD = 2;
    static final int TYPE_MOVE = 3;
    static final int TYPE_DELETE_DIR = 4;

    // ========== МЕТОДЫ ==========

    Change(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: org.apache.commons.compress.changes.Change.targetFile, org.apache.commons.compress.changes.Change.type, org.apache.commons.compress.changes.Change.input, org.apache.commons.compress.changes.Change.entry, org.apache.commons.compress.changes.Change.replaceMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Change(org.apache.commons.compress.archivers.ArchiveEntry arg0, java.io.InputStream arg1, boolean arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: org.apache.commons.compress.changes.Change.entry, org.apache.commons.compress.changes.Change.input, org.apache.commons.compress.changes.Change.type, org.apache.commons.compress.changes.Change.targetFile, org.apache.commons.compress.changes.Change.replaceMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    org.apache.commons.compress.archivers.ArchiveEntry getEntry() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.changes.Change.entry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.io.InputStream getInput() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.changes.Change.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String targetFile() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.changes.Change.targetFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int type() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.changes.Change.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean isReplaceMode() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.changes.Change.replaceMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
