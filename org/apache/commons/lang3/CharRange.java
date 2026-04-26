package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/CharRange.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class CharRange implements java.lang.Iterable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 8270183163158333422;
    private final char start;
    private final char end;
    private final boolean negated;
    private transient java.lang.String iToString;

    // ========== МЕТОДЫ ==========

    private CharRange(char arg0, char arg1, boolean arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.lang3.CharRange.start, org.apache.commons.lang3.CharRange.end, org.apache.commons.lang3.CharRange.negated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.commons.lang3.CharRange method1(char arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.CharRange.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.CharRange isNot(char arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.CharRange.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.CharRange isIn(char arg0, char arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.CharRange.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.CharRange isNotIn(char arg0, char arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.CharRange.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char getStart() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.CharRange.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char getEnd() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.CharRange.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean isNegated() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.CharRange.negated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(char arg0) {
        // Байткод инструкций: 22
        // Доступ к полям: org.apache.commons.lang3.CharRange.start, org.apache.commons.lang3.CharRange.end, org.apache.commons.lang3.CharRange.negated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(org.apache.commons.lang3.CharRange arg0) {
        // Байткод инструкций: 82
        // Строковые константы: "The Range must not be null"
        // Числовые константы: 65535
        // Вызовы методов: java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: org.apache.commons.lang3.CharRange.negated, org.apache.commons.lang3.CharRange.start, org.apache.commons.lang3.CharRange.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 36
        // Доступ к полям: org.apache.commons.lang3.CharRange.start, org.apache.commons.lang3.CharRange.end, org.apache.commons.lang3.CharRange.negated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 19
        // Доступ к полям: org.apache.commons.lang3.CharRange.start, org.apache.commons.lang3.CharRange.end, org.apache.commons.lang3.CharRange.negated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.commons.lang3.CharRange.isNegated, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.lang3.CharRange.iToString, org.apache.commons.lang3.CharRange.start, org.apache.commons.lang3.CharRange.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.CharRange$CharacterIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$100(org.apache.commons.lang3.CharRange arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.CharRange.negated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static char access$200(org.apache.commons.lang3.CharRange arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.CharRange.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    static char access$300(org.apache.commons.lang3.CharRange arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.CharRange.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

}
