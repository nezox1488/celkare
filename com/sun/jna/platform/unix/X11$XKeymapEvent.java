package com.sun.jna.platform.unix;

// Декомпилировано с демаппингом из: com/sun/jna/platform/unix/X11$XKeymapEvent.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class X11$XKeymapEvent extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public int type;
    public com.sun.jna.NativeLong serial;
    public int send_event;
    public com.sun.jna.platform.unix.X11$Display display;
    public com.sun.jna.platform.unix.X11$Window window;
    public byte[] key_vector;

    // ========== МЕТОДЫ ==========

    public X11$XKeymapEvent() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.Structure.<init>
        // Доступ к полям: com.sun.jna.platform.unix.X11$XKeymapEvent.key_vector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
