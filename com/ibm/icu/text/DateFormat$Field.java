package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/DateFormat$Field.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DateFormat$Field extends java.text.Format$Field {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -3627456821000730829;
    private static final int CAL_FIELD_COUNT;
    private static final com.ibm.icu.text.DateFormat$Field[] CAL_FIELDS;
    private static final java.util.Map FIELD_NAME_MAP;
    public static final com.ibm.icu.text.DateFormat$Field AM_PM;
    public static final com.ibm.icu.text.DateFormat$Field DAY_OF_MONTH;
    public static final com.ibm.icu.text.DateFormat$Field DAY_OF_WEEK;
    public static final com.ibm.icu.text.DateFormat$Field DAY_OF_WEEK_IN_MONTH;
    public static final com.ibm.icu.text.DateFormat$Field DAY_OF_YEAR;
    public static final com.ibm.icu.text.DateFormat$Field ERA;
    public static final com.ibm.icu.text.DateFormat$Field HOUR_OF_DAY0;
    public static final com.ibm.icu.text.DateFormat$Field HOUR_OF_DAY1;
    public static final com.ibm.icu.text.DateFormat$Field HOUR0;
    public static final com.ibm.icu.text.DateFormat$Field HOUR1;
    public static final com.ibm.icu.text.DateFormat$Field MILLISECOND;
    public static final com.ibm.icu.text.DateFormat$Field MINUTE;
    public static final com.ibm.icu.text.DateFormat$Field MONTH;
    public static final com.ibm.icu.text.DateFormat$Field SECOND;
    public static final com.ibm.icu.text.DateFormat$Field TIME_ZONE;
    public static final com.ibm.icu.text.DateFormat$Field WEEK_OF_MONTH;
    public static final com.ibm.icu.text.DateFormat$Field WEEK_OF_YEAR;
    public static final com.ibm.icu.text.DateFormat$Field YEAR;
    public static final com.ibm.icu.text.DateFormat$Field DOW_LOCAL;
    public static final com.ibm.icu.text.DateFormat$Field EXTENDED_YEAR;
    public static final com.ibm.icu.text.DateFormat$Field JULIAN_DAY;
    public static final com.ibm.icu.text.DateFormat$Field MILLISECONDS_IN_DAY;
    public static final com.ibm.icu.text.DateFormat$Field YEAR_WOY;
    public static final com.ibm.icu.text.DateFormat$Field QUARTER;
    public static final com.ibm.icu.text.DateFormat$Field RELATED_YEAR;
    public static final com.ibm.icu.text.DateFormat$Field AM_PM_MIDNIGHT_NOON;
    public static final com.ibm.icu.text.DateFormat$Field FLEXIBLE_DAY_PERIOD;
    public static final com.ibm.icu.text.DateFormat$Field TIME_SEPARATOR;
    private final int calendarField;

    // ========== МЕТОДЫ ==========

    protected DateFormat$Field(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.text.Format$Field.<init>, java.lang.Object.getClass, java.util.Map.put
        // Доступ к полям: com.ibm.icu.text.DateFormat$Field.calendarField, com.ibm.icu.text.DateFormat$Field.FIELD_NAME_MAP, com.ibm.icu.text.DateFormat$Field.CAL_FIELD_COUNT, com.ibm.icu.text.DateFormat$Field.CAL_FIELDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.text.DateFormat$Field ofCalendarField(int arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Calendar field number is out o..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.DateFormat$Field.CAL_FIELD_COUNT, com.ibm.icu.text.DateFormat$Field.CAL_FIELDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getCalendarField() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DateFormat$Field.calendarField
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.Object readResolve() throws java.io.InvalidObjectException {
        // Байткод инструкций: 25
        // Строковые константы: "A subclass of DateFormat.Field...", "Unknown attribute name."
        // Вызовы методов: java.lang.Object.getClass, java.io.InvalidObjectException.<init>, com.ibm.icu.text.DateFormat$Field.getName, java.util.Map.get
        // Доступ к полям: com.ibm.icu.text.DateFormat$Field.FIELD_NAME_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
