package com.sun.jna.platform.unix;

// Декомпилировано с демаппингом из: com/sun/jna/platform/unix/X11$Xext.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface X11$Xext implements com.sun.jna.Library {

    // ========== ПОЛЯ ==========
    public static final com.sun.jna.platform.unix.X11$Xext INSTANCE;
    public static final int ShapeBounding = 0;
    public static final int ShapeClip = 1;
    public static final int ShapeInput = 2;
    public static final int ShapeSet = 0;
    public static final int ShapeUnion = 1;
    public static final int ShapeIntersect = 2;
    public static final int ShapeSubtract = 3;
    public static final int ShapeInvert = 4;

    // ========== МЕТОДЫ ==========

    public abstract void XShapeCombineMask(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, int arg2, int arg3, int arg4, com.sun.jna.platform.unix.X11$Pixmap arg5, int arg6);

}
