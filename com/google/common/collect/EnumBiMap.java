package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/EnumBiMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class EnumBiMap extends com.google.common.collect.AbstractBiMap {

    // ========== ПОЛЯ ==========
    private transient java.lang.Class keyType;
    private transient java.lang.Class valueType;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.EnumBiMap create(java.lang.Class arg0, java.lang.Class arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.EnumBiMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.EnumBiMap create(java.util.Map arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.EnumBiMap.inferKeyType, com.google.common.collect.EnumBiMap.inferValueType, com.google.common.collect.EnumBiMap.create, com.google.common.collect.EnumBiMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private EnumBiMap(java.lang.Class arg0, java.lang.Class arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.EnumMap.<init>, com.google.common.collect.WellBehavedMap.wrap, com.google.common.collect.AbstractBiMap.<init>
        // Доступ к полям: com.google.common.collect.EnumBiMap.keyType, com.google.common.collect.EnumBiMap.valueType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Class inferKeyType(java.util.Map arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.google.common.collect.EnumBiMap.keyType, com.google.common.collect.EnumHashBiMap.keyType, java.util.Map.isEmpty, com.google.common.base.Preconditions.checkArgument, java.util.Map.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Class inferValueType(java.util.Map arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Map.isEmpty, com.google.common.base.Preconditions.checkArgument, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.next
        // Доступ к полям: com.google.common.collect.EnumBiMap.valueType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Class keyType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.EnumBiMap.keyType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Class valueType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.EnumBiMap.valueType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Enum checkKey(java.lang.Enum arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Enum checkValue(java.lang.Enum arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeObject, com.google.common.collect.Serialization.writeMap
        // Доступ к полям: com.google.common.collect.EnumBiMap.keyType, com.google.common.collect.EnumBiMap.valueType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 30
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readObject, java.util.EnumMap.<init>, com.google.common.collect.WellBehavedMap.wrap, com.google.common.collect.EnumBiMap.setDelegates
        // Доступ к полям: com.google.common.collect.EnumBiMap.keyType, com.google.common.collect.EnumBiMap.valueType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractBiMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractBiMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractBiMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.BiMap inverse() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractBiMap.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractBiMap.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractBiMap.replaceAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractBiMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractBiMap.containsValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.lang.Object checkValue(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.EnumBiMap.checkValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object checkKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.EnumBiMap.checkKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
