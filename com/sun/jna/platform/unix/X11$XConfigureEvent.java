package com.sun.jna.platform.unix;

// Декомпилировано с демаппингом из: com/sun/jna/platform/unix/X11$XConfigureEvent.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class X11$XConfigureEvent extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public int type;
    public com.sun.jna.NativeLong serial;
    public int send_event;
    public com.sun.jna.platform.unix.X11$Display display;
    public com.sun.jna.platform.unix.X11$Window event;
    public com.sun.jna.platform.unix.X11$Window window;
    public int x;
    public int y;
    public int width;
    public int height;
    public int border_width;
    public com.sun.jna.platform.unix.X11$Window above;
    public int override_redirect;

    // ========== МЕТОДЫ ==========

    public X11$XConfigureEvent() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
