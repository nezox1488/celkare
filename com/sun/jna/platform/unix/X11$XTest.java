package com.sun.jna.platform.unix;

// Декомпилировано с демаппингом из: com/sun/jna/platform/unix/X11$XTest.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface X11$XTest implements com.sun.jna.Library {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.unix.X11$XTest INSTANCE;

    // ========== МЕТОДЫ ==========

    public abstract boolean XTestQueryExtension(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.ptr.IntByReference arg1, com.sun.jna.ptr.IntByReference arg2, com.sun.jna.ptr.IntByReference arg3, com.sun.jna.ptr.IntByReference arg4);

    public abstract boolean XTestCompareCursorWithWindow(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, com.sun.jna.platform.unix.X11$Cursor arg2);

    public abstract boolean XTestCompareCurrentCursorWithWindow(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1);

    public abstract int XTestFakeKeyEvent(com.sun.jna.platform.unix.X11$Display arg0, int arg1, boolean arg2, com.sun.jna.NativeLong arg3);

    public abstract int XTestFakeButtonEvent(com.sun.jna.platform.unix.X11$Display arg0, int arg1, boolean arg2, com.sun.jna.NativeLong arg3);

    public abstract int XTestFakeMotionEvent(com.sun.jna.platform.unix.X11$Display arg0, int arg1, int arg2, int arg3, com.sun.jna.NativeLong arg4);

    public abstract int XTestFakeRelativeMotionEvent(com.sun.jna.platform.unix.X11$Display arg0, int arg1, int arg2, com.sun.jna.NativeLong arg3);

    public abstract int XTestFakeDeviceKeyEvent(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$XDeviceByReference arg1, int arg2, boolean arg3, com.sun.jna.ptr.IntByReference arg4, int arg5, com.sun.jna.NativeLong arg6);

    public abstract int XTestFakeDeviceButtonEvent(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$XDeviceByReference arg1, int arg2, boolean arg3, com.sun.jna.ptr.IntByReference arg4, int arg5, com.sun.jna.NativeLong arg6);

    public abstract int XTestFakeProximityEvent(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$XDeviceByReference arg1, boolean arg2, com.sun.jna.ptr.IntByReference arg3, int arg4, com.sun.jna.NativeLong arg5);

    public abstract int XTestFakeDeviceMotionEvent(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$XDeviceByReference arg1, boolean arg2, int arg3, com.sun.jna.ptr.IntByReference arg4, int arg5, com.sun.jna.NativeLong arg6);

    public abstract int XTestGrabControl(com.sun.jna.platform.unix.X11$Display arg0, boolean arg1);

    public abstract void XTestSetVisualIDOfVisual(com.sun.jna.platform.unix.X11$Visual arg0, com.sun.jna.platform.unix.X11$VisualID arg1);

    public abstract int XTestDiscard(com.sun.jna.platform.unix.X11$Display arg0);

}
