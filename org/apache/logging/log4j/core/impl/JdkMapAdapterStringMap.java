package org.apache.logging.log4j.core.impl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/impl/JdkMapAdapterStringMap.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class JdkMapAdapterStringMap implements org.apache.logging.log4j.util.StringMap {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7348247784983193612;
    private static final java.lang.String FROZEN = "Frozen collection cannot be modified";
    private static final java.util.Comparator NULL_FIRST_COMPARATOR;
    private final java.util.Map map;
    private boolean immutable;
    private transient java.lang.String[] sortedKeys;
    private static org.apache.logging.log4j.util.TriConsumer PUT_ALL;

    // ========== МЕТОДЫ ==========

    public JdkMapAdapterStringMap() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.HashMap.<init>, org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkMapAdapterStringMap(java.util.Map arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "map"
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.immutable, org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map toMap() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void assertNotFrozen() {
        // Байткод инструкций: 10
        // Строковые константы: "Frozen collection cannot be mo..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.immutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEach(org.apache.logging.log4j.util.BiConsumer arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.getSortedKeys, java.util.Map.get, org.apache.logging.log4j.util.BiConsumer.accept
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEach(org.apache.logging.log4j.util.TriConsumer arg0, java.lang.Object arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.getSortedKeys, java.util.Map.get, org.apache.logging.log4j.util.TriConsumer.accept
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String[] getSortedKeys() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Map.keySet, java.util.Map.size, java.util.Set.toArray, java.util.Arrays.sort
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.sortedKeys, org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.map, org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.NULL_FIRST_COMPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getValue(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.isEmpty
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.size
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.isEmpty, org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.assertNotFrozen, java.util.Map.clear
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.map, org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.sortedKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void freeze() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.immutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isFrozen() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.immutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(org.apache.logging.log4j.util.ReadOnlyStringMap arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.assertNotFrozen, org.apache.logging.log4j.util.ReadOnlyStringMap.forEach
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.PUT_ALL, org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.map, org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.sortedKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putValue(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.assertNotFrozen, java.lang.String.valueOf, java.util.Map.put
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.map, org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.sortedKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Map.containsKey, org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.assertNotFrozen, java.util.Map.remove
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.map, org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.sortedKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 56
        // Строковые константы: ", "
        // Вызовы методов: java.util.Map.size, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.getSortedKeys, java.util.Map.get и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.Map.equals
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.map, org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.immutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.hashCode
        // Доступ к полям: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.map, org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.immutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
