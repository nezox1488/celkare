package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/ConstrainedFieldPosition.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ConstrainedFieldPosition {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.ConstrainedFieldPosition$ConstraintType fConstraint;
    private java.lang.Class fClassConstraint;
    private java.text.Format$Field fField;
    private java.lang.Object fValue;
    private int fStart;
    private int fLimit;
    private long fContext;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public ConstrainedFieldPosition() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.ConstrainedFieldPosition.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 22
        // Доступ к полям: com.ibm.icu.text.ConstrainedFieldPosition$ConstraintType.NONE, com.ibm.icu.text.ConstrainedFieldPosition.fConstraint, com.ibm.icu.text.ConstrainedFieldPosition.fClassConstraint, com.ibm.icu.text.ConstrainedFieldPosition.fField, com.ibm.icu.text.ConstrainedFieldPosition.fValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void constrainField(java.text.Format$Field arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "Cannot constrain on null field"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.ConstrainedFieldPosition$ConstraintType.FIELD, com.ibm.icu.text.ConstrainedFieldPosition.fConstraint, com.ibm.icu.text.ConstrainedFieldPosition.fClassConstraint, com.ibm.icu.text.ConstrainedFieldPosition.fField, com.ibm.icu.text.ConstrainedFieldPosition.fValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void constrainClass(java.lang.Class arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "Cannot constrain on null field..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.ConstrainedFieldPosition$ConstraintType.CLASS, com.ibm.icu.text.ConstrainedFieldPosition.fConstraint, com.ibm.icu.text.ConstrainedFieldPosition.fClassConstraint, com.ibm.icu.text.ConstrainedFieldPosition.fField, com.ibm.icu.text.ConstrainedFieldPosition.fValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void constrainFieldAndValue(java.text.Format$Field arg0, java.lang.Object arg1) {
        // Байткод инструкций: 13
        // Доступ к полям: com.ibm.icu.text.ConstrainedFieldPosition$ConstraintType.VALUE, com.ibm.icu.text.ConstrainedFieldPosition.fConstraint, com.ibm.icu.text.ConstrainedFieldPosition.fClassConstraint, com.ibm.icu.text.ConstrainedFieldPosition.fField, com.ibm.icu.text.ConstrainedFieldPosition.fValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.text.Format$Field getField() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.ConstrainedFieldPosition.fField
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getStart() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.ConstrainedFieldPosition.fStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLimit() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.ConstrainedFieldPosition.fLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object getFieldValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.ConstrainedFieldPosition.fValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getInt64IterationContext() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.ConstrainedFieldPosition.fContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setInt64IterationContext(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.ConstrainedFieldPosition.fContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setState(java.text.Format$Field arg0, java.lang.Object arg1, int arg2, int arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.text.ConstrainedFieldPosition.matchesField, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.text.ConstrainedFieldPosition.$assertionsDisabled, com.ibm.icu.text.ConstrainedFieldPosition.fField, com.ibm.icu.text.ConstrainedFieldPosition.fValue, com.ibm.icu.text.ConstrainedFieldPosition.fStart, com.ibm.icu.text.ConstrainedFieldPosition.fLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean matchesField(java.text.Format$Field arg0, java.lang.Object arg1) {
        // Байткод инструкций: 56
        // Строковые константы: "field must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.ConstrainedFieldPosition$ConstraintType.ordinal, java.lang.Object.getClass, java.lang.Class.isAssignableFrom, java.util.Objects.equals и другие...
        // Доступ к полям: com.ibm.icu.text.ConstrainedFieldPosition$1.$SwitchMap$com$ibm$icu$text$ConstrainedFieldPosition$ConstraintType, com.ibm.icu.text.ConstrainedFieldPosition.fConstraint, com.ibm.icu.text.ConstrainedFieldPosition.fClassConstraint, com.ibm.icu.text.ConstrainedFieldPosition.fField, com.ibm.icu.text.ConstrainedFieldPosition.fValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 38
        // Строковые константы: "CFPos["
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.ConstrainedFieldPosition.fStart, com.ibm.icu.text.ConstrainedFieldPosition.fLimit, com.ibm.icu.text.ConstrainedFieldPosition.fField
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
