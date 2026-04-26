package org.apache.logging.log4j.core.jmx;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jmx/ContextSelectorAdmin.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ContextSelectorAdmin implements org.apache.logging.log4j.core.jmx.ContextSelectorAdminMBean {

    // ========== ПОЛЯ ==========
    private final javax.management.ObjectName objectName;
    private final org.apache.logging.log4j.core.selector.ContextSelector selector;

    // ========== МЕТОДЫ ==========

    public ContextSelectorAdmin(java.lang.String arg0, org.apache.logging.log4j.core.selector.ContextSelector arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "ContextSelector", "org.apache.logging.log4j2:type..."
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull, org.apache.logging.log4j.core.jmx.Server.escape, java.lang.String.format, javax.management.ObjectName.<init>
        // Доступ к полям: org.apache.logging.log4j.core.jmx.ContextSelectorAdmin.selector, org.apache.logging.log4j.core.jmx.ContextSelectorAdmin.objectName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.management.ObjectName getObjectName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.jmx.ContextSelectorAdmin.objectName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getImplementationClassName() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getName
        // Доступ к полям: org.apache.logging.log4j.core.jmx.ContextSelectorAdmin.selector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
