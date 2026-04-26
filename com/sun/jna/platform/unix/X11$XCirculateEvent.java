package com.sun.jna.platform.unix;

// Декомпилировано с демаппингом из: com/sun/jna/platform/unix/X11$XCirculateEvent.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class X11$XCirculateEvent extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public int type;
    public com.sun.jna.NativeLong serial;
    public int send_event;
    public com.sun.jna.platform.unix.X11$Display display;
    public com.sun.jna.platform.unix.X11$Window event;
    public com.sun.jna.platform.unix.X11$Window window;
    public int place;

    // ========== МЕТОДЫ ==========

    public X11$XCirculateEvent() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
