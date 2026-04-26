package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Shell32.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface Shell32 implements com.sun.jna.platform.win32.ShellAPI, com.sun.jna.win32.StdCallLibrary {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.win32.Shell32 INSTANCE;

    // ========== МЕТОДЫ ==========

    public abstract int SHFileOperation(com.sun.jna.platform.win32.ShellAPI$SHFILEOPSTRUCT arg0);

    public abstract com.sun.jna.platform.win32.WinNT$HRESULT SHGetFolderPath(com.sun.jna.platform.win32.WinDef$HWND arg0, int arg1, com.sun.jna.platform.win32.WinNT$HANDLE arg2, com.sun.jna.platform.win32.WinDef$DWORD arg3, char[] arg4);

    public abstract com.sun.jna.platform.win32.WinNT$HRESULT SHGetDesktopFolder(com.sun.jna.ptr.PointerByReference arg0);

    public abstract com.sun.jna.platform.win32.WinDef$HINSTANCE ShellExecute(com.sun.jna.platform.win32.WinDef$HWND arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, int arg5);

}
