package org.apache.commons.io;

// Декомпилировано с демаппингом из: org/apache/commons/io/IOCase.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final enum IOCase extends java.lang.Enum implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    public static final org.apache.commons.io.IOCase SENSITIVE;
    public static final org.apache.commons.io.IOCase INSENSITIVE;
    public static final org.apache.commons.io.IOCase SYSTEM;
    private static final long serialVersionUID = -6343169151696340687;
    private final java.lang.String name;
    private final transient boolean sensitive;
    private static final org.apache.commons.io.IOCase[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static org.apache.commons.io.IOCase[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lorg.apache.commons.io.IOCase;.clone
        // Доступ к полям: org.apache.commons.io.IOCase.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.IOCase valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.IOCase forName(java.lang.String arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "Invalid IOCase name: "
        // Вызовы методов: org.apache.commons.io.IOCase.values, org.apache.commons.io.IOCase.getName, java.lang.String.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private IOCase(java.lang.String arg0, int arg1, java.lang.String arg2, boolean arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: org.apache.commons.io.IOCase.name, org.apache.commons.io.IOCase.sensitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object readResolve() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.IOCase.forName
        // Доступ к полям: org.apache.commons.io.IOCase.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.IOCase.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isCaseSensitive() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.IOCase.sensitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int checkCompareTo(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "The strings must not be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.compareTo, java.lang.String.compareToIgnoreCase
        // Доступ к полям: org.apache.commons.io.IOCase.sensitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean checkEquals(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "The strings must not be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.equals, java.lang.String.equalsIgnoreCase
        // Доступ к полям: org.apache.commons.io.IOCase.sensitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean checkStartsWith(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.length, java.lang.String.regionMatches
        // Доступ к полям: org.apache.commons.io.IOCase.sensitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean checkEndsWith(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.String.length, java.lang.String.regionMatches
        // Доступ к полям: org.apache.commons.io.IOCase.sensitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int checkIndexOf(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.String.length, org.apache.commons.io.IOCase.checkRegionMatches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean checkRegionMatches(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.length, java.lang.String.regionMatches
        // Доступ к полям: org.apache.commons.io.IOCase.sensitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.IOCase.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
