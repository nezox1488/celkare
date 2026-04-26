package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/CharSet.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CharSet implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 5947847346149275958;
    public static final org.apache.commons.lang3.CharSet EMPTY;
    public static final org.apache.commons.lang3.CharSet ASCII_ALPHA;
    public static final org.apache.commons.lang3.CharSet ASCII_ALPHA_LOWER;
    public static final org.apache.commons.lang3.CharSet ASCII_ALPHA_UPPER;
    public static final org.apache.commons.lang3.CharSet ASCII_NUMERIC;
    protected static final java.util.Map COMMON;
    private final java.util.Set set;

    // ========== МЕТОДЫ ==========

    public static org.apache.commons.lang3.CharSet getInstance(java.lang.String[] arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Map.get, org.apache.commons.lang3.CharSet.<init>
        // Доступ к полям: org.apache.commons.lang3.CharSet.COMMON
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected CharSet(java.lang.String[] arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.<init>, java.util.Collections.synchronizedSet, org.apache.commons.lang3.CharSet.add
        // Доступ к полям: org.apache.commons.lang3.CharSet.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void add(java.lang.String arg0) {
        // Байткод инструкций: 110
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, org.apache.commons.lang3.CharRange.isNotIn, java.util.Set.add, org.apache.commons.lang3.CharRange.isIn и другие...
        // Доступ к полям: org.apache.commons.lang3.CharSet.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    org.apache.commons.lang3.CharRange[] getCharRanges() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Set.size, java.util.Set.toArray
        // Доступ к полям: org.apache.commons.lang3.CharSet.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(char arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.lang3.CharRange.contains
        // Доступ к полям: org.apache.commons.lang3.CharSet.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Set.equals
        // Доступ к полям: org.apache.commons.lang3.CharSet.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Set.hashCode
        // Доступ к полям: org.apache.commons.lang3.CharSet.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: org.apache.commons.lang3.CharSet.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
