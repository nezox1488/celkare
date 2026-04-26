package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/NtDll.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface NtDll implements com.sun.jna.win32.StdCallLibrary {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.win32.NtDll INSTANCE;

    // ========== МЕТОДЫ ==========

    public abstract int ZwQueryKey(com.sun.jna.platform.win32.WinNT$HANDLE arg0, int arg1, com.sun.jna.Structure arg2, int arg3, com.sun.jna.ptr.IntByReference arg4);

}
