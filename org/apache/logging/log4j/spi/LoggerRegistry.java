package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/LoggerRegistry.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LoggerRegistry {

    // ========== ПОЛЯ ==========
    private static final java.lang.String DEFAULT_FACTORY_KEY;
    private final org.apache.logging.log4j.spi.LoggerRegistry$MapFactory factory;
    private final java.util.Map map;

    // ========== МЕТОДЫ ==========

    public LoggerRegistry() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerRegistry$ConcurrentMapFactory.<init>, org.apache.logging.log4j.spi.LoggerRegistry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LoggerRegistry(org.apache.logging.log4j.spi.LoggerRegistry$MapFactory arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "factory"
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull, org.apache.logging.log4j.spi.LoggerRegistry$MapFactory.createOuterMap
        // Доступ к полям: org.apache.logging.log4j.spi.LoggerRegistry.factory, org.apache.logging.log4j.spi.LoggerRegistry.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String factoryClassKey(java.lang.Class arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Class.getName
        // Доступ к полям: org.apache.logging.log4j.spi.LoggerRegistry.DEFAULT_FACTORY_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String factoryKey(org.apache.logging.log4j.message.MessageFactory arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getName
        // Доступ к полям: org.apache.logging.log4j.spi.LoggerRegistry.DEFAULT_FACTORY_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.spi.ExtendedLogger getLogger(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerRegistry.getOrCreateInnerMap, java.util.Map.get
        // Доступ к полям: org.apache.logging.log4j.spi.LoggerRegistry.DEFAULT_FACTORY_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.spi.ExtendedLogger getLogger(java.lang.String arg0, org.apache.logging.log4j.message.MessageFactory arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerRegistry.factoryKey, org.apache.logging.log4j.spi.LoggerRegistry.getOrCreateInnerMap, java.util.Map.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getLoggers() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.ArrayList.<init>, org.apache.logging.log4j.spi.LoggerRegistry.getLoggers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getLoggers(java.util.Collection arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Collection.addAll
        // Доступ к полям: org.apache.logging.log4j.spi.LoggerRegistry.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map getOrCreateInnerMap(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Map.get, org.apache.logging.log4j.spi.LoggerRegistry$MapFactory.createInnerMap, java.util.Map.put
        // Доступ к полям: org.apache.logging.log4j.spi.LoggerRegistry.map, org.apache.logging.log4j.spi.LoggerRegistry.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasLogger(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerRegistry.getOrCreateInnerMap, java.util.Map.containsKey
        // Доступ к полям: org.apache.logging.log4j.spi.LoggerRegistry.DEFAULT_FACTORY_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasLogger(java.lang.String arg0, org.apache.logging.log4j.message.MessageFactory arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerRegistry.factoryKey, org.apache.logging.log4j.spi.LoggerRegistry.getOrCreateInnerMap, java.util.Map.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasLogger(java.lang.String arg0, java.lang.Class arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerRegistry.factoryClassKey, org.apache.logging.log4j.spi.LoggerRegistry.getOrCreateInnerMap, java.util.Map.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putIfAbsent(java.lang.String arg0, org.apache.logging.log4j.message.MessageFactory arg1, org.apache.logging.log4j.spi.ExtendedLogger arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerRegistry.factoryKey, org.apache.logging.log4j.spi.LoggerRegistry.getOrCreateInnerMap, org.apache.logging.log4j.spi.LoggerRegistry$MapFactory.putIfAbsent
        // Доступ к полям: org.apache.logging.log4j.spi.LoggerRegistry.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
