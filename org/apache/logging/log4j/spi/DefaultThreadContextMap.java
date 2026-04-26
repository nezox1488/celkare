package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/DefaultThreadContextMap.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DefaultThreadContextMap implements org.apache.logging.log4j.spi.ThreadContextMap, org.apache.logging.log4j.util.ReadOnlyStringMap {

    // ========== ПОЛЯ ==========
    public static final java.lang.String INHERITABLE_MAP = "isThreadContextMapInheritable";
    private final boolean useMap;
    private final java.lang.ThreadLocal localMap;

    // ========== МЕТОДЫ ==========

    public DefaultThreadContextMap() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.spi.DefaultThreadContextMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultThreadContextMap(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.spi.DefaultThreadContextMap.createThreadLocalMap
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.useMap, org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.ThreadLocal createThreadLocalMap(boolean arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "isThreadContextMapInheritable"
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getBooleanProperty, org.apache.logging.log4j.spi.DefaultThreadContextMap$1.<init>, java.lang.ThreadLocal.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.ThreadLocal.get, java.util.HashMap.<init>, java.util.Map.put, java.util.Collections.unmodifiableMap, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.useMap, org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.ThreadLocal.get, java.util.Map.size, java.util.HashMap.<init>, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.useMap, org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String get(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.ThreadLocal.get, java.util.Map.get
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.ThreadLocal.get, java.util.HashMap.<init>, java.util.Map.remove, java.util.Collections.unmodifiableMap, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.ThreadLocal.get, java.util.HashMap.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.ThreadLocal.remove
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map toMap() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.spi.DefaultThreadContextMap.getCopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.ThreadLocal.get, java.util.Map.containsKey
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEach(org.apache.logging.log4j.util.BiConsumer arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.ThreadLocal.get, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEach(org.apache.logging.log4j.util.TriConsumer arg0, java.lang.Object arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.ThreadLocal.get, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getValue(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.ThreadLocal.get, java.util.Map.get
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getCopy() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.ThreadLocal.get, java.util.HashMap.<init>
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getImmutableMapOrNull() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.ThreadLocal.get
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.ThreadLocal.get, java.util.Map.size
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.ThreadLocal.get, java.util.Map.size
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 14
        // Строковые константы: "{}"
        // Вызовы методов: java.lang.ThreadLocal.get, java.lang.Object.toString
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.ThreadLocal.get, java.util.Map.hashCode, java.lang.Boolean.valueOf, java.lang.Boolean.hashCode
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap, org.apache.logging.log4j.spi.DefaultThreadContextMap.useMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.spi.ThreadContextMap.getImmutableMapOrNull, java.util.Map.equals и другие...
        // Доступ к полям: org.apache.logging.log4j.spi.DefaultThreadContextMap.useMap, org.apache.logging.log4j.spi.DefaultThreadContextMap.localMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
