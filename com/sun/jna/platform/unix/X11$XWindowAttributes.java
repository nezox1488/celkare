package com.sun.jna.platform.unix;

// Декомпилировано с демаппингом из: com/sun/jna/platform/unix/X11$XWindowAttributes.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class X11$XWindowAttributes extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public int x;
    public int y;
    public int width;
    public int height;
    public int border_width;
    public int depth;
    public com.sun.jna.platform.unix.X11$Visual visual;
    public com.sun.jna.platform.unix.X11$Window root;
    public int c_class;
    public int bit_gravity;
    public int win_gravity;
    public int backing_store;
    public com.sun.jna.NativeLong backing_planes;
    public com.sun.jna.NativeLong backing_pixel;
    public boolean save_under;
    public com.sun.jna.platform.unix.X11$Colormap colormap;
    public boolean map_installed;
    public int map_state;
    public com.sun.jna.NativeLong all_event_masks;
    public com.sun.jna.NativeLong your_event_mask;
    public com.sun.jna.NativeLong do_not_propagate_mask;
    public boolean override_redirect;
    public com.sun.jna.platform.unix.X11$Screen screen;

    // ========== МЕТОДЫ ==========

    public X11$XWindowAttributes() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
