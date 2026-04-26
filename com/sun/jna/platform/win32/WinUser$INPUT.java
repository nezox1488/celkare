package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/WinUser$INPUT.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WinUser$INPUT extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public static final int INPUT_MOUSE = 0;
    public static final int INPUT_KEYBOARD = 1;
    public static final int INPUT_HARDWARE = 2;
    public com.sun.jna.platform.win32.WinDef$DWORD type;
    public com.sun.jna.platform.win32.WinUser$INPUT$INPUT_UNION input;

    // ========== МЕТОДЫ ==========

    public WinUser$INPUT() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinUser$INPUT$INPUT_UNION.<init>
        // Доступ к полям: com.sun.jna.platform.win32.WinUser$INPUT.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinUser$INPUT(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinUser$INPUT$INPUT_UNION.<init>, com.sun.jna.platform.win32.WinUser$INPUT.read
        // Доступ к полям: com.sun.jna.platform.win32.WinUser$INPUT.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
