package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Tlhelp32$PROCESSENTRY32.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class Tlhelp32$PROCESSENTRY32 extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public com.sun.jna.platform.win32.WinDef$DWORD dwSize;
    public com.sun.jna.platform.win32.WinDef$DWORD cntUsage;
    public com.sun.jna.platform.win32.WinDef$DWORD th32ProcessID;
    public com.sun.jna.platform.win32.BaseTSD$ULONG_PTR th32DefaultHeapID;
    public com.sun.jna.platform.win32.WinDef$DWORD th32ModuleID;
    public com.sun.jna.platform.win32.WinDef$DWORD cntThreads;
    public com.sun.jna.platform.win32.WinDef$DWORD th32ParentProcessID;
    public com.sun.jna.platform.win32.WinDef$LONG pcPriClassBase;
    public com.sun.jna.platform.win32.WinDef$DWORD dwFlags;
    public char[] szExeFile;

    // ========== МЕТОДЫ ==========

    public Tlhelp32$PROCESSENTRY32() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.Tlhelp32$PROCESSENTRY32.size, com.sun.jna.platform.win32.WinDef$DWORD.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Tlhelp32$PROCESSENTRY32.szExeFile, com.sun.jna.platform.win32.Tlhelp32$PROCESSENTRY32.dwSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Tlhelp32$PROCESSENTRY32(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.Tlhelp32$PROCESSENTRY32.read
        // Доступ к полям: com.sun.jna.platform.win32.Tlhelp32$PROCESSENTRY32.szExeFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
