package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/WinNT$PSID.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WinNT$PSID extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public com.sun.jna.Pointer sid;

    // ========== МЕТОДЫ ==========

    public WinNT$PSID() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinNT$PSID(byte[] arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.jna.Memory.<init>, com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinNT$PSID.getPointer, com.sun.jna.Pointer.write, com.sun.jna.platform.win32.WinNT$PSID.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinNT$PSID(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.jna.Memory.<init>, com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinNT$PSID(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinNT$PSID.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] getBytes() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32.GetLengthSid, com.sun.jna.platform.win32.WinNT$PSID.getPointer, com.sun.jna.Pointer.getByteArray
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
