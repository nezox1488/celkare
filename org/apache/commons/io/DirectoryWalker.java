package org.apache.commons.io;

// Декомпилировано с демаппингом из: org/apache/commons/io/DirectoryWalker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class DirectoryWalker {

    // ========== ПОЛЯ ==========
    private final java.io.FileFilter filter;
    private final int depthLimit;

    // ========== МЕТОДЫ ==========

    protected DirectoryWalker() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.DirectoryWalker.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected DirectoryWalker(java.io.FileFilter arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.io.DirectoryWalker.filter, org.apache.commons.io.DirectoryWalker.depthLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected DirectoryWalker(org.apache.commons.io.filefilter.IOFileFilter arg0, org.apache.commons.io.filefilter.IOFileFilter arg1, int arg2) {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.io.filefilter.FileFilterUtils.makeDirectoryOnly, org.apache.commons.io.filefilter.FileFilterUtils.makeFileOnly, org.apache.commons.io.filefilter.FileFilterUtils.or и другие...
        // Доступ к полям: org.apache.commons.io.DirectoryWalker.filter, org.apache.commons.io.filefilter.TrueFileFilter.TRUE, org.apache.commons.io.DirectoryWalker.depthLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void walk(java.io.File arg0, java.util.Collection arg1) throws java.io.IOException {
        // Байткод инструкций: 31
        // Строковые константы: "Start Directory is null"
        // Вызовы методов: java.lang.NullPointerException.<init>, org.apache.commons.io.DirectoryWalker.handleStart, org.apache.commons.io.DirectoryWalker.walk, org.apache.commons.io.DirectoryWalker.handleEnd, org.apache.commons.io.DirectoryWalker.handleCancelled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void walk(java.io.File arg0, int arg1, java.util.Collection arg2) throws java.io.IOException {
        // Байткод инструкций: 117
        // Вызовы методов: org.apache.commons.io.DirectoryWalker.checkIfCancelled, org.apache.commons.io.DirectoryWalker.handleDirectory, org.apache.commons.io.DirectoryWalker.handleDirectoryStart, java.io.File.listFiles, org.apache.commons.io.DirectoryWalker.filterDirectoryContents и другие...
        // Доступ к полям: org.apache.commons.io.DirectoryWalker.depthLimit, org.apache.commons.io.DirectoryWalker.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void checkIfCancelled(java.io.File arg0, int arg1, java.util.Collection arg2) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.io.DirectoryWalker.handleIsCancelled, org.apache.commons.io.DirectoryWalker$CancelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean handleIsCancelled(java.io.File arg0, int arg1, java.util.Collection arg2) throws java.io.IOException {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void handleCancelled(java.io.File arg0, java.util.Collection arg1, org.apache.commons.io.DirectoryWalker$CancelException arg2) throws java.io.IOException {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleStart(java.io.File arg0, java.util.Collection arg1) throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean handleDirectory(java.io.File arg0, int arg1, java.util.Collection arg2) throws java.io.IOException {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void handleDirectoryStart(java.io.File arg0, int arg1, java.util.Collection arg2) throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.io.File[] filterDirectoryContents(java.io.File arg0, int arg1, java.io.File[] arg2) throws java.io.IOException {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void handleFile(java.io.File arg0, int arg1, java.util.Collection arg2) throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleRestricted(java.io.File arg0, int arg1, java.util.Collection arg2) throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleDirectoryEnd(java.io.File arg0, int arg1, java.util.Collection arg2) throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleEnd(java.util.Collection arg0) throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
