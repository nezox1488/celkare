package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/EthiopicCalendar.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class EthiopicCalendar extends com.ibm.icu.util.CECalendar {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -2438495771339315608;
    public static final int MESKEREM = 0;
    public static final int TEKEMT = 1;
    public static final int HEDAR = 2;
    public static final int TAHSAS = 3;
    public static final int TER = 4;
    public static final int YEKATIT = 5;
    public static final int MEGABIT = 6;
    public static final int MIAZIA = 7;
    public static final int GENBOT = 8;
    public static final int SENE = 9;
    public static final int HAMLE = 10;
    public static final int NEHASSE = 11;
    public static final int PAGUMEN = 12;
    private static final int JD_EPOCH_OFFSET_AMETE_MIHRET = 1723856;
    private static final int AMETE_MIHRET_DELTA = 5500;
    private static final int AMETE_ALEM = 0;
    private static final int AMETE_MIHRET = 1;
    private static final int AMETE_MIHRET_ERA = 0;
    private static final int AMETE_ALEM_ERA = 1;
    private int eraType;

    // ========== МЕТОДЫ ==========

    public EthiopicCalendar() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.EthiopicCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EthiopicCalendar(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.EthiopicCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EthiopicCalendar(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.EthiopicCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EthiopicCalendar(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.EthiopicCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EthiopicCalendar(com.ibm.icu.util.TimeZone arg0, java.util.Locale arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.EthiopicCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EthiopicCalendar(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.CECalendar.<init>, com.ibm.icu.util.EthiopicCalendar.setCalcTypeForLocale
        // Доступ к полям: com.ibm.icu.util.EthiopicCalendar.eraType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EthiopicCalendar(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.CECalendar.<init>
        // Доступ к полям: com.ibm.icu.util.EthiopicCalendar.eraType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EthiopicCalendar(java.util.Date arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.CECalendar.<init>
        // Доступ к полям: com.ibm.icu.util.EthiopicCalendar.eraType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EthiopicCalendar(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.util.CECalendar.<init>
        // Доступ к полям: com.ibm.icu.util.EthiopicCalendar.eraType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getType() {
        // Байткод инструкций: 8
        // Строковые константы: "ethiopic-amete-alem", "ethiopic"
        // Вызовы методов: com.ibm.icu.util.EthiopicCalendar.isAmeteAlemEra
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAmeteAlemEra(boolean arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.util.EthiopicCalendar.eraType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAmeteAlemEra() {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.util.EthiopicCalendar.eraType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int handleGetExtendedYear() {
        // Байткод инструкций: 50
        // Вызовы методов: com.ibm.icu.util.EthiopicCalendar.newerField, com.ibm.icu.util.EthiopicCalendar.internalGet, com.ibm.icu.util.EthiopicCalendar.isAmeteAlemEra
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void handleComputeFields(int arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: com.ibm.icu.util.EthiopicCalendar.getJDEpochOffset, com.ibm.icu.util.EthiopicCalendar.jdToCE, com.ibm.icu.util.EthiopicCalendar.isAmeteAlemEra, com.ibm.icu.util.EthiopicCalendar.internalSet и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int handleGetLimit(int arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.util.EthiopicCalendar.isAmeteAlemEra, com.ibm.icu.util.CECalendar.handleGetLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getJDEpochOffset() {
        // Байткод инструкций: 2
        // Числовые константы: 1723856
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int EthiopicToJD(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Числовые константы: 1723856
        // Вызовы методов: com.ibm.icu.util.EthiopicCalendar.ceToJD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void setCalcTypeForLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "ethiopic-amete-alem"
        // Вызовы методов: com.ibm.icu.impl.CalendarUtil.getCalendarType, java.lang.String.equals, com.ibm.icu.util.EthiopicCalendar.setAmeteAlemEra
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
