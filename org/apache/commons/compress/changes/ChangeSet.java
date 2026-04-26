package org.apache.commons.compress.changes;

// Декомпилировано с демаппингом из: org/apache/commons/compress/changes/ChangeSet.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class ChangeSet {

    // ========== ПОЛЯ ==========
    private final java.util.Set changes;

    // ========== МЕТОДЫ ==========

    public ChangeSet() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.LinkedHashSet.<init>
        // Доступ к полям: org.apache.commons.compress.changes.ChangeSet.changes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void delete(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.compress.changes.Change.<init>, org.apache.commons.compress.changes.ChangeSet.addDeletion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deleteDir(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.compress.changes.Change.<init>, org.apache.commons.compress.changes.ChangeSet.addDeletion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(org.apache.commons.compress.archivers.ArchiveEntry arg0, java.io.InputStream arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.changes.ChangeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(org.apache.commons.compress.archivers.ArchiveEntry arg0, java.io.InputStream arg1, boolean arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.compress.changes.Change.<init>, org.apache.commons.compress.changes.ChangeSet.addAddition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addAddition(org.apache.commons.compress.changes.Change arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: org.apache.commons.compress.changes.Change.type, org.apache.commons.compress.changes.Change.getInput, java.util.Set.isEmpty, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.apache.commons.compress.changes.ChangeSet.changes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addDeletion(org.apache.commons.compress.changes.Change arg0) {
        // Байткод инструкций: 89
        // Строковые константы: "/.*"
        // Вызовы методов: org.apache.commons.compress.changes.Change.type, org.apache.commons.compress.changes.Change.targetFile, java.util.Set.isEmpty, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.apache.commons.compress.changes.ChangeSet.changes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Set getChanges() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.LinkedHashSet.<init>
        // Доступ к полям: org.apache.commons.compress.changes.ChangeSet.changes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
