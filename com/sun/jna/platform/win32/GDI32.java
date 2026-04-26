package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/GDI32.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface GDI32 implements com.sun.jna.win32.StdCallLibrary {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.win32.GDI32 INSTANCE;

    // ========== МЕТОДЫ ==========

    public abstract com.sun.jna.platform.win32.WinDef$HRGN ExtCreateRegion(com.sun.jna.Pointer arg0, int arg1, com.sun.jna.platform.win32.WinGDI$RGNDATA arg2);

    public abstract int CombineRgn(com.sun.jna.platform.win32.WinDef$HRGN arg0, com.sun.jna.platform.win32.WinDef$HRGN arg1, com.sun.jna.platform.win32.WinDef$HRGN arg2, int arg3);

    public abstract com.sun.jna.platform.win32.WinDef$HRGN CreateRectRgn(int arg0, int arg1, int arg2, int arg3);

    public abstract com.sun.jna.platform.win32.WinDef$HRGN CreateRoundRectRgn(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5);

    public abstract com.sun.jna.platform.win32.WinDef$HRGN CreatePolyPolygonRgn(com.sun.jna.platform.win32.WinUser$POINT[] arg0, int[] arg1, int arg2, int arg3);

    public abstract boolean SetRectRgn(com.sun.jna.platform.win32.WinDef$HRGN arg0, int arg1, int arg2, int arg3, int arg4);

    public abstract int SetPixel(com.sun.jna.platform.win32.WinDef$HDC arg0, int arg1, int arg2, int arg3);

    public abstract com.sun.jna.platform.win32.WinDef$HDC CreateCompatibleDC(com.sun.jna.platform.win32.WinDef$HDC arg0);

    public abstract boolean DeleteDC(com.sun.jna.platform.win32.WinDef$HDC arg0);

    public abstract com.sun.jna.platform.win32.WinDef$HBITMAP CreateDIBitmap(com.sun.jna.platform.win32.WinDef$HDC arg0, com.sun.jna.platform.win32.WinGDI$BITMAPINFOHEADER arg1, int arg2, com.sun.jna.Pointer arg3, com.sun.jna.platform.win32.WinGDI$BITMAPINFO arg4, int arg5);

    public abstract com.sun.jna.platform.win32.WinDef$HBITMAP CreateDIBSection(com.sun.jna.platform.win32.WinDef$HDC arg0, com.sun.jna.platform.win32.WinGDI$BITMAPINFO arg1, int arg2, com.sun.jna.ptr.PointerByReference arg3, com.sun.jna.Pointer arg4, int arg5);

    public abstract com.sun.jna.platform.win32.WinDef$HBITMAP CreateCompatibleBitmap(com.sun.jna.platform.win32.WinDef$HDC arg0, int arg1, int arg2);

    public abstract com.sun.jna.platform.win32.WinNT$HANDLE SelectObject(com.sun.jna.platform.win32.WinDef$HDC arg0, com.sun.jna.platform.win32.WinNT$HANDLE arg1);

    public abstract boolean DeleteObject(com.sun.jna.platform.win32.WinNT$HANDLE arg0);

    public abstract int GetDeviceCaps(com.sun.jna.platform.win32.WinDef$HDC arg0, int arg1);

    public abstract int GetDIBits(com.sun.jna.platform.win32.WinDef$HDC arg0, com.sun.jna.platform.win32.WinDef$HBITMAP arg1, int arg2, int arg3, com.sun.jna.Pointer arg4, com.sun.jna.platform.win32.WinGDI$BITMAPINFO arg5, int arg6);

}
