package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/BidiTransform$ReorderingScheme.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract enum BidiTransform$ReorderingScheme extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final com.ibm.icu.text.BidiTransform$ReorderingScheme LOG_LTR_TO_VIS_LTR;
    public static final com.ibm.icu.text.BidiTransform$ReorderingScheme LOG_RTL_TO_VIS_LTR;
    public static final com.ibm.icu.text.BidiTransform$ReorderingScheme LOG_LTR_TO_VIS_RTL;
    public static final com.ibm.icu.text.BidiTransform$ReorderingScheme LOG_RTL_TO_VIS_RTL;
    public static final com.ibm.icu.text.BidiTransform$ReorderingScheme VIS_LTR_TO_LOG_RTL;
    public static final com.ibm.icu.text.BidiTransform$ReorderingScheme VIS_RTL_TO_LOG_RTL;
    public static final com.ibm.icu.text.BidiTransform$ReorderingScheme VIS_LTR_TO_LOG_LTR;
    public static final com.ibm.icu.text.BidiTransform$ReorderingScheme VIS_RTL_TO_LOG_LTR;
    public static final com.ibm.icu.text.BidiTransform$ReorderingScheme LOG_LTR_TO_LOG_RTL;
    public static final com.ibm.icu.text.BidiTransform$ReorderingScheme LOG_RTL_TO_LOG_LTR;
    public static final com.ibm.icu.text.BidiTransform$ReorderingScheme VIS_LTR_TO_VIS_RTL;
    public static final com.ibm.icu.text.BidiTransform$ReorderingScheme VIS_RTL_TO_VIS_LTR;
    public static final com.ibm.icu.text.BidiTransform$ReorderingScheme LOG_LTR_TO_LOG_LTR;
    public static final com.ibm.icu.text.BidiTransform$ReorderingScheme LOG_RTL_TO_LOG_RTL;
    public static final com.ibm.icu.text.BidiTransform$ReorderingScheme VIS_LTR_TO_VIS_LTR;
    public static final com.ibm.icu.text.BidiTransform$ReorderingScheme VIS_RTL_TO_VIS_RTL;
    private static final com.ibm.icu.text.BidiTransform$ReorderingScheme[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.text.BidiTransform$ReorderingScheme[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.ibm.icu.text.BidiTransform$ReorderingScheme;.clone
        // Доступ к полям: com.ibm.icu.text.BidiTransform$ReorderingScheme.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.BidiTransform$ReorderingScheme valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private BidiTransform$ReorderingScheme(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract boolean matches(byte arg0, com.ibm.icu.text.BidiTransform$Order arg1, byte arg2, com.ibm.icu.text.BidiTransform$Order arg3);

    abstract void doTransform(com.ibm.icu.text.BidiTransform arg0);

    BidiTransform$ReorderingScheme(java.lang.String arg0, int arg1, com.ibm.icu.text.BidiTransform$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.BidiTransform$ReorderingScheme.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
