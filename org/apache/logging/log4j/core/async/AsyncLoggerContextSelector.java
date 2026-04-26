package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/AsyncLoggerContextSelector.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AsyncLoggerContextSelector extends org.apache.logging.log4j.core.selector.ClassLoaderContextSelector {

    // ========== МЕТОДЫ ==========

    public AsyncLoggerContextSelector() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.selector.ClassLoaderContextSelector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isSelected() {
        // Байткод инструкций: 7
        // Строковые константы: "Log4jContextSelector"
        // Вызовы методов: java.lang.Class.getName, org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected org.apache.logging.log4j.core.LoggerContext createContext(java.lang.String arg0, java.net.URI arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String toContextMapKey(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "AsyncContext@"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.System.identityHashCode, java.lang.Integer.toHexString, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String defaultContextName() {
        // Байткод инструкций: 10
        // Строковые константы: "DefaultAsyncContext@"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Thread.currentThread, java.lang.Thread.getName, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
