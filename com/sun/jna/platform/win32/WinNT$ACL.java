package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/WinNT$ACL.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WinNT$ACL extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public byte AclRevision;
    public byte Sbz1;
    public short AclSize;
    public short AceCount;
    public short Sbz2;
    com.sun.jna.platform.win32.WinNT$ACCESS_ACEStructure[] ACEs;

    // ========== МЕТОДЫ ==========

    public WinNT$ACL() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinNT$ACL(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 75
        // Строковые константы: "Unknwon ACE type "
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinNT$ACL.read, com.sun.jna.platform.win32.WinNT$ACL.size, com.sun.jna.Pointer.share, com.sun.jna.Pointer.getByte и другие...
        // Доступ к полям: com.sun.jna.platform.win32.WinNT$ACL.AceCount, com.sun.jna.platform.win32.WinNT$ACL.ACEs, com.sun.jna.platform.win32.WinNT$ACCESS_ACEStructure.AceSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.jna.platform.win32.WinNT$ACCESS_ACEStructure[] getACEStructures() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.win32.WinNT$ACL.ACEs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
