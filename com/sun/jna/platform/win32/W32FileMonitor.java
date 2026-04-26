package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/W32FileMonitor.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class W32FileMonitor extends com.sun.jna.platform.FileMonitor {

    // ========== ПОЛЯ ==========
    private static final int BUFFER_SIZE = 4096;
    private java.lang.Thread watcher;
    private com.sun.jna.platform.win32.WinNT$HANDLE port;
    private final java.util.Map fileMap;
    private final java.util.Map handleMap;
    private boolean disposing;
    private static int watcherThreadID;

    // ========== МЕТОДЫ ==========

    public W32FileMonitor() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.jna.platform.FileMonitor.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.sun.jna.platform.win32.W32FileMonitor.fileMap, com.sun.jna.platform.win32.W32FileMonitor.handleMap, com.sun.jna.platform.win32.W32FileMonitor.disposing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleChanges(com.sun.jna.platform.win32.W32FileMonitor$FileInfo arg0) throws java.io.IOException {
        // Байткод инструкций: 155
        // Строковые константы: "Unrecognized file action '", "'", "ReadDirectoryChangesW failed o..." и еще 3
        // Вызовы методов: com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION.read, com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION.getFilename, java.io.File.<init>, com.sun.jna.platform.FileMonitor$FileEvent.<init>, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Kernel32.INSTANCE, com.sun.jna.platform.win32.W32FileMonitor$FileInfo.info, com.sun.jna.platform.win32.W32FileMonitor$FileInfo.file, com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION.Action, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.jna.platform.win32.W32FileMonitor$FileInfo waitForChange() {
        // Байткод инструкций: 45
        // Вызовы методов: com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.BaseTSD$ULONG_PTRByReference.<init>, com.sun.jna.ptr.PointerByReference.<init>, com.sun.jna.platform.win32.Kernel32.GetQueuedCompletionStatus, com.sun.jna.platform.win32.BaseTSD$ULONG_PTRByReference.getValue
        // Доступ к полям: com.sun.jna.platform.win32.Kernel32.INSTANCE, com.sun.jna.platform.win32.W32FileMonitor.port, com.sun.jna.platform.win32.W32FileMonitor.handleMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int convertMask(int arg0) {
        // Байткод инструкций: 76
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected synchronized void watch(java.io.File arg0, int arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 217
        // Строковые константы: "No ancestor found for ", "Unable to open ", " (" и еще 10
        // Числовые константы: 1107296256
        // Вызовы методов: java.io.File.isDirectory, java.io.File.getParentFile, java.io.File.exists, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Kernel32.INSTANCE, com.sun.jna.platform.win32.WinBase.INVALID_HANDLE_VALUE, com.sun.jna.platform.win32.W32FileMonitor.fileMap, com.sun.jna.platform.win32.W32FileMonitor.handleMap, com.sun.jna.platform.win32.W32FileMonitor.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void unwatch(java.io.File arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.Map.remove, com.sun.jna.platform.win32.Kernel32.CloseHandle
        // Доступ к полям: com.sun.jna.platform.win32.W32FileMonitor.fileMap, com.sun.jna.platform.win32.W32FileMonitor.handleMap, com.sun.jna.platform.win32.W32FileMonitor$FileInfo.handle, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void dispose() {
        // Байткод инструкций: 46
        // Вызовы методов: java.util.Map.keySet, java.util.Set.toArray, java.util.Map.isEmpty, com.sun.jna.platform.win32.W32FileMonitor.unwatch, com.sun.jna.platform.win32.Kernel32.PostQueuedCompletionStatus
        // Доступ к полям: com.sun.jna.platform.win32.W32FileMonitor.disposing, com.sun.jna.platform.win32.W32FileMonitor.fileMap, com.sun.jna.platform.win32.Kernel32.INSTANCE, com.sun.jna.platform.win32.W32FileMonitor.port, com.sun.jna.platform.win32.W32FileMonitor.watcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.jna.platform.win32.W32FileMonitor$FileInfo access$000(com.sun.jna.platform.win32.W32FileMonitor arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.win32.W32FileMonitor.waitForChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map access$100(com.sun.jna.platform.win32.W32FileMonitor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.win32.W32FileMonitor.fileMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Thread access$202(com.sun.jna.platform.win32.W32FileMonitor arg0, java.lang.Thread arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.sun.jna.platform.win32.W32FileMonitor.watcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$300(com.sun.jna.platform.win32.W32FileMonitor arg0, com.sun.jna.platform.win32.W32FileMonitor$FileInfo arg1) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.platform.win32.W32FileMonitor.handleChanges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
