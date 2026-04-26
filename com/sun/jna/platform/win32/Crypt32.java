package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Crypt32.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface Crypt32 implements com.sun.jna.win32.StdCallLibrary {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.win32.Crypt32 INSTANCE;

    // ========== МЕТОДЫ ==========

    public abstract boolean CryptProtectData(com.sun.jna.platform.win32.WinCrypt$DATA_BLOB arg0, java.lang.String arg1, com.sun.jna.platform.win32.WinCrypt$DATA_BLOB arg2, com.sun.jna.Pointer arg3, com.sun.jna.platform.win32.WinCrypt$CRYPTPROTECT_PROMPTSTRUCT arg4, int arg5, com.sun.jna.platform.win32.WinCrypt$DATA_BLOB arg6);

    public abstract boolean CryptUnprotectData(com.sun.jna.platform.win32.WinCrypt$DATA_BLOB arg0, com.sun.jna.ptr.PointerByReference arg1, com.sun.jna.platform.win32.WinCrypt$DATA_BLOB arg2, com.sun.jna.Pointer arg3, com.sun.jna.platform.win32.WinCrypt$CRYPTPROTECT_PROMPTSTRUCT arg4, int arg5, com.sun.jna.platform.win32.WinCrypt$DATA_BLOB arg6);

}
