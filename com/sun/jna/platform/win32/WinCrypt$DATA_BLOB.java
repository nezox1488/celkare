package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/WinCrypt$DATA_BLOB.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WinCrypt$DATA_BLOB extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public int cbData;
    public com.sun.jna.Pointer pbData;

    // ========== МЕТОДЫ ==========

    public WinCrypt$DATA_BLOB() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinCrypt$DATA_BLOB(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinCrypt$DATA_BLOB.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinCrypt$DATA_BLOB(byte[] arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.Memory.<init>, com.sun.jna.Pointer.write, com.sun.jna.platform.win32.WinCrypt$DATA_BLOB.allocateMemory
        // Доступ к полям: com.sun.jna.platform.win32.WinCrypt$DATA_BLOB.pbData, com.sun.jna.platform.win32.WinCrypt$DATA_BLOB.cbData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinCrypt$DATA_BLOB(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Native.toByteArray, com.sun.jna.platform.win32.WinCrypt$DATA_BLOB.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] getData() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.jna.Pointer.getByteArray
        // Доступ к полям: com.sun.jna.platform.win32.WinCrypt$DATA_BLOB.pbData, com.sun.jna.platform.win32.WinCrypt$DATA_BLOB.cbData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
