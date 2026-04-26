package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Kernel32.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface Kernel32 implements com.sun.jna.platform.win32.WinNT {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.win32.Kernel32 INSTANCE;

    // ========== МЕТОДЫ ==========

    public abstract int FormatMessage(int arg0, com.sun.jna.Pointer arg1, int arg2, int arg3, java.nio.Buffer arg4, int arg5, com.sun.jna.Pointer arg6);

    public abstract boolean ReadFile(com.sun.jna.platform.win32.WinNT$HANDLE arg0, java.nio.Buffer arg1, int arg2, com.sun.jna.ptr.IntByReference arg3, com.sun.jna.platform.win32.WinBase$OVERLAPPED arg4);

}
