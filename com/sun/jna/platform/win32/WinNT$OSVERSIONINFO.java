package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/WinNT$OSVERSIONINFO.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WinNT$OSVERSIONINFO extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public com.sun.jna.platform.win32.WinDef$DWORD dwOSVersionInfoSize;
    public com.sun.jna.platform.win32.WinDef$DWORD dwMajorVersion;
    public com.sun.jna.platform.win32.WinDef$DWORD dwMinorVersion;
    public com.sun.jna.platform.win32.WinDef$DWORD dwBuildNumber;
    public com.sun.jna.platform.win32.WinDef$DWORD dwPlatformId;
    public char[] szCSDVersion;

    // ========== МЕТОДЫ ==========

    public WinNT$OSVERSIONINFO() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinNT$OSVERSIONINFO.size, com.sun.jna.platform.win32.WinDef$DWORD.<init>
        // Доступ к полям: com.sun.jna.platform.win32.WinNT$OSVERSIONINFO.szCSDVersion, com.sun.jna.platform.win32.WinNT$OSVERSIONINFO.dwOSVersionInfoSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinNT$OSVERSIONINFO(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinNT$OSVERSIONINFO.useMemory, com.sun.jna.platform.win32.WinNT$OSVERSIONINFO.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
