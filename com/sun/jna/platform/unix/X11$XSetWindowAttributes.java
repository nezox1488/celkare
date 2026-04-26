package com.sun.jna.platform.unix;

// Декомпилировано с демаппингом из: com/sun/jna/platform/unix/X11$XSetWindowAttributes.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class X11$XSetWindowAttributes extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public com.sun.jna.platform.unix.X11$Pixmap background_pixmap;
    public com.sun.jna.NativeLong background_pixel;
    public com.sun.jna.platform.unix.X11$Pixmap border_pixmap;
    public com.sun.jna.NativeLong border_pixel;
    public int bit_gravity;
    public int win_gravity;
    public int backing_store;
    public com.sun.jna.NativeLong backing_planes;
    public com.sun.jna.NativeLong backing_pixel;
    public boolean save_under;
    public com.sun.jna.NativeLong event_mask;
    public com.sun.jna.NativeLong do_not_propagate_mask;
    public boolean override_redirect;
    public com.sun.jna.platform.unix.X11$Colormap colormap;
    public com.sun.jna.platform.unix.X11$Cursor cursor;

    // ========== МЕТОДЫ ==========

    public X11$XSetWindowAttributes() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
