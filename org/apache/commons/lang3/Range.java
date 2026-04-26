package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/Range.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Range implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private final java.util.Comparator comparator;
    private final java.lang.Object minimum;
    private final java.lang.Object maximum;
    private transient int hashCode;
    private transient java.lang.String toString;

    // ========== МЕТОДЫ ==========

    public static org.apache.commons.lang3.Range method1(java.lang.Comparable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.Range.between
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.Range method1(java.lang.Object arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.Range.between
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.Range between(java.lang.Comparable arg0, java.lang.Comparable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.Range.between
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.Range between(java.lang.Object arg0, java.lang.Object arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.Range.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Range(java.lang.Object arg0, java.lang.Object arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 58
        // Строковые константы: "Elements in a range must not b...", ", element2="
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: org.apache.commons.lang3.Range$ComparableComparator.INSTANCE, org.apache.commons.lang3.Range.comparator, org.apache.commons.lang3.Range.minimum, org.apache.commons.lang3.Range.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getMinimum() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.Range.minimum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getMaximum() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.Range.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator getComparator() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.Range.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isNaturalOrdering() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.commons.lang3.Range.comparator, org.apache.commons.lang3.Range$ComparableComparator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.Comparator.compare
        // Доступ к полям: org.apache.commons.lang3.Range.comparator, org.apache.commons.lang3.Range.minimum, org.apache.commons.lang3.Range.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isAfter(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Comparator.compare
        // Доступ к полям: org.apache.commons.lang3.Range.comparator, org.apache.commons.lang3.Range.minimum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStartedBy(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Comparator.compare
        // Доступ к полям: org.apache.commons.lang3.Range.comparator, org.apache.commons.lang3.Range.minimum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEndedBy(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Comparator.compare
        // Доступ к полям: org.apache.commons.lang3.Range.comparator, org.apache.commons.lang3.Range.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBefore(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Comparator.compare
        // Доступ к полям: org.apache.commons.lang3.Range.comparator, org.apache.commons.lang3.Range.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int elementCompareTo(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "Element is null"
        // Вызовы методов: java.lang.NullPointerException.<init>, org.apache.commons.lang3.Range.isAfter, org.apache.commons.lang3.Range.isBefore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsRange(org.apache.commons.lang3.Range arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.commons.lang3.Range.contains
        // Доступ к полям: org.apache.commons.lang3.Range.minimum, org.apache.commons.lang3.Range.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isAfterRange(org.apache.commons.lang3.Range arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.lang3.Range.isAfter
        // Доступ к полям: org.apache.commons.lang3.Range.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isOverlappedBy(org.apache.commons.lang3.Range arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.commons.lang3.Range.contains
        // Доступ к полям: org.apache.commons.lang3.Range.minimum, org.apache.commons.lang3.Range.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBeforeRange(org.apache.commons.lang3.Range arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.lang3.Range.isBefore
        // Доступ к полям: org.apache.commons.lang3.Range.minimum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.commons.lang3.Range intersectionWith(org.apache.commons.lang3.Range arg0) {
        // Байткод инструкций: 62
        // Строковые константы: "Cannot calculate intersection ..."
        // Вызовы методов: org.apache.commons.lang3.Range.isOverlappedBy, java.lang.String.format, java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.Range.equals, org.apache.commons.lang3.Range.getComparator и другие...
        // Доступ к полям: org.apache.commons.lang3.Range.minimum, org.apache.commons.lang3.Range.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.getClass, java.lang.Object.equals
        // Доступ к полям: org.apache.commons.lang3.Range.minimum, org.apache.commons.lang3.Range.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.getClass, java.lang.Object.hashCode
        // Доступ к полям: org.apache.commons.lang3.Range.hashCode, org.apache.commons.lang3.Range.minimum, org.apache.commons.lang3.Range.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 25
        // Строковые константы: "[", "..", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.lang3.Range.toString, org.apache.commons.lang3.Range.minimum, org.apache.commons.lang3.Range.maximum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.String.format
        // Доступ к полям: org.apache.commons.lang3.Range.minimum, org.apache.commons.lang3.Range.maximum, org.apache.commons.lang3.Range.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
