package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/TimeZone$ConstantZone.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class TimeZone$ConstantZone extends com.ibm.icu.util.TimeZone {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private int rawOffset;
    private volatile transient boolean isFrozen;

    // ========== МЕТОДЫ ==========

    private TimeZone$ConstantZone(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.TimeZone.<init>
        // Доступ к полям: com.ibm.icu.util.TimeZone$ConstantZone.isFrozen, com.ibm.icu.util.TimeZone$ConstantZone.rawOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOffset(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.TimeZone$ConstantZone.rawOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setRawOffset(int arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Attempt to modify a frozen Tim..."
        // Вызовы методов: com.ibm.icu.util.TimeZone$ConstantZone.isFrozen, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: com.ibm.icu.util.TimeZone$ConstantZone.rawOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRawOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.TimeZone$ConstantZone.rawOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean useDaylightTime() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean inDaylightTime(java.util.Date arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFrozen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.TimeZone$ConstantZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.util.TimeZone freeze() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.util.TimeZone$ConstantZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZone cloneAsThawed() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.TimeZone.cloneAsThawed
        // Доступ к полям: com.ibm.icu.util.TimeZone$ConstantZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.TimeZone$ConstantZone.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.TimeZone$ConstantZone.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    TimeZone$ConstantZone(int arg0, java.lang.String arg1, com.ibm.icu.util.TimeZone$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.TimeZone$ConstantZone.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
