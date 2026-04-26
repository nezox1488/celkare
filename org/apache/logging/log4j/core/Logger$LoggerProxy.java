package org.apache.logging.log4j.core;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/Logger$LoggerProxy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Logger$LoggerProxy implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private final java.lang.String name;
    private final org.apache.logging.log4j.message.MessageFactory messageFactory;

    // ========== МЕТОДЫ ==========

    public Logger$LoggerProxy(java.lang.String arg0, org.apache.logging.log4j.message.MessageFactory arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.Logger$LoggerProxy.name, org.apache.logging.log4j.core.Logger$LoggerProxy.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object readResolve() throws java.io.ObjectStreamException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.getContext, org.apache.logging.log4j.core.Logger.<init>
        // Доступ к полям: org.apache.logging.log4j.core.Logger$LoggerProxy.name, org.apache.logging.log4j.core.Logger$LoggerProxy.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
