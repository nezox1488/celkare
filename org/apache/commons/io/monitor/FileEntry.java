package org.apache.commons.io.monitor;

// Декомпилировано с демаппингом из: org/apache/commons/io/monitor/FileEntry.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FileEntry implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -2505664948818681153;
    static final org.apache.commons.io.monitor.FileEntry[] EMPTY_ENTRIES;
    private final org.apache.commons.io.monitor.FileEntry parent;
    private org.apache.commons.io.monitor.FileEntry[] children;
    private final java.io.File file;
    private java.lang.String name;
    private boolean exists;
    private boolean directory;
    private long lastModified;
    private long length;

    // ========== МЕТОДЫ ==========

    public FileEntry(java.io.File arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.monitor.FileEntry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileEntry(org.apache.commons.io.monitor.FileEntry arg0, java.io.File arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "File is missing"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, java.io.File.getName
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.file, org.apache.commons.io.monitor.FileEntry.parent, org.apache.commons.io.monitor.FileEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean refresh(java.io.File arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: java.io.File.getName, java.io.File.exists, java.io.File.isDirectory, java.io.File.lastModified, java.io.File.length и другие...
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.exists, org.apache.commons.io.monitor.FileEntry.lastModified, org.apache.commons.io.monitor.FileEntry.directory, org.apache.commons.io.monitor.FileEntry.length, org.apache.commons.io.monitor.FileEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.commons.io.monitor.FileEntry newChildInstance(java.io.File arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.monitor.FileEntry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.io.monitor.FileEntry getParent() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getLevel() {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.io.monitor.FileEntry.getLevel
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.commons.io.monitor.FileEntry[] getChildren() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.children, org.apache.commons.io.monitor.FileEntry.EMPTY_ENTRIES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setChildren(org.apache.commons.io.monitor.FileEntry[] arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.File getFile() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getLastModified() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.lastModified
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setLastModified(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.lastModified
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getLength() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setLength(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isExists() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.exists
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setExists(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.exists
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDirectory() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.directory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setDirectory(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.io.monitor.FileEntry.directory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
