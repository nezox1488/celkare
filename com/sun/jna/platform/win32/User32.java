package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/User32.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface User32 implements com.sun.jna.win32.StdCallLibrary, com.sun.jna.platform.win32.WinUser {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.win32.User32 INSTANCE;

    // ========== МЕТОДЫ ==========

    public abstract com.sun.jna.platform.win32.WinDef$HDC GetDC(com.sun.jna.platform.win32.WinDef$HWND arg0);

    public abstract int ReleaseDC(com.sun.jna.platform.win32.WinDef$HWND arg0, com.sun.jna.platform.win32.WinDef$HDC arg1);

    public abstract com.sun.jna.platform.win32.WinDef$HWND FindWindow(java.lang.String arg0, java.lang.String arg1);

    public abstract int GetClassName(com.sun.jna.platform.win32.WinDef$HWND arg0, char[] arg1, int arg2);

    public abstract boolean GetGUIThreadInfo(int arg0, com.sun.jna.platform.win32.WinUser$GUITHREADINFO arg1);

    public abstract boolean GetWindowInfo(com.sun.jna.platform.win32.WinDef$HWND arg0, com.sun.jna.platform.win32.WinUser$WINDOWINFO arg1);

    public abstract boolean GetWindowRect(com.sun.jna.platform.win32.WinDef$HWND arg0, com.sun.jna.platform.win32.WinDef$RECT arg1);

    public abstract int GetWindowText(com.sun.jna.platform.win32.WinDef$HWND arg0, char[] arg1, int arg2);

    public abstract int GetWindowTextLength(com.sun.jna.platform.win32.WinDef$HWND arg0);

    public abstract int GetWindowModuleFileName(com.sun.jna.platform.win32.WinDef$HWND arg0, char[] arg1, int arg2);

    public abstract int GetWindowThreadProcessId(com.sun.jna.platform.win32.WinDef$HWND arg0, com.sun.jna.ptr.IntByReference arg1);

    public abstract boolean EnumWindows(com.sun.jna.platform.win32.WinUser$WNDENUMPROC arg0, com.sun.jna.Pointer arg1);

    public abstract boolean EnumChildWindows(com.sun.jna.platform.win32.WinDef$HWND arg0, com.sun.jna.platform.win32.WinUser$WNDENUMPROC arg1, com.sun.jna.Pointer arg2);

    public abstract boolean EnumThreadWindows(int arg0, com.sun.jna.platform.win32.WinUser$WNDENUMPROC arg1, com.sun.jna.Pointer arg2);

    public abstract boolean FlashWindowEx(com.sun.jna.platform.win32.WinUser$FLASHWINFO arg0);

    public abstract com.sun.jna.platform.win32.WinDef$HICON LoadIcon(com.sun.jna.platform.win32.WinDef$HINSTANCE arg0, java.lang.String arg1);

    public abstract com.sun.jna.platform.win32.WinNT$HANDLE LoadImage(com.sun.jna.platform.win32.WinDef$HINSTANCE arg0, java.lang.String arg1, int arg2, int arg3, int arg4, int arg5);

    public abstract boolean DestroyIcon(com.sun.jna.platform.win32.WinDef$HICON arg0);

    public abstract int GetWindowLong(com.sun.jna.platform.win32.WinDef$HWND arg0, int arg1);

    public abstract int SetWindowLong(com.sun.jna.platform.win32.WinDef$HWND arg0, int arg1, int arg2);

    public abstract com.sun.jna.Pointer SetWindowLong(com.sun.jna.platform.win32.WinDef$HWND arg0, int arg1, com.sun.jna.Pointer arg2);

    public abstract com.sun.jna.platform.win32.BaseTSD$LONG_PTR GetWindowLongPtr(com.sun.jna.platform.win32.WinDef$HWND arg0, int arg1);

    public abstract com.sun.jna.platform.win32.BaseTSD$LONG_PTR SetWindowLongPtr(com.sun.jna.platform.win32.WinDef$HWND arg0, int arg1, com.sun.jna.platform.win32.BaseTSD$LONG_PTR arg2);

    public abstract com.sun.jna.Pointer SetWindowLongPtr(com.sun.jna.platform.win32.WinDef$HWND arg0, int arg1, com.sun.jna.Pointer arg2);

    public abstract boolean SetLayeredWindowAttributes(com.sun.jna.platform.win32.WinDef$HWND arg0, int arg1, byte arg2, int arg3);

    public abstract boolean GetLayeredWindowAttributes(com.sun.jna.platform.win32.WinDef$HWND arg0, com.sun.jna.ptr.IntByReference arg1, com.sun.jna.ptr.ByteByReference arg2, com.sun.jna.ptr.IntByReference arg3);

    public abstract boolean UpdateLayeredWindow(com.sun.jna.platform.win32.WinDef$HWND arg0, com.sun.jna.platform.win32.WinDef$HDC arg1, com.sun.jna.platform.win32.WinUser$POINT arg2, com.sun.jna.platform.win32.WinUser$SIZE arg3, com.sun.jna.platform.win32.WinDef$HDC arg4, com.sun.jna.platform.win32.WinUser$POINT arg5, int arg6, com.sun.jna.platform.win32.WinUser$BLENDFUNCTION arg7, int arg8);

    public abstract int SetWindowRgn(com.sun.jna.platform.win32.WinDef$HWND arg0, com.sun.jna.platform.win32.WinDef$HRGN arg1, boolean arg2);

    public abstract boolean GetKeyboardState(byte[] arg0);

    public abstract short GetAsyncKeyState(int arg0);

    public abstract com.sun.jna.platform.win32.WinUser$HHOOK SetWindowsHookEx(int arg0, com.sun.jna.platform.win32.WinUser$HOOKPROC arg1, com.sun.jna.platform.win32.WinDef$HINSTANCE arg2, int arg3);

    public abstract com.sun.jna.platform.win32.WinDef$LRESULT CallNextHookEx(com.sun.jna.platform.win32.WinUser$HHOOK arg0, int arg1, com.sun.jna.platform.win32.WinDef$WPARAM arg2, com.sun.jna.platform.win32.WinDef$LPARAM arg3);

    public abstract com.sun.jna.platform.win32.WinDef$LRESULT CallNextHookEx(com.sun.jna.platform.win32.WinUser$HHOOK arg0, int arg1, com.sun.jna.platform.win32.WinDef$WPARAM arg2, com.sun.jna.Pointer arg3);

    public abstract boolean UnhookWindowsHookEx(com.sun.jna.platform.win32.WinUser$HHOOK arg0);

    public abstract int GetMessage(com.sun.jna.platform.win32.WinUser$MSG arg0, com.sun.jna.platform.win32.WinDef$HWND arg1, int arg2, int arg3);

    public abstract boolean PeekMessage(com.sun.jna.platform.win32.WinUser$MSG arg0, com.sun.jna.platform.win32.WinDef$HWND arg1, int arg2, int arg3, int arg4);

    public abstract boolean TranslateMessage(com.sun.jna.platform.win32.WinUser$MSG arg0);

    public abstract com.sun.jna.platform.win32.WinDef$LRESULT DispatchMessage(com.sun.jna.platform.win32.WinUser$MSG arg0);

    public abstract void PostMessage(com.sun.jna.platform.win32.WinDef$HWND arg0, int arg1, com.sun.jna.platform.win32.WinDef$WPARAM arg2, com.sun.jna.platform.win32.WinDef$LPARAM arg3);

    public abstract void PostQuitMessage(int arg0);

    public abstract int GetSystemMetrics(int arg0);

    public abstract com.sun.jna.platform.win32.WinDef$HWND SetParent(com.sun.jna.platform.win32.WinDef$HWND arg0, com.sun.jna.platform.win32.WinDef$HWND arg1);

    public abstract boolean IsWindowVisible(com.sun.jna.platform.win32.WinDef$HWND arg0);

    public abstract boolean MoveWindow(com.sun.jna.platform.win32.WinDef$HWND arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5);

    public abstract boolean SetWindowPos(com.sun.jna.platform.win32.WinDef$HWND arg0, com.sun.jna.platform.win32.WinDef$HWND arg1, int arg2, int arg3, int arg4, int arg5, int arg6);

    public abstract boolean AttachThreadInput(com.sun.jna.platform.win32.WinDef$DWORD arg0, com.sun.jna.platform.win32.WinDef$DWORD arg1, boolean arg2);

    public abstract boolean SetForegroundWindow(com.sun.jna.platform.win32.WinDef$HWND arg0);

    public abstract com.sun.jna.platform.win32.WinDef$HWND GetForegroundWindow();

    public abstract com.sun.jna.platform.win32.WinDef$HWND SetFocus(com.sun.jna.platform.win32.WinDef$HWND arg0);

    public abstract com.sun.jna.platform.win32.WinDef$DWORD SendInput(com.sun.jna.platform.win32.WinDef$DWORD arg0, com.sun.jna.platform.win32.WinUser$INPUT[] arg1, int arg2);

    public abstract com.sun.jna.platform.win32.WinDef$DWORD WaitForInputIdle(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.platform.win32.WinDef$DWORD arg1);

    public abstract boolean InvalidateRect(com.sun.jna.platform.win32.WinDef$HWND arg0, com.sun.jna.Structure$ByReference arg1, boolean arg2);

    public abstract boolean RedrawWindow(com.sun.jna.platform.win32.WinDef$HWND arg0, com.sun.jna.Structure$ByReference arg1, com.sun.jna.platform.win32.WinDef$HRGN arg2, com.sun.jna.platform.win32.WinDef$DWORD arg3);

    public abstract com.sun.jna.platform.win32.WinDef$HWND GetWindow(com.sun.jna.platform.win32.WinDef$HWND arg0, com.sun.jna.platform.win32.WinDef$DWORD arg1);

    public abstract boolean UpdateWindow(com.sun.jna.platform.win32.WinDef$HWND arg0);

    public abstract boolean ShowWindow(com.sun.jna.platform.win32.WinDef$HWND arg0, int arg1);

    public abstract boolean CloseWindow(com.sun.jna.platform.win32.WinDef$HWND arg0);

    public abstract boolean RegisterHotKey(com.sun.jna.platform.win32.WinDef$HWND arg0, int arg1, int arg2, int arg3);

    public abstract boolean UnregisterHotKey(com.sun.jna.Pointer arg0, int arg1);

}
