package com.sun.jna.platform;

// Декомпилировано с демаппингом из: com/sun/jna/platform/FileMonitor.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class FileMonitor {

    // ========== ПОЛЯ ==========
    public static final int FILE_CREATED = 1;
    public static final int FILE_DELETED = 2;
    public static final int FILE_MODIFIED = 4;
    public static final int FILE_ACCESSED = 8;
    public static final int FILE_NAME_CHANGED_OLD = 16;
    public static final int FILE_NAME_CHANGED_NEW = 32;
    public static final int FILE_RENAMED = 48;
    public static final int FILE_SIZE_CHANGED = 64;
    public static final int FILE_ATTRIBUTES_CHANGED = 128;
    public static final int FILE_SECURITY_CHANGED = 256;
    public static final int FILE_ANY = 511;
    private final java.util.Map watched;
    private java.util.List listeners;

    // ========== МЕТОДЫ ==========

    public FileMonitor() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.sun.jna.platform.FileMonitor.watched, com.sun.jna.platform.FileMonitor.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void watch(java.io.File arg0, int arg1, boolean arg2) throws java.io.IOException;

    protected abstract void unwatch(java.io.File arg0);

    public abstract void dispose();

    public void addWatch(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.FileMonitor.addWatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addWatch(java.io.File arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.File.isDirectory, com.sun.jna.platform.FileMonitor.addWatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addWatch(java.io.File arg0, int arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Integer.<init>, java.util.Map.put, com.sun.jna.platform.FileMonitor.watch
        // Доступ к полям: com.sun.jna.platform.FileMonitor.watched
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeWatch(java.io.File arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.remove, com.sun.jna.platform.FileMonitor.unwatch
        // Доступ к полям: com.sun.jna.platform.FileMonitor.watched
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notify(com.sun.jna.platform.FileMonitor$FileEvent arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.jna.platform.FileMonitor$FileListener.fileChanged
        // Доступ к полям: com.sun.jna.platform.FileMonitor.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void addFileListener(com.sun.jna.platform.FileMonitor$FileListener arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.add
        // Доступ к полям: com.sun.jna.platform.FileMonitor.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void removeFileListener(com.sun.jna.platform.FileMonitor$FileListener arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.remove
        // Доступ к полям: com.sun.jna.platform.FileMonitor.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finalize() {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Map.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.jna.platform.FileMonitor.removeWatch
        // Доступ к полям: com.sun.jna.platform.FileMonitor.watched
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.jna.platform.FileMonitor getInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.jna.platform.FileMonitor$Holder.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
