package org.apache.http.client.utils;

// Декомпилировано с демаппингом из: org/apache/http/client/utils/DateUtils$DateFormatHolder.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

final class DateUtils$DateFormatHolder {

    // ========== ПОЛЯ ==========
    private static final java.lang.ThreadLocal THREADLOCAL_FORMATS;

    // ========== МЕТОДЫ ==========

    DateUtils$DateFormatHolder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.text.SimpleDateFormat formatFor(java.lang.String arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "GMT"
        // Вызовы методов: java.lang.ThreadLocal.get, java.lang.ref.SoftReference.get, java.util.HashMap.<init>, java.lang.ref.SoftReference.<init>, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.http.client.utils.DateUtils$DateFormatHolder.THREADLOCAL_FORMATS, java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void clearThreadLocal() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.ThreadLocal.remove
        // Доступ к полям: org.apache.http.client.utils.DateUtils$DateFormatHolder.THREADLOCAL_FORMATS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
