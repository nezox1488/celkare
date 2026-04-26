package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Winsvc$SERVICE_STATUS.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class Winsvc$SERVICE_STATUS extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public int dwServiceType;
    public int dwCurrentState;
    public int dwControlsAccepted;
    public int dwWin32ExitCode;
    public int dwServiceSpecificExitCode;
    public int dwCheckPoint;
    public int dwWaitHint;

    // ========== МЕТОДЫ ==========

    public Winsvc$SERVICE_STATUS() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
