package com.sun.jna.platform.unix;

// Декомпилировано с демаппингом из: com/sun/jna/platform/unix/X11$Xrender.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface X11$Xrender implements com.sun.jna.Library {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.unix.X11$Xrender INSTANCE;
    public static final int PictTypeIndexed = 0;
    public static final int PictTypeDirect = 1;

    // ========== МЕТОДЫ ==========

    public abstract com.sun.jna.platform.unix.X11$Xrender$XRenderPictFormat XRenderFindVisualFormat(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Visual arg1);

}
