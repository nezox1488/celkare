package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Version.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface Version implements com.sun.jna.win32.StdCallLibrary {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.win32.Version INSTANCE;

    // ========== МЕТОДЫ ==========

    public abstract int GetFileVersionInfoSize(java.lang.String arg0, com.sun.jna.ptr.IntByReference arg1);

    public abstract boolean GetFileVersionInfo(java.lang.String arg0, int arg1, int arg2, com.sun.jna.Pointer arg3);

    public abstract boolean VerQueryValue(com.sun.jna.Pointer arg0, java.lang.String arg1, com.sun.jna.ptr.PointerByReference arg2, com.sun.jna.ptr.IntByReference arg3);

}
