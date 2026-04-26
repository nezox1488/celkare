package org.apache.logging.log4j.core.impl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/impl/ContextDataFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ContextDataFactory {

    // ========== ПОЛЯ ==========
    private static final java.lang.invoke.MethodHandles$Lookup LOOKUP;
    private static final java.lang.String CLASS_NAME;
    private static final java.lang.Class CACHED_CLASS;
    private static final java.lang.invoke.MethodHandle DEFAULT_CONSTRUCTOR;
    private static final java.lang.invoke.MethodHandle INITIAL_CAPACITY_CONSTRUCTOR;
    private static final org.apache.logging.log4j.util.StringMap EMPTY_STRING_MAP;

    // ========== МЕТОДЫ ==========

    public ContextDataFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Class createCachedClass(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.loadClass, java.lang.Class.asSubclass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.invoke.MethodHandle createDefaultConstructor(java.lang.Class arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.invoke.MethodType.methodType, java.lang.invoke.MethodHandles$Lookup.findConstructor
        // Доступ к полям: org.apache.logging.log4j.core.impl.ContextDataFactory.LOOKUP, java.lang.Void.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.invoke.MethodHandle createInitialCapacityConstructor(java.lang.Class arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.invoke.MethodType.methodType, java.lang.invoke.MethodHandles$Lookup.findConstructor
        // Доступ к полям: org.apache.logging.log4j.core.impl.ContextDataFactory.LOOKUP, java.lang.Void.TYPE, java.lang.Integer.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.util.StringMap createContextData() {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.util.SortedArrayStringMap.<init>, java.lang.invoke.MethodHandle.invoke
        // Доступ к полям: org.apache.logging.log4j.core.impl.ContextDataFactory.DEFAULT_CONSTRUCTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.util.StringMap createContextData(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.util.SortedArrayStringMap.<init>, java.lang.invoke.MethodHandle.invoke
        // Доступ к полям: org.apache.logging.log4j.core.impl.ContextDataFactory.INITIAL_CAPACITY_CONSTRUCTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.util.StringMap emptyFrozenContextData() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.impl.ContextDataFactory.EMPTY_STRING_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
