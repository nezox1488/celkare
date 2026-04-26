package com.sun.jna.platform.unix;

// Декомпилировано с демаппингом из: com/sun/jna/platform/unix/X11$XMotionEvent.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class X11$XMotionEvent extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public int type;
    public com.sun.jna.NativeLong serial;
    public int send_event;
    public com.sun.jna.platform.unix.X11$Display display;
    public com.sun.jna.platform.unix.X11$Window window;
    public com.sun.jna.platform.unix.X11$Window root;
    public com.sun.jna.platform.unix.X11$Window subwindow;
    public com.sun.jna.NativeLong time;
    public int x;
    public int y;
    public int x_root;
    public int y_root;
    public int state;
    public byte is_hint;
    public int same_screen;

    // ========== МЕТОДЫ ==========

    public X11$XMotionEvent() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
