package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/WinCrypt$CRYPTPROTECT_PROMPTSTRUCT.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WinCrypt$CRYPTPROTECT_PROMPTSTRUCT extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public int cbSize;
    public int dwPromptFlags;
    public com.sun.jna.platform.win32.WinDef$HWND hwndApp;
    public java.lang.String szPrompt;

    // ========== МЕТОДЫ ==========

    public WinCrypt$CRYPTPROTECT_PROMPTSTRUCT() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinCrypt$CRYPTPROTECT_PROMPTSTRUCT(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinCrypt$CRYPTPROTECT_PROMPTSTRUCT.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
