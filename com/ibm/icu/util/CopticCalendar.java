package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/CopticCalendar.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CopticCalendar extends com.ibm.icu.util.CECalendar {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 5903818751846742911;
    public static final int TOUT = 0;
    public static final int BABA = 1;
    public static final int HATOR = 2;
    public static final int KIAHK = 3;
    public static final int TOBA = 4;
    public static final int AMSHIR = 5;
    public static final int BARAMHAT = 6;
    public static final int BARAMOUDA = 7;
    public static final int BASHANS = 8;
    public static final int PAONA = 9;
    public static final int EPEP = 10;
    public static final int MESRA = 11;
    public static final int NASIE = 12;
    private static final int JD_EPOCH_OFFSET = 1824665;
    private static final int BCE = 0;
    private static final int CE = 1;

    // ========== МЕТОДЫ ==========

    public CopticCalendar() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.CECalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CopticCalendar(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.CECalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CopticCalendar(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.CECalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CopticCalendar(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.CECalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CopticCalendar(com.ibm.icu.util.TimeZone arg0, java.util.Locale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.CECalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CopticCalendar(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.CECalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CopticCalendar(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.CECalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CopticCalendar(java.util.Date arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.CECalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CopticCalendar(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.CECalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getType() {
        // Байткод инструкций: 2
        // Строковые константы: "coptic"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int handleGetExtendedYear() {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.util.CopticCalendar.newerField, com.ibm.icu.util.CopticCalendar.internalGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void handleComputeFields(int arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: com.ibm.icu.util.CopticCalendar.getJDEpochOffset, com.ibm.icu.util.CopticCalendar.jdToCE, com.ibm.icu.util.CopticCalendar.internalSet и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int getJDEpochOffset() {
        // Байткод инструкций: 2
        // Числовые константы: 1824665
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int copticToJD(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Числовые константы: 1824665
        // Вызовы методов: com.ibm.icu.util.CopticCalendar.ceToJD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
