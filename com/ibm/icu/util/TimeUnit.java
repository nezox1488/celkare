package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/TimeUnit.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TimeUnit extends com.ibm.icu.util.MeasureUnit {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -2839973855554750484;
    private final int index;

    // ========== МЕТОДЫ ==========

    TimeUnit(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.MeasureUnit.<init>
        // Доступ к полям: com.ibm.icu.util.TimeUnit.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.util.TimeUnit[] values() {
        // Байткод инструкций: 31
        // Доступ к полям: com.ibm.icu.util.TimeUnit.SECOND, com.ibm.icu.util.TimeUnit.MINUTE, com.ibm.icu.util.TimeUnit.HOUR, com.ibm.icu.util.TimeUnit.DAY, com.ibm.icu.util.TimeUnit.WEEK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.MeasureUnit$MeasureUnitProxy.<init>
        // Доступ к полям: com.ibm.icu.util.TimeUnit.type, com.ibm.icu.util.TimeUnit.subType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object readResolve() throws java.io.ObjectStreamException {
        // Байткод инструкций: 38
        // Строковые константы: "Bad index: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.InvalidObjectException.<init>
        // Доступ к полям: com.ibm.icu.util.TimeUnit.index, com.ibm.icu.util.TimeUnit.SECOND, com.ibm.icu.util.TimeUnit.MINUTE, com.ibm.icu.util.TimeUnit.HOUR, com.ibm.icu.util.TimeUnit.DAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
