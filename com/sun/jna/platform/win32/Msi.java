package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Msi.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface Msi implements com.sun.jna.win32.StdCallLibrary {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.win32.Msi INSTANCE;
    public static final int INSTALLSTATE_NOTUSED = -7;
    public static final int INSTALLSTATE_BADCONFIG = -6;
    public static final int INSTALLSTATE_INCOMPLETE = -5;
    public static final int INSTALLSTATE_SOURCEABSENT = -4;
    public static final int INSTALLSTATE_MOREDATA = -3;
    public static final int INSTALLSTATE_INVALIDARG = -2;
    public static final int INSTALLSTATE_UNKNOWN = -1;
    public static final int INSTALLSTATE_BROKEN = 0;
    public static final int INSTALLSTATE_ADVERTISED = 1;
    public static final int INSTALLSTATE_REMOVED = 1;
    public static final int INSTALLSTATE_ABSENT = 2;
    public static final int INSTALLSTATE_LOCAL = 3;
    public static final int INSTALLSTATE_SOURCE = 4;
    public static final int INSTALLSTATE_DEFAULT = 5;

    // ========== МЕТОДЫ ==========

    public abstract int MsiGetComponentPath(java.lang.String arg0, java.lang.String arg1, char[] arg2, com.sun.jna.ptr.IntByReference arg3);

    public abstract int MsiLocateComponent(java.lang.String arg0, char[] arg1, com.sun.jna.ptr.IntByReference arg2);

    public abstract int MsiGetProductCode(java.lang.String arg0, char[] arg1);

    public abstract int MsiEnumComponents(com.sun.jna.platform.win32.WinDef$DWORD arg0, char[] arg1);

}
