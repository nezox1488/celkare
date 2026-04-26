package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Ole32.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface Ole32 implements com.sun.jna.win32.StdCallLibrary {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.win32.Ole32 INSTANCE;

    // ========== МЕТОДЫ ==========

    public abstract com.sun.jna.platform.win32.WinNT$HRESULT CoCreateGuid(com.sun.jna.platform.win32.Guid$GUID$ByReference arg0);

    public abstract int StringFromGUID2(com.sun.jna.platform.win32.Guid$GUID$ByReference arg0, char[] arg1, int arg2);

    public abstract com.sun.jna.platform.win32.WinNT$HRESULT IIDFromString(java.lang.String arg0, com.sun.jna.platform.win32.Guid$GUID$ByReference arg1);

    public abstract com.sun.jna.platform.win32.WinNT$HRESULT CoInitializeEx(com.sun.jna.Pointer arg0, int arg1);

    public abstract void CoUninitialize();

    public abstract com.sun.jna.platform.win32.WinNT$HRESULT CoCreateInstance(com.sun.jna.platform.win32.Guid$GUID arg0, com.sun.jna.Pointer arg1, int arg2, com.sun.jna.platform.win32.Guid$GUID arg3, com.sun.jna.ptr.PointerByReference arg4);

}
