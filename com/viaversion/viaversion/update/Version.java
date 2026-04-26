package com.viaversion.viaversion.update;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/update/Version.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Version implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    private static final java.util.regex.Pattern semVer;
    private final int[] parts;
    private final java.lang.String tag;

    // ========== МЕТОДЫ ==========

    public Version(java.lang.String arg0) {
        // Байткод инструкций: 73
        // Строковые константы: "Version can not be null", "Invalid version format", "a" и еще 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches, java.util.regex.Matcher.group и другие...
        // Доступ к полям: com.viaversion.viaversion.update.Version.parts, com.viaversion.viaversion.update.Version.semVer, com.viaversion.viaversion.update.Version.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int compare(com.viaversion.viaversion.update.Version arg0, com.viaversion.viaversion.update.Version arg1) {
        // Байткод инструкций: 97
        // Вызовы методов: java.lang.Math.max, java.lang.String.isEmpty и другие...
        // Доступ к полям: com.viaversion.viaversion.update.Version.parts, com.viaversion.viaversion.update.Version.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean equals(com.viaversion.viaversion.update.Version arg0, com.viaversion.viaversion.update.Version arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.update.Version.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 52
        // Строковые константы: ".", "-", ""
        // Вызовы методов: java.lang.String.valueOf, java.lang.StringBuilder.<init>, com.google.common.base.Joiner.on, com.google.common.base.Joiner.join, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.viaversion.viaversion.update.Version.parts, com.viaversion.viaversion.update.Version.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(com.viaversion.viaversion.update.Version arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.update.Version.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.update.Version.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Objects.hash, java.util.Arrays.hashCode
        // Доступ к полям: com.viaversion.viaversion.update.Version.tag, com.viaversion.viaversion.update.Version.parts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getTag() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.update.Version.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.update.Version.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
