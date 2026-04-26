package com.sun.jna.platform.unix;

// Декомпилировано с демаппингом из: com/sun/jna/platform/unix/X11$XErrorEvent.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class X11$XErrorEvent extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public int type;
    public com.sun.jna.platform.unix.X11$Display display;
    public com.sun.jna.platform.unix.X11$XID resourceid;
    public com.sun.jna.NativeLong serial;
    public byte error_code;
    public byte request_code;
    public byte minor_code;

    // ========== МЕТОДЫ ==========

    public X11$XErrorEvent() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
