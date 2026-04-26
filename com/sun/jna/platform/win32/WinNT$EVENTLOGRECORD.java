package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/WinNT$EVENTLOGRECORD.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WinNT$EVENTLOGRECORD extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public com.sun.jna.platform.win32.WinDef$DWORD Length;
    public com.sun.jna.platform.win32.WinDef$DWORD Reserved;
    public com.sun.jna.platform.win32.WinDef$DWORD RecordNumber;
    public com.sun.jna.platform.win32.WinDef$DWORD TimeGenerated;
    public com.sun.jna.platform.win32.WinDef$DWORD TimeWritten;
    public com.sun.jna.platform.win32.WinDef$DWORD EventID;
    public com.sun.jna.platform.win32.WinDef$WORD EventType;
    public com.sun.jna.platform.win32.WinDef$WORD NumStrings;
    public com.sun.jna.platform.win32.WinDef$WORD EventCategory;
    public com.sun.jna.platform.win32.WinDef$WORD ReservedFlags;
    public com.sun.jna.platform.win32.WinDef$DWORD ClosingRecordNumber;
    public com.sun.jna.platform.win32.WinDef$DWORD StringOffset;
    public com.sun.jna.platform.win32.WinDef$DWORD UserSidLength;
    public com.sun.jna.platform.win32.WinDef$DWORD UserSidOffset;
    public com.sun.jna.platform.win32.WinDef$DWORD DataLength;
    public com.sun.jna.platform.win32.WinDef$DWORD DataOffset;

    // ========== МЕТОДЫ ==========

    public WinNT$EVENTLOGRECORD() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinNT$EVENTLOGRECORD(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinNT$EVENTLOGRECORD.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
