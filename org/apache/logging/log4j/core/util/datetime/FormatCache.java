package org.apache.logging.log4j.core.util.datetime;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/datetime/FormatCache.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class FormatCache {

    // ========== ПОЛЯ ==========
    static final int NONE = -1;
    private final java.util.concurrent.ConcurrentMap cInstanceCache;
    private static final java.util.concurrent.ConcurrentMap cDateTimeInstanceCache;

    // ========== МЕТОДЫ ==========

    FormatCache() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FormatCache.cInstanceCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.util.datetime.Format getInstance() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.TimeZone.getDefault, java.util.Locale.getDefault, org.apache.logging.log4j.core.util.datetime.FormatCache.getDateTimeInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.util.datetime.Format getInstance(java.lang.String arg0, java.util.TimeZone arg1, java.util.Locale arg2) {
        // Байткод инструкций: 64
        // Строковые константы: "pattern must not be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.TimeZone.getDefault, java.util.Locale.getDefault, org.apache.logging.log4j.core.util.datetime.FormatCache$MultipartKey.<init>, java.util.concurrent.ConcurrentMap.get и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FormatCache.cInstanceCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract org.apache.logging.log4j.core.util.datetime.Format createInstance(java.lang.String arg0, java.util.TimeZone arg1, java.util.Locale arg2);

    private org.apache.logging.log4j.core.util.datetime.Format getDateTimeInstance(java.lang.Integer arg0, java.lang.Integer arg1, java.util.TimeZone arg2, java.util.Locale arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Locale.getDefault, org.apache.logging.log4j.core.util.datetime.FormatCache.getPatternForStyle, org.apache.logging.log4j.core.util.datetime.FormatCache.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.logging.log4j.core.util.datetime.Format getDateTimeInstance(int arg0, int arg1, java.util.TimeZone arg2, java.util.Locale arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Integer.valueOf, org.apache.logging.log4j.core.util.datetime.FormatCache.getDateTimeInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.logging.log4j.core.util.datetime.Format getDateInstance(int arg0, java.util.TimeZone arg1, java.util.Locale arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Integer.valueOf, org.apache.logging.log4j.core.util.datetime.FormatCache.getDateTimeInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.logging.log4j.core.util.datetime.Format getTimeInstance(int arg0, java.util.TimeZone arg1, java.util.Locale arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Integer.valueOf, org.apache.logging.log4j.core.util.datetime.FormatCache.getDateTimeInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String getPatternForStyle(java.lang.Integer arg0, java.lang.Integer arg1, java.util.Locale arg2) {
        // Байткод инструкций: 85
        // Строковые константы: "No date time pattern for local..."
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FormatCache$MultipartKey.<init>, java.util.concurrent.ConcurrentMap.get, java.lang.Integer.intValue, java.text.DateFormat.getTimeInstance, java.text.DateFormat.getDateInstance и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FormatCache.cDateTimeInstanceCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
