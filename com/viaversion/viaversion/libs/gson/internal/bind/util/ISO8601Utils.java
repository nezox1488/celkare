package com.viaversion.viaversion.libs.gson.internal.bind.util;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/bind/util/ISO8601Utils.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ISO8601Utils {

    // ========== ПОЛЯ ==========
    private static final java.lang.String UTC_ID = "UTC";
    private static final java.util.TimeZone TIMEZONE_UTC;

    // ========== МЕТОДЫ ==========

    public ISO8601Utils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String format(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.util.ISO8601Utils.format
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.util.ISO8601Utils.TIMEZONE_UTC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String format(java.util.Date arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.util.ISO8601Utils.format
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.util.ISO8601Utils.TIMEZONE_UTC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String format(java.util.Date arg0, boolean arg1, java.util.TimeZone arg2) {
        // Байткод инструкций: 174
        // Строковые константы: "yyyy-MM-ddThh:mm:ss", ".sss", "Z" и еще 10
        // Числовые константы: 60000, 60000
        // Вызовы методов: java.util.GregorianCalendar.<init>, java.util.Calendar.setTime, java.lang.String.length, java.util.TimeZone.getRawOffset, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date parse(java.lang.String arg0, java.text.ParsePosition arg1) throws java.text.ParseException {
        // Байткод инструкций: 441
        // Строковые константы: "No time zone indicator", "00", "+0000" и еще 12
        // Вызовы методов: java.text.ParsePosition.getIndex, com.viaversion.viaversion.libs.gson.internal.bind.util.ISO8601Utils.parseInt, com.viaversion.viaversion.libs.gson.internal.bind.util.ISO8601Utils.checkOffset, java.lang.String.length, java.util.GregorianCalendar.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.util.ISO8601Utils.TIMEZONE_UTC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean checkOffset(java.lang.String arg0, int arg1, char arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int parseInt(java.lang.String arg0, int arg1, int arg2) throws java.lang.NumberFormatException {
        // Байткод инструкций: 93
        // Строковые константы: "Invalid number: ", "Invalid number: "
        // Вызовы методов: java.lang.String.length, java.lang.NumberFormatException.<init>, java.lang.String.charAt, java.lang.Character.digit, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void padInt(java.lang.StringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Integer.toString, java.lang.String.length, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int indexOfNonDigit(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
