package org.apache.logging.log4j.core.lookup;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/lookup/DateLookup.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DateLookup implements org.apache.logging.log4j.core.lookup.StrLookup {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final org.apache.logging.log4j.Marker LOOKUP;

    // ========== МЕТОДЫ ==========

    public DateLookup() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String lookup(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.System.currentTimeMillis, org.apache.logging.log4j.core.lookup.DateLookup.formatDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String lookup(org.apache.logging.log4j.core.LogEvent arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getTimeMillis, org.apache.logging.log4j.core.lookup.DateLookup.formatDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String formatDate(long arg0, java.lang.String arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "Invalid date format: [{}], usi..."
        // Вызовы методов: java.text.SimpleDateFormat.<init>, org.apache.logging.log4j.Logger.error, java.text.DateFormat.getInstance, java.util.Date.<init>, java.text.DateFormat.format
        // Доступ к полям: org.apache.logging.log4j.core.lookup.DateLookup.LOGGER, org.apache.logging.log4j.core.lookup.DateLookup.LOOKUP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
