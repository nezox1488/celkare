package com.viaversion.viaversion.libs.gson.internal;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/JavaVersion.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class JavaVersion {

    // ========== ПОЛЯ ==========
    private static final int majorJavaVersion;

    // ========== МЕТОДЫ ==========

    private static int determineMajorJavaVersion() {
        // Байткод инструкций: 6
        // Строковые константы: "java.version"
        // Вызовы методов: java.lang.System.getProperty, com.viaversion.viaversion.libs.gson.internal.JavaVersion.getMajorJavaVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getMajorJavaVersion(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.JavaVersion.parseDotted, com.viaversion.viaversion.libs.gson.internal.JavaVersion.extractBeginningInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int parseDotted(java.lang.String arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "[._]"
        // Вызовы методов: java.lang.String.split, java.lang.Integer.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int extractBeginningInt(java.lang.String arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.String.charAt, java.lang.Character.isDigit, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getMajorJavaVersion() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.JavaVersion.majorJavaVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isJava9OrLater() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.JavaVersion.majorJavaVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private JavaVersion() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
