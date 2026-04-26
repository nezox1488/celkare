package com.viaversion.viaversion.libs.kyori.adventure.key;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/key/KeyImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class KeyImpl implements com.viaversion.viaversion.libs.kyori.adventure.key.Key {

    // ========== ПОЛЯ ==========
    static final java.util.Comparator COMPARATOR;
    static final java.lang.String NAMESPACE_PATTERN = "[a-z0-9_\-.]+";
    static final java.lang.String VALUE_PATTERN = "[a-z0-9_\-./]+";
    private final java.lang.String namespace;
    private final java.lang.String value;

    // ========== МЕТОДЫ ==========

    KeyImpl(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 55
        // Строковые константы: "Non [a-z0-9_.-] character in n...", "Non [a-z0-9/._-] character in ...", "namespace" и еще 1
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.kyori.adventure.key.Key.parseableNamespace, com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.asString, java.lang.String.format, com.viaversion.viaversion.libs.kyori.adventure.key.InvalidKeyException.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.namespace, com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean allowedInNamespace(char arg0) {
        // Байткод инструкций: 30
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean allowedInValue(char arg0) {
        // Байткод инструкций: 33
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String namespace() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.namespace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String value() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String asString() {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.asString
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.namespace, com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String asString(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.asString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream examinableProperties() {
        // Байткод инструкций: 18
        // Строковые константы: "namespace", "value"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.of, java.util.stream.Stream.of
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.namespace, com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.key.Key.namespace, java.util.Objects.equals, com.viaversion.viaversion.libs.kyori.adventure.key.Key.value
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.namespace, com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.namespace, com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.key.Key.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
