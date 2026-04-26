package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/UniversalTimeScale.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UniversalTimeScale {

    // ========== ПОЛЯ ==========
    public static final int JAVA_TIME = 0;
    public static final int UNIX_TIME = 1;
    public static final int ICU4C_TIME = 2;
    public static final int WINDOWS_FILE_TIME = 3;
    public static final int DOTNET_DATE_TIME = 4;
    public static final int MAC_OLD_TIME = 5;
    public static final int MAC_TIME = 6;
    public static final int EXCEL_TIME = 7;
    public static final int DB2_TIME = 8;
    public static final int UNIX_MICROSECONDS_TIME = 9;
    public static final int MAX_SCALE = 10;
    public static final int UNITS_VALUE = 0;
    public static final int EPOCH_OFFSET_VALUE = 1;
    public static final int FROM_MIN_VALUE = 2;
    public static final int FROM_MAX_VALUE = 3;
    public static final int TO_MIN_VALUE = 4;
    public static final int TO_MAX_VALUE = 5;
    public static final int EPOCH_OFFSET_PLUS_1_VALUE = 6;
    public static final int EPOCH_OFFSET_MINUS_1_VALUE = 7;
    public static final int UNITS_ROUND_VALUE = 8;
    public static final int MIN_ROUND_VALUE = 9;
    public static final int MAX_ROUND_VALUE = 10;
    public static final int MAX_SCALE_VALUE = 11;
    private static final long ticks = 1;
    private static final long microseconds = 10;
    private static final long milliseconds = 10000;
    private static final long seconds = 10000000;
    private static final long minutes = 600000000;
    private static final long hours = 36000000000;
    private static final long days = 864000000000;
    private static final com.ibm.icu.util.UniversalTimeScale$TimeScaleData[] timeScaleTable;

    // ========== МЕТОДЫ ==========

    private UniversalTimeScale() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long from(long arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.util.UniversalTimeScale.fromRangeCheck
        // Доступ к полям: com.ibm.icu.util.UniversalTimeScale$TimeScaleData.epochOffset, com.ibm.icu.util.UniversalTimeScale$TimeScaleData.units
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static com.ibm.icu.math.BigDecimal bigDecimalFrom(double arg0, int arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.util.UniversalTimeScale.getTimeScaleData, java.lang.String.valueOf, com.ibm.icu.math.BigDecimal.<init>, com.ibm.icu.math.BigDecimal.add, com.ibm.icu.math.BigDecimal.multiply
        // Доступ к полям: com.ibm.icu.util.UniversalTimeScale$TimeScaleData.units, com.ibm.icu.util.UniversalTimeScale$TimeScaleData.epochOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.math.BigDecimal bigDecimalFrom(long arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.util.UniversalTimeScale.getTimeScaleData, com.ibm.icu.math.BigDecimal.<init>, com.ibm.icu.math.BigDecimal.add, com.ibm.icu.math.BigDecimal.multiply
        // Доступ к полям: com.ibm.icu.util.UniversalTimeScale$TimeScaleData.units, com.ibm.icu.util.UniversalTimeScale$TimeScaleData.epochOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.math.BigDecimal bigDecimalFrom(com.ibm.icu.math.BigDecimal arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.util.UniversalTimeScale.getTimeScaleData, com.ibm.icu.math.BigDecimal.<init>, com.ibm.icu.math.BigDecimal.add, com.ibm.icu.math.BigDecimal.multiply
        // Доступ к полям: com.ibm.icu.util.UniversalTimeScale$TimeScaleData.units, com.ibm.icu.util.UniversalTimeScale$TimeScaleData.epochOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long toLong(long arg0, int arg1) {
        // Байткод инструкций: 65
        // Вызовы методов: com.ibm.icu.util.UniversalTimeScale.toRangeCheck и другие...
        // Доступ к полям: com.ibm.icu.util.UniversalTimeScale$TimeScaleData.minRound, com.ibm.icu.util.UniversalTimeScale$TimeScaleData.unitsRound, com.ibm.icu.util.UniversalTimeScale$TimeScaleData.units, com.ibm.icu.util.UniversalTimeScale$TimeScaleData.epochOffsetP1, com.ibm.icu.util.UniversalTimeScale$TimeScaleData.epochOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static com.ibm.icu.math.BigDecimal toBigDecimal(long arg0, int arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.util.UniversalTimeScale.getTimeScaleData, com.ibm.icu.math.BigDecimal.<init>, com.ibm.icu.math.BigDecimal.divide, com.ibm.icu.math.BigDecimal.subtract
        // Доступ к полям: com.ibm.icu.util.UniversalTimeScale$TimeScaleData.units, com.ibm.icu.util.UniversalTimeScale$TimeScaleData.epochOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.math.BigDecimal toBigDecimal(com.ibm.icu.math.BigDecimal arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.util.UniversalTimeScale.getTimeScaleData, com.ibm.icu.math.BigDecimal.<init>, com.ibm.icu.math.BigDecimal.divide, com.ibm.icu.math.BigDecimal.subtract
        // Доступ к полям: com.ibm.icu.util.UniversalTimeScale$TimeScaleData.units, com.ibm.icu.util.UniversalTimeScale$TimeScaleData.epochOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.util.UniversalTimeScale$TimeScaleData getTimeScaleData(int arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "scale out of range: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.util.UniversalTimeScale.timeScaleTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long getTimeScaleValue(int arg0, int arg1) {
        // Байткод инструкций: 62
        // Строковые константы: "value out of range: "
        // Вызовы методов: com.ibm.icu.util.UniversalTimeScale.getTimeScaleData, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.UniversalTimeScale$TimeScaleData.units, com.ibm.icu.util.UniversalTimeScale$TimeScaleData.epochOffset, com.ibm.icu.util.UniversalTimeScale$TimeScaleData.fromMin, com.ibm.icu.util.UniversalTimeScale$TimeScaleData.fromMax, com.ibm.icu.util.UniversalTimeScale$TimeScaleData.toMin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static com.ibm.icu.util.UniversalTimeScale$TimeScaleData toRangeCheck(long arg0, int arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "universalTime out of range:"
        // Вызовы методов: com.ibm.icu.util.UniversalTimeScale.getTimeScaleData, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.util.UniversalTimeScale$TimeScaleData.toMin, com.ibm.icu.util.UniversalTimeScale$TimeScaleData.toMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.util.UniversalTimeScale$TimeScaleData fromRangeCheck(long arg0, int arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "otherTime out of range:"
        // Вызовы методов: com.ibm.icu.util.UniversalTimeScale.getTimeScaleData, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.util.UniversalTimeScale$TimeScaleData.fromMin, com.ibm.icu.util.UniversalTimeScale$TimeScaleData.fromMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.math.BigDecimal toBigDecimalTrunc(com.ibm.icu.math.BigDecimal arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.util.UniversalTimeScale.getTimeScaleData, com.ibm.icu.math.BigDecimal.<init>, com.ibm.icu.math.BigDecimal.divide, com.ibm.icu.math.BigDecimal.subtract
        // Доступ к полям: com.ibm.icu.util.UniversalTimeScale$TimeScaleData.units, com.ibm.icu.util.UniversalTimeScale$TimeScaleData.epochOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
