package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Wdm$KEY_BASIC_INFORMATION.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class Wdm$KEY_BASIC_INFORMATION extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public long LastWriteTime;
    public int TitleIndex;
    public int NameLength;
    public char[] Name;

    // ========== МЕТОДЫ ==========

    public Wdm$KEY_BASIC_INFORMATION() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Wdm$KEY_BASIC_INFORMATION(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.Wdm$KEY_BASIC_INFORMATION.allocateMemory
        // Доступ к полям: com.sun.jna.platform.win32.Wdm$KEY_BASIC_INFORMATION.NameLength, com.sun.jna.platform.win32.Wdm$KEY_BASIC_INFORMATION.Name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Wdm$KEY_BASIC_INFORMATION(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.Wdm$KEY_BASIC_INFORMATION.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.Native.toString
        // Доступ к полям: com.sun.jna.platform.win32.Wdm$KEY_BASIC_INFORMATION.Name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void read() {
        // Байткод инструкций: 14
        // Строковые константы: "Name"
        // Вызовы методов: com.sun.jna.Structure.read, com.sun.jna.platform.win32.Wdm$KEY_BASIC_INFORMATION.readField
        // Доступ к полям: com.sun.jna.platform.win32.Wdm$KEY_BASIC_INFORMATION.NameLength, com.sun.jna.platform.win32.Wdm$KEY_BASIC_INFORMATION.Name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
