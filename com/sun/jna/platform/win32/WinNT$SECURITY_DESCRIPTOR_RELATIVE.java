package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/WinNT$SECURITY_DESCRIPTOR_RELATIVE.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WinNT$SECURITY_DESCRIPTOR_RELATIVE extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public byte Revision;
    public byte Sbz1;
    public short Control;
    public int Owner;
    public int Group;
    public int Sacl;
    public int Dacl;
    private com.sun.jna.platform.win32.WinNT$ACL DACL;

    // ========== МЕТОДЫ ==========

    public WinNT$SECURITY_DESCRIPTOR_RELATIVE() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.<init>
        // Доступ к полям: com.sun.jna.platform.win32.WinNT$SECURITY_DESCRIPTOR_RELATIVE.DACL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinNT$SECURITY_DESCRIPTOR_RELATIVE(byte[] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.jna.Memory.<init>, com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinNT$SECURITY_DESCRIPTOR_RELATIVE.getPointer, com.sun.jna.Pointer.write, com.sun.jna.platform.win32.WinNT$SECURITY_DESCRIPTOR_RELATIVE.setDacl
        // Доступ к полям: com.sun.jna.platform.win32.WinNT$SECURITY_DESCRIPTOR_RELATIVE.DACL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinNT$SECURITY_DESCRIPTOR_RELATIVE(com.sun.jna.Memory arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinNT$SECURITY_DESCRIPTOR_RELATIVE.setDacl
        // Доступ к полям: com.sun.jna.platform.win32.WinNT$SECURITY_DESCRIPTOR_RELATIVE.DACL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.jna.platform.win32.WinNT$ACL getDiscretionaryACL() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.win32.WinNT$SECURITY_DESCRIPTOR_RELATIVE.DACL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void setDacl() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.jna.platform.win32.WinNT$SECURITY_DESCRIPTOR_RELATIVE.read, com.sun.jna.platform.win32.WinNT$SECURITY_DESCRIPTOR_RELATIVE.getPointer, com.sun.jna.Pointer.share, com.sun.jna.platform.win32.WinNT$ACL.<init>
        // Доступ к полям: com.sun.jna.platform.win32.WinNT$SECURITY_DESCRIPTOR_RELATIVE.Dacl, com.sun.jna.platform.win32.WinNT$SECURITY_DESCRIPTOR_RELATIVE.DACL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
