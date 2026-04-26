package org.apache.logging.log4j;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/CloseableThreadContext$Instance.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CloseableThreadContext$Instance implements java.lang.AutoCloseable {

    // ========== ПОЛЯ ==========
    private int pushCount;
    private final java.util.Map originalValues;

    // ========== МЕТОДЫ ==========

    private CloseableThreadContext$Instance() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: org.apache.logging.log4j.CloseableThreadContext$Instance.pushCount, org.apache.logging.log4j.CloseableThreadContext$Instance.originalValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.CloseableThreadContext$Instance push(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.ThreadContext.push
        // Доступ к полям: org.apache.logging.log4j.CloseableThreadContext$Instance.pushCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.CloseableThreadContext$Instance push(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.ThreadContext.push
        // Доступ к полям: org.apache.logging.log4j.CloseableThreadContext$Instance.pushCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.CloseableThreadContext$Instance put(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Map.containsKey, org.apache.logging.log4j.ThreadContext.get, java.util.Map.put, org.apache.logging.log4j.ThreadContext.put
        // Доступ к полям: org.apache.logging.log4j.CloseableThreadContext$Instance.originalValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.CloseableThreadContext$Instance putAll(java.util.Map arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.logging.log4j.ThreadContext.getContext, org.apache.logging.log4j.ThreadContext.putAll, java.util.Map.keySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: org.apache.logging.log4j.CloseableThreadContext$Instance.originalValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.CloseableThreadContext$Instance pushAll(java.util.List arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.CloseableThreadContext$Instance.push
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.CloseableThreadContext$Instance.closeStack, org.apache.logging.log4j.CloseableThreadContext$Instance.closeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void closeMap() {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // Доступ к полям: org.apache.logging.log4j.CloseableThreadContext$Instance.originalValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void closeStack() {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.ThreadContext.pop
        // Доступ к полям: org.apache.logging.log4j.CloseableThreadContext$Instance.pushCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CloseableThreadContext$Instance(org.apache.logging.log4j.CloseableThreadContext$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.CloseableThreadContext$Instance.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
