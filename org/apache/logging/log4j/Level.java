package org.apache.logging.log4j;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/Level.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Level implements java.lang.Comparable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    public static final org.apache.logging.log4j.Level OFF;
    public static final org.apache.logging.log4j.Level FATAL;
    public static final org.apache.logging.log4j.Level ERROR;
    public static final org.apache.logging.log4j.Level WARN;
    public static final org.apache.logging.log4j.Level INFO;
    public static final org.apache.logging.log4j.Level DEBUG;
    public static final org.apache.logging.log4j.Level TRACE;
    public static final org.apache.logging.log4j.Level ALL;
    public static final java.lang.String CATEGORY = "Level";
    private static final java.util.concurrent.ConcurrentMap LEVELS;
    private static final long serialVersionUID = 1581082;
    private final java.lang.String name;
    private final int intLevel;
    private final org.apache.logging.log4j.spi.StandardLevel standardLevel;

    // ========== МЕТОДЫ ==========

    private Level(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 50
        // Строковые константы: "Illegal null or empty Level na...", "Illegal Level int less than ze...", "Level " и еще 1
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.util.Strings.isEmpty, java.lang.IllegalArgumentException.<init>, org.apache.logging.log4j.spi.StandardLevel.getStandardLevel, java.util.concurrent.ConcurrentMap.putIfAbsent
        // Доступ к полям: org.apache.logging.log4j.Level.name, org.apache.logging.log4j.Level.intLevel, org.apache.logging.log4j.Level.standardLevel, org.apache.logging.log4j.Level.LEVELS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int intLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.Level.intLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.logging.log4j.spi.StandardLevel getStandardLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.Level.standardLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isInRange(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Level arg1) {
        // Байткод инструкций: 16
        // Доступ к полям: org.apache.logging.log4j.Level.intLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isLessSpecificThan(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.logging.log4j.Level.intLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isMoreSpecificThan(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.logging.log4j.Level.intLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.Level clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.CloneNotSupportedException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 19
        // Доступ к полям: org.apache.logging.log4j.Level.intLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Class getDeclaringClass() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: org.apache.logging.log4j.Level.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String name() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.Level.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.Level.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Level forName(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, org.apache.logging.log4j.Level.<init>
        // Доступ к полям: org.apache.logging.log4j.Level.LEVELS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Level getLevel(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get
        // Доступ к полям: org.apache.logging.log4j.Level.LEVELS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Level toLevel(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.Level.toLevel
        // Доступ к полям: org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Level toLevel(java.lang.String arg0, org.apache.logging.log4j.Level arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.String.toUpperCase, java.util.concurrent.ConcurrentMap.get
        // Доступ к полям: org.apache.logging.log4j.Level.LEVELS, java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Level[] values() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.concurrent.ConcurrentMap.values, java.util.Collection.size, java.util.Collection.toArray
        // Доступ к полям: org.apache.logging.log4j.Level.LEVELS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.Level valueOf(java.lang.String arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "No level name given.", "Unknown level constant [", "]."
        // Вызовы методов: java.util.Objects.requireNonNull, java.lang.String.toUpperCase, java.util.concurrent.ConcurrentMap.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: java.util.Locale.ENGLISH, org.apache.logging.log4j.Level.LEVELS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Enum valueOf(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object readResolve() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.Level.valueOf
        // Доступ к полям: org.apache.logging.log4j.Level.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.Level.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.Level.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
