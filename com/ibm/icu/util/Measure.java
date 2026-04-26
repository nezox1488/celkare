package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/Measure.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Measure {

    // ========== ПОЛЯ ==========
    private final java.lang.Number number;
    private final com.ibm.icu.util.MeasureUnit unit;

    // ========== МЕТОДЫ ==========

    public Measure(java.lang.Number arg0, com.ibm.icu.util.MeasureUnit arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "Number and MeasureUnit must no..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: com.ibm.icu.util.Measure.number, com.ibm.icu.util.Measure.unit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.util.MeasureUnit.equals, com.ibm.icu.util.Measure.numbersEqual
        // Доступ к полям: com.ibm.icu.util.Measure.unit, com.ibm.icu.util.Measure.number
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean numbersEqual(java.lang.Number arg0, java.lang.Number arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.equals, java.lang.Number.doubleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Number.doubleValue, java.lang.Double.valueOf, java.lang.Double.hashCode, com.ibm.icu.util.MeasureUnit.hashCode
        // Доступ к полям: com.ibm.icu.util.Measure.number, com.ibm.icu.util.Measure.unit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, com.ibm.icu.util.MeasureUnit.toString, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.util.Measure.number, com.ibm.icu.util.Measure.unit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Number getNumber() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Measure.number
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.MeasureUnit getUnit() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Measure.unit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
