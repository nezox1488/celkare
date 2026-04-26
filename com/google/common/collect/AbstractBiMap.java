package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/AbstractBiMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractBiMap extends com.google.common.collect.ForwardingMap implements com.google.common.collect.BiMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private transient java.util.Map delegate;
    transient com.google.common.collect.AbstractBiMap inverse;
    private transient java.util.Set keySet;
    private transient java.util.Set valueSet;
    private transient java.util.Set entrySet;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    AbstractBiMap(java.util.Map arg0, java.util.Map arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ForwardingMap.<init>, com.google.common.collect.AbstractBiMap.setDelegates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private AbstractBiMap(java.util.Map arg0, com.google.common.collect.AbstractBiMap arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ForwardingMap.<init>
        // Доступ к полям: com.google.common.collect.AbstractBiMap.delegate, com.google.common.collect.AbstractBiMap.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Map delegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.AbstractBiMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object checkKey(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object checkValue(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setDelegates(java.util.Map arg0, java.util.Map arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: com.google.common.base.Preconditions.checkState, java.util.Map.isEmpty, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.AbstractBiMap.makeInverse
        // Доступ к полям: com.google.common.collect.AbstractBiMap.delegate, com.google.common.collect.AbstractBiMap.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.AbstractBiMap makeInverse(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.AbstractBiMap$Inverse.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setInverse(com.google.common.collect.AbstractBiMap arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.AbstractBiMap.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractBiMap.containsKey
        // Доступ к полям: com.google.common.collect.AbstractBiMap.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.AbstractBiMap.putInBothMaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object forcePut(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.AbstractBiMap.putInBothMaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object putInBothMaps(java.lang.Object arg0, java.lang.Object arg1, boolean arg2) {
        // Байткод инструкций: 59
        // Строковые константы: "value already present: %s"
        // Вызовы методов: com.google.common.collect.AbstractBiMap.checkKey, com.google.common.collect.AbstractBiMap.checkValue, com.google.common.collect.AbstractBiMap.containsKey, com.google.common.collect.AbstractBiMap.get, com.google.common.base.Objects.equal и другие...
        // Доступ к полям: com.google.common.collect.AbstractBiMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateInverseMap(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.AbstractBiMap.removeFromInverseMap, java.util.Map.put
        // Доступ к полям: com.google.common.collect.AbstractBiMap.inverse, com.google.common.collect.AbstractBiMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.AbstractBiMap.containsKey, com.google.common.collect.AbstractBiMap.removeFromBothMaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object removeFromBothMaps(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.remove, com.google.common.collect.AbstractBiMap.removeFromInverseMap
        // Доступ к полям: com.google.common.collect.AbstractBiMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void removeFromInverseMap(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: com.google.common.collect.AbstractBiMap.inverse, com.google.common.collect.AbstractBiMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 62
        // Строковые константы: "value already present: "
        // Вызовы методов: java.util.Map.replaceAll, java.util.Map.clear, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.google.common.collect.AbstractBiMap.delegate, com.google.common.collect.AbstractBiMap.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: com.google.common.collect.AbstractBiMap.delegate, com.google.common.collect.AbstractBiMap.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.BiMap inverse() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.AbstractBiMap.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.AbstractBiMap$KeySet.<init>
        // Доступ к полям: com.google.common.collect.AbstractBiMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set values() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.AbstractBiMap$ValueSet.<init>
        // Доступ к полям: com.google.common.collect.AbstractBiMap.valueSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.AbstractBiMap$EntrySet.<init>
        // Доступ к полям: com.google.common.collect.AbstractBiMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator entrySetIterator() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, com.google.common.collect.AbstractBiMap$1.<init>
        // Доступ к полям: com.google.common.collect.AbstractBiMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractBiMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractBiMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map access$100(com.google.common.collect.AbstractBiMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.AbstractBiMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$200(com.google.common.collect.AbstractBiMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractBiMap.removeFromBothMaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$500(com.google.common.collect.AbstractBiMap arg0, java.lang.Object arg1, boolean arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.AbstractBiMap.updateInverseMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$600(com.google.common.collect.AbstractBiMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractBiMap.removeFromInverseMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractBiMap(java.util.Map arg0, com.google.common.collect.AbstractBiMap arg1, com.google.common.collect.AbstractBiMap$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractBiMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
