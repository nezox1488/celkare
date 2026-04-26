package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/WinUser$KEYBDINPUT.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WinUser$KEYBDINPUT extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public static final int KEYEVENTF_EXTENDEDKEY = 1;
    public static final int KEYEVENTF_KEYUP = 2;
    public static final int KEYEVENTF_UNICODE = 4;
    public static final int KEYEVENTF_SCANCODE = 8;
    public com.sun.jna.platform.win32.WinDef$WORD wVk;
    public com.sun.jna.platform.win32.WinDef$WORD wScan;
    public com.sun.jna.platform.win32.WinDef$DWORD dwFlags;
    public com.sun.jna.platform.win32.WinDef$DWORD time;
    public com.sun.jna.platform.win32.BaseTSD$ULONG_PTR dwExtraInfo;

    // ========== МЕТОДЫ ==========

    public WinUser$KEYBDINPUT() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinUser$KEYBDINPUT(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinUser$KEYBDINPUT.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
