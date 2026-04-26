package com.sun.jna.platform.unix;

// Декомпилировано с демаппингом из: com/sun/jna/platform/unix/X11$XKeyboardStateRef.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class X11$XKeyboardStateRef extends com.sun.jna.Structure implements com.sun.jna.Structure$ByReference {

    // ========== ПОЛЯ ==========
    public int key_click_percent;
    public int bell_percent;
    public int bell_pitch;
    public int bell_duration;
    public com.sun.jna.NativeLong led_mask;
    public int global_auto_repeat;
    public byte[] auto_repeats;

    // ========== МЕТОДЫ ==========

    public X11$XKeyboardStateRef() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.Structure.<init>
        // Доступ к полям: com.sun.jna.platform.unix.X11$XKeyboardStateRef.auto_repeats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 42
        // Строковые константы: "XKeyboardStateByReference{key_...", ", bell_percent=", ", bell_pitch=" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.sun.jna.platform.unix.X11$XKeyboardStateRef.key_click_percent, com.sun.jna.platform.unix.X11$XKeyboardStateRef.bell_percent, com.sun.jna.platform.unix.X11$XKeyboardStateRef.bell_pitch, com.sun.jna.platform.unix.X11$XKeyboardStateRef.bell_duration, com.sun.jna.platform.unix.X11$XKeyboardStateRef.led_mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
