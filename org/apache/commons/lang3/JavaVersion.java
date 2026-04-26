package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/JavaVersion.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final enum JavaVersion extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final org.apache.commons.lang3.JavaVersion JAVA_0_9;
    public static final org.apache.commons.lang3.JavaVersion JAVA_1_1;
    public static final org.apache.commons.lang3.JavaVersion JAVA_1_2;
    public static final org.apache.commons.lang3.JavaVersion JAVA_1_3;
    public static final org.apache.commons.lang3.JavaVersion JAVA_1_4;
    public static final org.apache.commons.lang3.JavaVersion JAVA_1_5;
    public static final org.apache.commons.lang3.JavaVersion JAVA_1_6;
    public static final org.apache.commons.lang3.JavaVersion JAVA_1_7;
    public static final org.apache.commons.lang3.JavaVersion JAVA_1_8;
    public static final org.apache.commons.lang3.JavaVersion JAVA_1_9;
    public static final org.apache.commons.lang3.JavaVersion JAVA_9;
    public static final org.apache.commons.lang3.JavaVersion JAVA_RECENT;
    private final float value;
    private final java.lang.String name;
    private static final org.apache.commons.lang3.JavaVersion[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static org.apache.commons.lang3.JavaVersion[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lorg.apache.commons.lang3.JavaVersion;.clone
        // Доступ к полям: org.apache.commons.lang3.JavaVersion.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.JavaVersion valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private JavaVersion(java.lang.String arg0, int arg1, float arg2, java.lang.String arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: org.apache.commons.lang3.JavaVersion.value, org.apache.commons.lang3.JavaVersion.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean atLeast(org.apache.commons.lang3.JavaVersion arg0) {
        // Байткод инструкций: 12
        // Доступ к полям: org.apache.commons.lang3.JavaVersion.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static org.apache.commons.lang3.JavaVersion getJavaVersion(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.JavaVersion.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.commons.lang3.JavaVersion get(java.lang.String arg0) {
        // Байткод инструкций: 116
        // Строковые константы: "0.9", "1.1", "1.2" и еще 7
        // Числовые константы: 0.9
        // Вызовы методов: java.lang.String.equals, org.apache.commons.lang3.JavaVersion.toFloatVersion, java.lang.String.indexOf, java.lang.Math.max, java.lang.String.length и другие...
        // Доступ к полям: org.apache.commons.lang3.JavaVersion.JAVA_0_9, org.apache.commons.lang3.JavaVersion.JAVA_1_1, org.apache.commons.lang3.JavaVersion.JAVA_1_2, org.apache.commons.lang3.JavaVersion.JAVA_1_3, org.apache.commons.lang3.JavaVersion.JAVA_1_4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.JavaVersion.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static float maxVersion() {
        // Байткод инструкций: 14
        // Строковые константы: "java.specification.version", "99.0"
        // Числовые константы: 99.0
        // Вызовы методов: java.lang.System.getProperty, org.apache.commons.lang3.JavaVersion.toFloatVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private static float toFloatVersion(java.lang.String arg0) {
        // Байткод инструкций: 41
        // Строковые константы: ".", "\."
        // Числовые константы: -1.0, -1.0, -1.0
        // Вызовы методов: java.lang.String.contains, java.lang.String.split, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
