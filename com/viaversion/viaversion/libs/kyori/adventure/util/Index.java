package com.viaversion.viaversion.libs.kyori.adventure.util;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/util/Index.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Index {

    // ========== ПОЛЯ ==========
    private final java.util.Map keyToValue;
    private final java.util.Map valueToKey;

    // ========== МЕТОДЫ ==========

    private Index(java.util.Map arg0, java.util.Map arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.util.Index.keyToValue, com.viaversion.viaversion.libs.kyori.adventure.util.Index.valueToKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.util.Index create(java.lang.Class arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Class.getEnumConstants, com.viaversion.viaversion.libs.kyori.adventure.util.Index.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.util.Index create(java.lang.Class arg0, java.util.function.Function arg1, java.lang.Enum[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.util.Index.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.util.Index create(java.util.function.Function arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.util.Index.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.util.Index create(java.util.function.Function arg0, java.util.List arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.util.Index.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.kyori.adventure.util.Index create(java.lang.Object[] arg0, java.util.function.IntFunction arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Arrays.asList, com.viaversion.viaversion.libs.kyori.adventure.util.Index.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.kyori.adventure.util.Index create(java.util.List arg0, java.util.function.IntFunction arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 86
        // Строковые константы: "Key %s already mapped to value...", "Value %s already mapped to key..."
        // Вызовы методов: java.util.List.size, java.util.HashMap.<init>, java.util.function.IntFunction.apply, java.util.List.get, java.util.function.Function.apply и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keys() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.keySet, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.util.Index.keyToValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object key(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.util.Index.valueToKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object keyOrThrow(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "There is no key for value "
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.util.Index.key, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.NoSuchElementException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object keyOr(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.util.Index.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set values() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.keySet, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.util.Index.valueToKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object value(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.util.Index.keyToValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object valueOrThrow(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "There is no value for key "
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.util.Index.value, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.NoSuchElementException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object valueOr(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.util.Index.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map keyToValue() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableMap
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.util.Index.keyToValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map valueToKey() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableMap
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.util.Index.valueToKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map lambda$create$0(java.lang.Class arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.EnumMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
