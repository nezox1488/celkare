package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/LoggerRegistry$ConcurrentMapFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LoggerRegistry$ConcurrentMapFactory implements org.apache.logging.log4j.spi.LoggerRegistry$MapFactory {

    // ========== МЕТОДЫ ==========

    public LoggerRegistry$ConcurrentMapFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map createInnerMap() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map createOuterMap() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putIfAbsent(java.util.Map arg0, java.lang.String arg1, org.apache.logging.log4j.spi.ExtendedLogger arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.ConcurrentMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
