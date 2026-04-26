package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/WinNT$OSVERSIONINFOEX.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WinNT$OSVERSIONINFOEX extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public com.sun.jna.platform.win32.WinDef$DWORD dwOSVersionInfoSize;
    public com.sun.jna.platform.win32.WinDef$DWORD dwMajorVersion;
    public com.sun.jna.platform.win32.WinDef$DWORD dwMinorVersion;
    public com.sun.jna.platform.win32.WinDef$DWORD dwBuildNumber;
    public com.sun.jna.platform.win32.WinDef$DWORD dwPlatformId;
    public char[] szCSDVersion;
    public com.sun.jna.platform.win32.WinDef$WORD wServicePackMajor;
    public com.sun.jna.platform.win32.WinDef$WORD wServicePackMinor;
    public com.sun.jna.platform.win32.WinDef$WORD wSuiteMask;
    public byte wProductType;
    public byte wReserved;

    // ========== МЕТОДЫ ==========

    public WinNT$OSVERSIONINFOEX() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX.size, com.sun.jna.platform.win32.WinDef$DWORD.<init>
        // Доступ к полям: com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX.szCSDVersion, com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX.dwOSVersionInfoSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinNT$OSVERSIONINFOEX(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX.useMemory, com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
