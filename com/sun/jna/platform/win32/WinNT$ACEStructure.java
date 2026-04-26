package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/WinNT$ACEStructure.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class WinNT$ACEStructure extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public byte AceType;
    public byte AceFlags;
    public short AceSize;
    com.sun.jna.platform.win32.WinNT$PSID psid;

    // ========== МЕТОДЫ ==========

    public WinNT$ACEStructure(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getSidString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32Util.convertSidToStringSid
        // Доступ к полям: com.sun.jna.platform.win32.WinNT$ACEStructure.psid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.jna.platform.win32.WinNT$PSID getSID() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.win32.WinNT$ACEStructure.psid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
