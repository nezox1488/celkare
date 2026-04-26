package org.apache.commons.lang3.time;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/time/CalendarReflection.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class CalendarReflection {

    // ========== ПОЛЯ ==========
    private static final java.lang.reflect.Method IS_WEEK_DATE_SUPPORTED;
    private static final java.lang.reflect.Method GET_WEEK_YEAR;

    // ========== МЕТОДЫ ==========

    CalendarReflection() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.reflect.Method getCalendarMethod(java.lang.String arg0, java.lang.Class[] arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.getMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean isWeekDateSupported(java.util.Calendar arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.reflect.Method.invoke, java.lang.Boolean.booleanValue, org.apache.commons.lang3.exception.ExceptionUtils.rethrow
        // Доступ к полям: org.apache.commons.lang3.time.CalendarReflection.IS_WEEK_DATE_SUPPORTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int getWeekYear(java.util.Calendar arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: org.apache.commons.lang3.time.CalendarReflection.isWeekDateSupported, java.lang.reflect.Method.invoke, java.lang.Integer.intValue, org.apache.commons.lang3.exception.ExceptionUtils.rethrow, java.util.Calendar.get и другие...
        // Доступ к полям: org.apache.commons.lang3.time.CalendarReflection.GET_WEEK_YEAR, org.apache.commons.lang3.time.CalendarReflection.IS_WEEK_DATE_SUPPORTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
