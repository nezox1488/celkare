package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/EraRules.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class EraRules {

    // ========== ПОЛЯ ==========
    private static final int MAX_ENCODED_START_YEAR = 32767;
    private static final int MIN_ENCODED_START_YEAR = -32768;
    public static final int MIN_ENCODED_START;
    private static final int YEAR_MASK = -65536;
    private static final int MONTH_MASK = 65280;
    private static final int DAY_MASK = 255;
    private int[] startDates;
    private int numEras;
    private int currentEra;

    // ========== МЕТОДЫ ==========

    private EraRules(int[] arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.EraRules.initCurrentEra
        // Доступ к полям: com.ibm.icu.impl.EraRules.startDates, com.ibm.icu.impl.EraRules.numEras
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.impl.EraRules getInstance(com.ibm.icu.impl.CalType arg0, boolean arg1) {
        // Байткод инструкций: 324
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "supplementalData", "calendarData" и еще 22
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get, com.ibm.icu.impl.CalType.getId, com.ibm.icu.util.UResourceBundle.getSize, com.ibm.icu.util.UResourceBundle.getIterator и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER, com.ibm.icu.impl.EraRules.MIN_ENCODED_START
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getNumberOfEras() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.EraRules.numEras
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int[] getStartDate(int arg0, int[] arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "eraIdx is out of range"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.EraRules.decodeDate
        // Доступ к полям: com.ibm.icu.impl.EraRules.numEras, com.ibm.icu.impl.EraRules.startDates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getStartYear(int arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "eraIdx is out of range"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.EraRules.decodeDate
        // Доступ к полям: com.ibm.icu.impl.EraRules.numEras, com.ibm.icu.impl.EraRules.startDates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getEraIndex(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 86
        // Строковые константы: "Illegal date - year:", "month:", "day:"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.EraRules.getCurrentEraIndex и другие...
        // Доступ к полям: com.ibm.icu.impl.EraRules.numEras, com.ibm.icu.impl.EraRules.startDates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getCurrentEraIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.EraRules.currentEra
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void initCurrentEra() {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.System.currentTimeMillis, com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.TimeZone.getOffset, com.ibm.icu.impl.Grego.timeToFields, com.ibm.icu.impl.EraRules.encodeDate и другие...
        // Доступ к полям: com.ibm.icu.impl.EraRules.numEras, com.ibm.icu.impl.EraRules.startDates, com.ibm.icu.impl.EraRules.currentEra
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isSet(int arg0) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isValidRuleStartDate(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 24
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int encodeDate(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int[] decodeDate(int arg0, int[] arg1) {
        // Байткод инструкций: 66
        // Числовые константы: -2147483648, -65536, 65280
        // Доступ к полям: com.ibm.icu.impl.EraRules.MIN_ENCODED_START
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int compareEncodedDateWithYMD(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 50
        // Числовые константы: -2147483648
        // Вызовы методов: com.ibm.icu.impl.EraRules.encodeDate
        // Доступ к полям: com.ibm.icu.impl.EraRules.MIN_ENCODED_START
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
