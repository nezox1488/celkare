package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/IslamicCalendar.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class IslamicCalendar extends com.ibm.icu.util.Calendar {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -6253365474073869325;
    public static final int MUHARRAM = 0;
    public static final int SAFAR = 1;
    public static final int RABI_1 = 2;
    public static final int RABI_2 = 3;
    public static final int JUMADA_1 = 4;
    public static final int JUMADA_2 = 5;
    public static final int RAJAB = 6;
    public static final int SHABAN = 7;
    public static final int RAMADAN = 8;
    public static final int SHAWWAL = 9;
    public static final int DHU_AL_QIDAH = 10;
    public static final int DHU_AL_HIJJAH = 11;
    private static final long HIJRA_MILLIS = -42521587200000;
    private static final long CIVIL_EPOC = 1948440;
    private static final long ASTRONOMICAL_EPOC = 1948439;
    private static final int[][] LIMITS;
    private static final int[] UMALQURA_MONTHLENGTH;
    private static final int UMALQURA_YEAR_START = 1300;
    private static final int UMALQURA_YEAR_END = 1600;
    private static final byte[] UMALQURA_YEAR_START_ESTIMATE_FIX;
    private static com.ibm.icu.impl.CalendarAstronomer astro;
    private static com.ibm.icu.impl.CalendarCache cache;
    private boolean civil;
    private com.ibm.icu.util.IslamicCalendar$CalculationType cType;

    // ========== МЕТОДЫ ==========

    public IslamicCalendar() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.IslamicCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IslamicCalendar(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.IslamicCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IslamicCalendar(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.IslamicCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IslamicCalendar(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.IslamicCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IslamicCalendar(com.ibm.icu.util.TimeZone arg0, java.util.Locale arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.IslamicCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IslamicCalendar(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.util.Calendar.<init>, com.ibm.icu.util.IslamicCalendar.setCalcTypeForLocale, java.lang.System.currentTimeMillis, com.ibm.icu.util.IslamicCalendar.setTimeInMillis
        // Доступ к полям: com.ibm.icu.util.IslamicCalendar.civil, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_CIVIL, com.ibm.icu.util.IslamicCalendar.cType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IslamicCalendar(java.util.Date arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Calendar.<init>, com.ibm.icu.util.IslamicCalendar.setTime
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.util.IslamicCalendar.civil, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_CIVIL, com.ibm.icu.util.IslamicCalendar.cType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IslamicCalendar(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Calendar.<init>, com.ibm.icu.util.IslamicCalendar.set
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.util.IslamicCalendar.civil, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_CIVIL, com.ibm.icu.util.IslamicCalendar.cType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IslamicCalendar(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 36
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Calendar.<init>, com.ibm.icu.util.IslamicCalendar.set
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.util.IslamicCalendar.civil, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_CIVIL, com.ibm.icu.util.IslamicCalendar.cType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCivil(boolean arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: com.ibm.icu.util.IslamicCalendar.getTimeInMillis, com.ibm.icu.util.IslamicCalendar.clear, com.ibm.icu.util.IslamicCalendar.setTimeInMillis
        // Доступ к полям: com.ibm.icu.util.IslamicCalendar.civil, com.ibm.icu.util.IslamicCalendar.cType, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_CIVIL, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isCivil() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.util.IslamicCalendar.cType, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_CIVIL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int handleGetLimit(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.util.IslamicCalendar.LIMITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final boolean civilLeapYear(int arg0) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private long yearStart(int arg0) {
        // Байткод инструкций: 80
        // Числовые константы: 30.0, 354.3672, 460322.05, 0.5
        // Вызовы методов: java.lang.Math.floor, com.ibm.icu.util.IslamicCalendar.trueMonthStart и другие...
        // Доступ к полям: com.ibm.icu.util.IslamicCalendar.cType, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_CIVIL, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_TBLA, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_UMALQURA, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long monthStart(int arg0, int arg1) {
        // Байткод инструкций: 98
        // Числовые константы: 29.5, 30.0
        // Вызовы методов: java.lang.Math.ceil, java.lang.Math.floor, com.ibm.icu.util.IslamicCalendar.trueMonthStart, com.ibm.icu.util.IslamicCalendar.yearStart, com.ibm.icu.util.IslamicCalendar.handleGetMonthLength и другие...
        // Доступ к полям: com.ibm.icu.util.IslamicCalendar.cType, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_CIVIL, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_TBLA, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_UMALQURA, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static final long trueMonthStart(long arg0) {
        // Байткод инструкций: 68
        // Числовые константы: -42521587200000, 29.530588853, 86400000, 86400000, 86400000 и еще 2
        // Вызовы методов: com.ibm.icu.impl.CalendarCache.get, java.lang.Math.floor, com.ibm.icu.util.IslamicCalendar.moonAge, com.ibm.icu.impl.CalendarCache.put и другие...
        // Доступ к полям: com.ibm.icu.util.IslamicCalendar.cache, com.ibm.icu.impl.CalendarCache.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static final double moonAge(long arg0) {
        // Байткод инструкций: 42
        // Числовые константы: 180.0, 3.141592653589793, 180.0, 360.0
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.setTime, com.ibm.icu.impl.CalendarAstronomer.getMoonAge
        // Доступ к полям: com.ibm.icu.util.IslamicCalendar.astro
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected int handleGetMonthLength(int arg0, int arg1) {
        // Байткод инструкций: 86
        // Вызовы методов: com.ibm.icu.util.IslamicCalendar.civilLeapYear, com.ibm.icu.util.IslamicCalendar.trueMonthStart и другие...
        // Доступ к полям: com.ibm.icu.util.IslamicCalendar.cType, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_CIVIL, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_TBLA, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_UMALQURA, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleGetYearLength(int arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: com.ibm.icu.util.IslamicCalendar.civilLeapYear, com.ibm.icu.util.IslamicCalendar.trueMonthStart, com.ibm.icu.util.IslamicCalendar.handleGetMonthLength и другие...
        // Доступ к полям: com.ibm.icu.util.IslamicCalendar.cType, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_CIVIL, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_TBLA, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_UMALQURA, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleComputeMonthStart(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 18
        // Числовые константы: 1948439, 1948440
        // Вызовы методов: com.ibm.icu.util.IslamicCalendar.monthStart
        // Доступ к полям: com.ibm.icu.util.IslamicCalendar.cType, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_TBLA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleGetExtendedYear() {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.util.IslamicCalendar.newerField, com.ibm.icu.util.IslamicCalendar.internalGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void handleComputeFields(int arg0) {
        // Байткод инструкций: 275
        // Числовые константы: 1948440, 1948439, 30, 10646, 10631.0 и еще 10
        // Вызовы методов: java.lang.Math.floor, com.ibm.icu.util.IslamicCalendar.yearStart, java.lang.Math.ceil, java.lang.Math.min, com.ibm.icu.util.IslamicCalendar.internalGetTimeInMillis и другие...
        // Доступ к полям: com.ibm.icu.util.IslamicCalendar.cType, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_CIVIL, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_TBLA, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_UMALQURA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCalculationType(com.ibm.icu.util.IslamicCalendar$CalculationType arg0) {
        // Байткод инструкций: 17
        // Доступ к полям: com.ibm.icu.util.IslamicCalendar.cType, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_CIVIL, com.ibm.icu.util.IslamicCalendar.civil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.IslamicCalendar$CalculationType getCalculationType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.IslamicCalendar.cType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setCalcTypeForLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "islamic-civil", "islamic-umalqura", "islamic-tbla" и еще 1
        // Вызовы методов: com.ibm.icu.impl.CalendarUtil.getCalendarType, java.lang.String.equals, com.ibm.icu.util.IslamicCalendar.setCalculationType, java.lang.String.startsWith
        // Доступ к полям: com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_CIVIL, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_UMALQURA, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_TBLA, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getType() {
        // Байткод инструкций: 10
        // Строковые константы: "islamic"
        // Вызовы методов: com.ibm.icu.util.IslamicCalendar$CalculationType.bcpType
        // Доступ к полям: com.ibm.icu.util.IslamicCalendar.cType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 30
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject
        // Доступ к полям: com.ibm.icu.util.IslamicCalendar.cType, com.ibm.icu.util.IslamicCalendar.civil, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC_CIVIL, com.ibm.icu.util.IslamicCalendar$CalculationType.ISLAMIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
