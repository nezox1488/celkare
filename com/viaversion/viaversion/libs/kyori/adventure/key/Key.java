package com.viaversion.viaversion.libs.kyori.adventure.key;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/key/Key.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Key implements java.lang.Comparable, com.viaversion.viaversion.libs.kyori.examination.Examinable, com.viaversion.viaversion.libs.kyori.adventure.key.Namespaced, com.viaversion.viaversion.libs.kyori.adventure.key.Keyed {

    // ========== ПОЛЯ ==========
    public static final java.lang.String MINECRAFT_NAMESPACE = "minecraft";
    public static final char DEFAULT_SEPARATOR = 58;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.key.Key key(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.key.Key.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.key.Key key(java.lang.String arg0, char arg1) {
        // Байткод инструкций: 32
        // Строковые константы: "minecraft"
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.substring, com.viaversion.viaversion.libs.kyori.adventure.key.Key.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.key.Key key(com.viaversion.viaversion.libs.kyori.adventure.key.Namespaced arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.key.Namespaced.namespace, com.viaversion.viaversion.libs.kyori.adventure.key.Key.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.key.Key key(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Comparator comparator() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.COMPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean parseable(java.lang.String arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "minecraft"
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.substring, com.viaversion.viaversion.libs.kyori.adventure.key.Key.parseableNamespace, com.viaversion.viaversion.libs.kyori.adventure.key.Key.parseableValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean parseableNamespace(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.viaversion.viaversion.libs.kyori.adventure.key.Key.allowedInNamespace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean parseableValue(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.viaversion.viaversion.libs.kyori.adventure.key.Key.allowedInValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean allowedInNamespace(char arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.allowedInNamespace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean allowedInValue(char arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.key.KeyImpl.allowedInValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract java.lang.String namespace();

    public abstract java.lang.String value();

    public abstract java.lang.String asString();

    public java.util.stream.Stream examinableProperties() {
        // Байткод инструкций: 18
        // Строковые константы: "namespace", "value"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.key.Key.namespace, com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.of, com.viaversion.viaversion.libs.kyori.adventure.key.Key.value, java.util.stream.Stream.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.key.Key.comparator, java.util.Comparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.key.Key key() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.key.Key.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
