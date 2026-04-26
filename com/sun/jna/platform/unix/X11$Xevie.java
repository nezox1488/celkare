package com.sun.jna.platform.unix;

// Декомпилировано с демаппингом из: com/sun/jna/platform/unix/X11$Xevie.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface X11$Xevie implements com.sun.jna.Library {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.unix.X11$Xevie INSTANCE;
    public static final int XEVIE_UNMODIFIED = 0;
    public static final int XEVIE_MODIFIED = 1;

    // ========== МЕТОДЫ ==========

    public abstract boolean XevieQueryVersion(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.ptr.IntByReference arg1, com.sun.jna.ptr.IntByReference arg2);

    public abstract int XevieStart(com.sun.jna.platform.unix.X11$Display arg0);

    public abstract int XevieEnd(com.sun.jna.platform.unix.X11$Display arg0);

    public abstract int XevieSendEvent(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$XEvent arg1, int arg2);

    public abstract int XevieSelectInput(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.NativeLong arg1);

}
