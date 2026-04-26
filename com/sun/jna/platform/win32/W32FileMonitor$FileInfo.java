package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/W32FileMonitor$FileInfo.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class W32FileMonitor$FileInfo {

    // ========== ПОЛЯ ==========
    public final java.io.File file;
    public final com.sun.jna.platform.win32.WinNT$HANDLE handle;
    public final int notifyMask;
    public final boolean recursive;
    public final com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION info;
    public final com.sun.jna.ptr.IntByReference infoLength;
    public final com.sun.jna.platform.win32.WinBase$OVERLAPPED overlapped;
    final com.sun.jna.platform.win32.W32FileMonitor this$0;

    // ========== МЕТОДЫ ==========

    public W32FileMonitor$FileInfo(com.sun.jna.platform.win32.W32FileMonitor arg0, java.io.File arg1, com.sun.jna.platform.win32.WinNT$HANDLE arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Object.<init>, com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION.<init>, com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.WinBase$OVERLAPPED.<init>
        // Доступ к полям: com.sun.jna.platform.win32.W32FileMonitor$FileInfo.this$0, com.sun.jna.platform.win32.W32FileMonitor$FileInfo.info, com.sun.jna.platform.win32.W32FileMonitor$FileInfo.infoLength, com.sun.jna.platform.win32.W32FileMonitor$FileInfo.overlapped, com.sun.jna.platform.win32.W32FileMonitor$FileInfo.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
