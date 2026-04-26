package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/WinBase$PROCESS_INFORMATION.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WinBase$PROCESS_INFORMATION extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public com.sun.jna.platform.win32.WinNT$HANDLE hProcess;
    public com.sun.jna.platform.win32.WinNT$HANDLE hThread;
    public com.sun.jna.platform.win32.WinDef$DWORD dwProcessId;
    public com.sun.jna.platform.win32.WinDef$DWORD dwThreadId;

    // ========== МЕТОДЫ ==========

    public WinBase$PROCESS_INFORMATION() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinBase$PROCESS_INFORMATION(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinBase$PROCESS_INFORMATION.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
