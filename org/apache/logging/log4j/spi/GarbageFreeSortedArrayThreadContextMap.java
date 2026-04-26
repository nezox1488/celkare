package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/GarbageFreeSortedArrayThreadContextMap.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class GarbageFreeSortedArrayThreadContextMap implements org.apache.logging.log4j.spi.ReadOnlyThreadContextMap, org.apache.logging.log4j.spi.ObjectThreadContextMap {

    // ========== ПОЛЯ ==========
    public static final java.lang.String INHERITABLE_MAP = "isThreadContextMapInheritable";
    protected static final int DEFAULT_INITIAL_CAPACITY = 16;
    protected static final java.lang.String PROPERTY_NAME_INITIAL_CAPACITY = "log4j2.ThreadContext.initial.capacity";
    protected final java.lang.ThreadLocal localMap;

    // ========== МЕТОДЫ ==========

    public GarbageFreeSortedArrayThreadContextMap() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.createThreadLocalMap
        // Доступ к полям: org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.ThreadLocal createThreadLocalMap() {
        // Байткод инструкций: 18
        // Строковые константы: "isThreadContextMapInheritable"
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getBooleanProperty, org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap$1.<init>, java.lang.ThreadLocal.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.util.StringMap createStringMap() {
        // Байткод инструкций: 8
        // Строковые константы: "log4j2.ThreadContext.initial.c..."
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getIntegerProperty, org.apache.logging.log4j.util.SortedArrayStringMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.util.StringMap createStringMap(org.apache.logging.log4j.util.ReadOnlyStringMap arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.util.SortedArrayStringMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.util.StringMap getThreadLocalMap() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.createStringMap, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.getThreadLocalMap, org.apache.logging.log4j.util.StringMap.putValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putValue(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.getThreadLocalMap, org.apache.logging.log4j.util.StringMap.putValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.Map.isEmpty, org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.getThreadLocalMap, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putAllValues(java.util.Map arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.Map.isEmpty, org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.getThreadLocalMap, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String get(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getValue(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.util.StringMap.getValue
        // Доступ к полям: org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.util.StringMap.remove
        // Доступ к полям: org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.ThreadLocal.get, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.util.StringMap.remove
        // Доступ к полям: org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.util.StringMap.clear
        // Доступ к полям: org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.util.StringMap.containsKey
        // Доступ к полям: org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map getCopy() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.ThreadLocal.get, java.util.HashMap.<init>, org.apache.logging.log4j.util.StringMap.toMap
        // Доступ к полям: org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.util.StringMap getReadOnlyContextData() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.createStringMap, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getImmutableMapOrNull() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.util.StringMap.toMap, java.util.Collections.unmodifiableMap
        // Доступ к полям: org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.util.StringMap.size
        // Доступ к полям: org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 14
        // Строковые константы: "{}"
        // Вызовы методов: java.lang.ThreadLocal.get, java.lang.Object.toString
        // Доступ к полям: org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.util.StringMap.hashCode
        // Доступ к полям: org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: org.apache.logging.log4j.spi.GarbageFreeSortedArrayThreadContextMap.getImmutableMapOrNull, org.apache.logging.log4j.spi.ThreadContextMap.getImmutableMapOrNull, java.util.Map.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
