package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/WinNT$FILE_NOTIFY_INFORMATION.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WinNT$FILE_NOTIFY_INFORMATION extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public int NextEntryOffset;
    public int Action;
    public int FileNameLength;
    public char[] FileName;

    // ========== МЕТОДЫ ==========

    private WinNT$FILE_NOTIFY_INFORMATION() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.Structure.<init>
        // Доступ к полям: com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION.FileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinNT$FILE_NOTIFY_INFORMATION(int arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "Size must greater than ", ", requested "
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION.size, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION.FileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFilename() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.String.<init>
        // Доступ к полям: com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION.FileName, com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION.FileNameLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void read() {
        // Байткод инструкций: 17
        // Числовые константы: 12
        // Вызовы методов: com.sun.jna.Structure.read, com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION.getPointer, com.sun.jna.Pointer.getCharArray
        // Доступ к полям: com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION.FileName, com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION.FileNameLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION next() {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION.<init>, com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION.getPointer, com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION.useMemory, com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION.read
        // Доступ к полям: com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION.NextEntryOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
