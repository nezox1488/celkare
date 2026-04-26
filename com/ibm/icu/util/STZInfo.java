package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/STZInfo.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class STZInfo implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7849612037842370168;
    int field82;
    int field83;
    int sdwm;
    int sdw;
    int field84;
    int sdm;
    boolean field85;
    int field86;
    int edwm;
    int edw;
    int field87;
    int edm;
    boolean field88;

    // ========== МЕТОДЫ ==========

    STZInfo() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.util.STZInfo.sy, com.ibm.icu.util.STZInfo.sm, com.ibm.icu.util.STZInfo.em
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setStart(int arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 19
        // Доступ к полям: com.ibm.icu.util.STZInfo.sm, com.ibm.icu.util.STZInfo.sdwm, com.ibm.icu.util.STZInfo.sdw, com.ibm.icu.util.STZInfo.st, com.ibm.icu.util.STZInfo.sdm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setEnd(int arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 19
        // Доступ к полям: com.ibm.icu.util.STZInfo.em, com.ibm.icu.util.STZInfo.edwm, com.ibm.icu.util.STZInfo.edw, com.ibm.icu.util.STZInfo.et, com.ibm.icu.util.STZInfo.edm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void applyTo(com.ibm.icu.util.SimpleTimeZone arg0) {
        // Байткод инструкций: 104
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.setStartYear, com.ibm.icu.util.SimpleTimeZone.setStartRule, com.ibm.icu.util.SimpleTimeZone.setEndRule и другие...
        // Доступ к полям: com.ibm.icu.util.STZInfo.sy, com.ibm.icu.util.STZInfo.sm, com.ibm.icu.util.STZInfo.sdm, com.ibm.icu.util.STZInfo.sdwm, com.ibm.icu.util.STZInfo.sdw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
