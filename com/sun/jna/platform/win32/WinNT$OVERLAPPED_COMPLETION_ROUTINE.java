package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/WinNT$OVERLAPPED_COMPLETION_ROUTINE.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface WinNT$OVERLAPPED_COMPLETION_ROUTINE implements com.sun.jna.win32.StdCallLibrary$StdCallCallback {

    // ========== МЕТОДЫ ==========

    public abstract void callback(int arg0, int arg1, com.sun.jna.platform.win32.WinBase$OVERLAPPED arg2);

}
