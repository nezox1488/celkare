package org.apache.http.client.utils;

// Декомпилировано с демаппингом из: org/apache/http/client/utils/DateUtils.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class DateUtils {

    // ========== ПОЛЯ ==========
    public static final java.lang.String PATTERN_RFC1123 = "EEE, dd MMM yyyy HH:mm:ss zzz";
    public static final java.lang.String PATTERN_RFC1036 = "EEE, dd-MMM-yy HH:mm:ss zzz";
    public static final java.lang.String PATTERN_ASCTIME = "EEE MMM d HH:mm:ss yyyy";
    private static final java.lang.String[] DEFAULT_PATTERNS;
    private static final java.util.Date DEFAULT_TWO_DIGIT_YEAR_START;
    public static final java.util.TimeZone GMT;

    // ========== МЕТОДЫ ==========

    public static java.util.Date parseDate(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.client.utils.DateUtils.parseDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date parseDate(java.lang.String arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.client.utils.DateUtils.parseDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date parseDate(java.lang.String arg0, java.lang.String[] arg1, java.util.Date arg2) {
        // Байткод инструкций: 85
        // Строковые константы: "Date value", "'", "'"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.String.length, java.lang.String.startsWith, java.lang.String.endsWith, java.lang.String.substring и другие...
        // Доступ к полям: org.apache.http.client.utils.DateUtils.DEFAULT_PATTERNS, org.apache.http.client.utils.DateUtils.DEFAULT_TWO_DIGIT_YEAR_START
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String formatDate(java.util.Date arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "EEE, dd MMM yyyy HH:mm:ss zzz"
        // Вызовы методов: org.apache.http.client.utils.DateUtils.formatDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String formatDate(java.util.Date arg0, java.lang.String arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "Date", "Pattern"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.client.utils.DateUtils$DateFormatHolder.formatFor, java.text.SimpleDateFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void clearThreadLocal() {
        // Байткод инструкций: 2
        // Вызовы методов: org.apache.http.client.utils.DateUtils$DateFormatHolder.clearThreadLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private DateUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
