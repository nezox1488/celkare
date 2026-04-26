package org.apache.logging.log4j;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/ThreadContext.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ThreadContext {

    // ========== ПОЛЯ ==========
    public static final java.util.Map EMPTY_MAP;
    public static final org.apache.logging.log4j.spi.ThreadContextStack EMPTY_STACK;
    private static final java.lang.String DISABLE_MAP = "disableThreadContextMap";
    private static final java.lang.String DISABLE_STACK = "disableThreadContextStack";
    private static final java.lang.String DISABLE_ALL = "disableThreadContext";
    private static boolean disableAll;
    private static boolean useMap;
    private static boolean useStack;
    private static org.apache.logging.log4j.spi.ThreadContextMap contextMap;
    private static org.apache.logging.log4j.spi.ThreadContextStack contextStack;
    private static org.apache.logging.log4j.spi.ReadOnlyThreadContextMap readOnlyContextMap;

    // ========== МЕТОДЫ ==========

    private ThreadContext() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void init() {
        // Байткод инструкций: 56
        // Строковые константы: "disableThreadContext", "disableThreadContextStack", "disableThreadContextMap"
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getBooleanProperty, org.apache.logging.log4j.spi.DefaultThreadContextStack.<init>, org.apache.logging.log4j.spi.NoOpThreadContextMap.<init>, org.apache.logging.log4j.spi.ThreadContextMapFactory.createThreadContextMap и другие...
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextMap, org.apache.logging.log4j.ThreadContext.disableAll, org.apache.logging.log4j.ThreadContext.useStack, org.apache.logging.log4j.ThreadContext.useMap, org.apache.logging.log4j.ThreadContext.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void put(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextMap.put
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void putAll(java.util.Map arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextMap2.putAll, org.apache.logging.log4j.spi.DefaultThreadContextMap.putAll, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String get(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextMap.get
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void remove(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextMap.remove
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void removeAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.logging.log4j.spi.CleanableThreadContextMap.removeAll, org.apache.logging.log4j.spi.DefaultThreadContextMap.removeAll, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void clearMap() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextMap.clear
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void clearAll() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.ThreadContext.clearMap, org.apache.logging.log4j.ThreadContext.clearStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean containsKey(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextMap.containsKey
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.util.Map getContext() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextMap.getCopy
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map getImmutableContext() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextMap.getImmutableMapOrNull
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextMap, org.apache.logging.log4j.ThreadContext.EMPTY_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.spi.ReadOnlyThreadContextMap getThreadContextMap() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.readOnlyContextMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isEmpty() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextMap.isEmpty
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void clearStack() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextStack.clear
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.ThreadContext$ContextStack cloneStack() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextStack.copy
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.ThreadContext$ContextStack getImmutableStack() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextStack.getImmutableStackOrNull
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextStack, org.apache.logging.log4j.ThreadContext.EMPTY_STACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setStack(java.util.Collection arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Collection.isEmpty, org.apache.logging.log4j.spi.ThreadContextStack.clear, org.apache.logging.log4j.spi.ThreadContextStack.addAll
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.useStack, org.apache.logging.log4j.ThreadContext.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int getDepth() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextStack.getDepth
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String pop() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextStack.pop
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String peek() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextStack.peek
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void push(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextStack.push
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void push(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.message.ParameterizedMessage.format, org.apache.logging.log4j.spi.ThreadContextStack.push
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void removeStack() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextStack.clear
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void trim(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.spi.ThreadContextStack.trim
        // Доступ к полям: org.apache.logging.log4j.ThreadContext.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
