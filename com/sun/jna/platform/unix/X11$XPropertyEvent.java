package com.sun.jna.platform.unix;

// Декомпилировано с демаппингом из: com/sun/jna/platform/unix/X11$XPropertyEvent.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class X11$XPropertyEvent extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public int type;
    public com.sun.jna.NativeLong serial;
    public int send_event;
    public com.sun.jna.platform.unix.X11$Display display;
    public com.sun.jna.platform.unix.X11$Window window;
    public com.sun.jna.platform.unix.X11$Atom atom;
    public com.sun.jna.NativeLong time;
    public int state;

    // ========== МЕТОДЫ ==========

    public X11$XPropertyEvent() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
