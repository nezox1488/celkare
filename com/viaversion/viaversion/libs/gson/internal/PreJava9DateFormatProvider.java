package com.viaversion.viaversion.libs.gson.internal;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/PreJava9DateFormatProvider.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PreJava9DateFormatProvider {

    // ========== МЕТОДЫ ==========

    public PreJava9DateFormatProvider() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.text.DateFormat getUSDateFormat(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.PreJava9DateFormatProvider.getDateFormatPattern, java.text.SimpleDateFormat.<init>
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.text.DateFormat getUSDateTimeFormat(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Строковые константы: " "
        // Вызовы методов: java.lang.StringBuilder.<init>, com.viaversion.viaversion.libs.gson.internal.PreJava9DateFormatProvider.getDatePartOfDateTimePattern, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.gson.internal.PreJava9DateFormatProvider.getTimePartOfDateTimePattern, java.lang.StringBuilder.toString
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getDateFormatPattern(int arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "M/d/yy", "MMM d, y", "MMMM d, y" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getDatePartOfDateTimePattern(int arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "M/d/yy", "MMM d, yyyy", "MMMM d, yyyy" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getTimePartOfDateTimePattern(int arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "h:mm a", "h:mm:ss a", "h:mm:ss a z" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
