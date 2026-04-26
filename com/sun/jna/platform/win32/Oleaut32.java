package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Oleaut32.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface Oleaut32 implements com.sun.jna.win32.StdCallLibrary {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.win32.Oleaut32 INSTANCE;

    // ========== МЕТОДЫ ==========

    public abstract com.sun.jna.Pointer SysAllocString(java.lang.String arg0);

    public abstract void SysFreeString(com.sun.jna.Pointer arg0);

}
