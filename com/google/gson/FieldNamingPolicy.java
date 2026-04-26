package com.google.gson;

// Декомпилировано с демаппингом из: com/google/gson/FieldNamingPolicy.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract enum FieldNamingPolicy extends java.lang.Enum implements com.google.gson.FieldNamingStrategy {

    // ========== ПОЛЯ ==========
    public static final com.google.gson.FieldNamingPolicy IDENTITY;
    public static final com.google.gson.FieldNamingPolicy UPPER_CAMEL_CASE;
    public static final com.google.gson.FieldNamingPolicy UPPER_CAMEL_CASE_WITH_SPACES;
    public static final com.google.gson.FieldNamingPolicy LOWER_CASE_WITH_UNDERSCORES;
    public static final com.google.gson.FieldNamingPolicy LOWER_CASE_WITH_DASHES;
    private static final com.google.gson.FieldNamingPolicy[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.google.gson.FieldNamingPolicy[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.google.gson.FieldNamingPolicy;.clone
        // Доступ к полям: com.google.gson.FieldNamingPolicy.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.gson.FieldNamingPolicy valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private FieldNamingPolicy(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String separateCamelCase(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.String.charAt, java.lang.Character.isUpperCase, java.lang.StringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String upperCaseFirstLetter(java.lang.String arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.charAt, java.lang.String.length, java.lang.Character.isLetter, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String modifyString(char arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.substring, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    FieldNamingPolicy(java.lang.String arg0, int arg1, com.google.gson.FieldNamingPolicy$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.gson.FieldNamingPolicy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
