package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/JavaTimeZone.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class JavaTimeZone extends com.ibm.icu.util.TimeZone {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 6977448185543929364;
    private static final java.util.TreeSet AVAILABLESET;
    private java.util.TimeZone javatz;
    private transient java.util.Calendar javacal;
    private static java.lang.reflect.Method mObservesDaylightTime;
    private volatile transient boolean isFrozen;

    // ========== МЕТОДЫ ==========

    public JavaTimeZone() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.TimeZone.getDefault, com.ibm.icu.impl.JavaTimeZone.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JavaTimeZone(java.util.TimeZone arg0, java.lang.String arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.util.TimeZone.<init>, java.util.TimeZone.getID, com.ibm.icu.impl.JavaTimeZone.setID, java.util.GregorianCalendar.<init>
        // Доступ к полям: com.ibm.icu.impl.JavaTimeZone.isFrozen, com.ibm.icu.impl.JavaTimeZone.javatz, com.ibm.icu.impl.JavaTimeZone.javacal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.impl.JavaTimeZone createTimeZone(java.lang.String arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.TreeSet.contains, java.util.TimeZone.getTimeZone, com.ibm.icu.util.TimeZone.getCanonicalID, com.ibm.icu.impl.JavaTimeZone.<init>
        // Доступ к полям: com.ibm.icu.impl.JavaTimeZone.AVAILABLESET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getOffset(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.TimeZone.getOffset
        // Доступ к полям: com.ibm.icu.impl.JavaTimeZone.javatz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void getOffset(long arg0, boolean arg1, int[] arg2) {
        // Байткод инструкций: 199
        // Вызовы методов: com.ibm.icu.impl.Grego.timeToFields, java.util.Calendar.clear, java.util.Calendar.set, java.util.Calendar.get, java.lang.Math.abs и другие...
        // Доступ к полям: com.ibm.icu.impl.JavaTimeZone.javacal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRawOffset() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.TimeZone.getRawOffset
        // Доступ к полям: com.ibm.icu.impl.JavaTimeZone.javatz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean inDaylightTime(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.TimeZone.inDaylightTime
        // Доступ к полям: com.ibm.icu.impl.JavaTimeZone.javatz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setRawOffset(int arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Attempt to modify a frozen Jav..."
        // Вызовы методов: com.ibm.icu.impl.JavaTimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>, java.util.TimeZone.setRawOffset
        // Доступ к полям: com.ibm.icu.impl.JavaTimeZone.javatz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean useDaylightTime() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.TimeZone.useDaylightTime
        // Доступ к полям: com.ibm.icu.impl.JavaTimeZone.javatz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean observesDaylightTime() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.reflect.Method.invoke, java.lang.Boolean.booleanValue, com.ibm.icu.util.TimeZone.observesDaylightTime
        // Доступ к полям: com.ibm.icu.impl.JavaTimeZone.mObservesDaylightTime, com.ibm.icu.impl.JavaTimeZone.javatz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getDSTSavings() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.TimeZone.getDSTSavings
        // Доступ к полям: com.ibm.icu.impl.JavaTimeZone.javatz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.TimeZone unwrap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.JavaTimeZone.javatz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.JavaTimeZone.isFrozen, com.ibm.icu.impl.JavaTimeZone.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.TimeZone.hashCode, java.lang.Object.hashCode
        // Доступ к полям: com.ibm.icu.impl.JavaTimeZone.javatz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.util.GregorianCalendar.<init>
        // Доступ к полям: com.ibm.icu.impl.JavaTimeZone.javatz, com.ibm.icu.impl.JavaTimeZone.javacal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isFrozen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.JavaTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.util.TimeZone freeze() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.JavaTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZone cloneAsThawed() {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.util.TimeZone.cloneAsThawed, java.util.TimeZone.clone, java.util.GregorianCalendar.<init>
        // Доступ к полям: com.ibm.icu.impl.JavaTimeZone.javatz, com.ibm.icu.impl.JavaTimeZone.javacal, com.ibm.icu.impl.JavaTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.JavaTimeZone.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.JavaTimeZone.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
