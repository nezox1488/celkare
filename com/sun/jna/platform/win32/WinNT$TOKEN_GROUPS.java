package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/WinNT$TOKEN_GROUPS.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WinNT$TOKEN_GROUPS extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public int GroupCount;
    public com.sun.jna.platform.win32.WinNT$SID_AND_ATTRIBUTES Group0;

    // ========== МЕТОДЫ ==========

    public WinNT$TOKEN_GROUPS() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinNT$TOKEN_GROUPS(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinNT$TOKEN_GROUPS.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinNT$TOKEN_GROUPS(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.jna.Memory.<init>, com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.jna.platform.win32.WinNT$SID_AND_ATTRIBUTES[] getGroups() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.jna.platform.win32.WinNT$SID_AND_ATTRIBUTES.toArray
        // Доступ к полям: com.sun.jna.platform.win32.WinNT$TOKEN_GROUPS.Group0, com.sun.jna.platform.win32.WinNT$TOKEN_GROUPS.GroupCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
