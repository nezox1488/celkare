package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/WinBase$FILETIME.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WinBase$FILETIME extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public int dwLowDateTime;
    public int dwHighDateTime;
    private static final long EPOCH_DIFF = 11644473600000;

    // ========== МЕТОДЫ ==========

    public WinBase$FILETIME(java.util.Date arg0) {
        // Байткод инструкций: 20
        // Числовые константы: 4294967295, 4294967295
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinBase$FILETIME.dateToFileTime
        // Доступ к полям: com.sun.jna.platform.win32.WinBase$FILETIME.dwHighDateTime, com.sun.jna.platform.win32.WinBase$FILETIME.dwLowDateTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinBase$FILETIME() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WinBase$FILETIME(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.WinBase$FILETIME.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Date filetimeToDate(int arg0, int arg1) {
        // Байткод инструкций: 23
        // Числовые константы: 4294967295, 10000, 11644473600000
        // Вызовы методов: java.util.Date.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long dateToFileTime(java.util.Date arg0) {
        // Байткод инструкций: 13
        // Числовые константы: 11644473600000, 1000, 10
        // Вызовы методов: java.util.Date.getTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Date toDate() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.platform.win32.WinBase$FILETIME.filetimeToDate
        // Доступ к полям: com.sun.jna.platform.win32.WinBase$FILETIME.dwHighDateTime, com.sun.jna.platform.win32.WinBase$FILETIME.dwLowDateTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long toLong() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.platform.win32.WinBase$FILETIME.toDate, java.util.Date.getTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 14
        // Строковые константы: ": "
        // Вызовы методов: java.lang.StringBuilder.<init>, com.sun.jna.Structure.toString, java.lang.StringBuilder.append, com.sun.jna.platform.win32.WinBase$FILETIME.toDate, java.util.Date.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
