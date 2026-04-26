package org.apache.logging.log4j.core.appender.mom;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/mom/JmsAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class JmsAppender extends org.apache.logging.log4j.core.appender.AbstractAppender {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.appender.mom.JmsManager manager;
    private final javax.jms.MessageProducer producer;

    // ========== МЕТОДЫ ==========

    protected JmsAppender(java.lang.String arg0, org.apache.logging.log4j.core.Filter arg1, org.apache.logging.log4j.core.Layout arg2, boolean arg3, org.apache.logging.log4j.core.appender.mom.JmsManager arg4) throws javax.jms.JMSException {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender.<init>, org.apache.logging.log4j.core.appender.mom.JmsManager.createMessageProducer
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.JmsAppender.manager, org.apache.logging.log4j.core.appender.mom.JmsAppender.producer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.core.appender.mom.JmsAppender.getLayout, org.apache.logging.log4j.core.Layout.toSerializable, org.apache.logging.log4j.core.appender.mom.JmsManager.createMessage, org.apache.logging.log4j.core.LogEvent.getTimeMillis, javax.jms.Message.setJMSTimestamp
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.JmsAppender.manager, org.apache.logging.log4j.core.appender.mom.JmsAppender.producer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.appender.mom.JmsAppender.setStopping, org.apache.logging.log4j.core.appender.AbstractAppender.stop, org.apache.logging.log4j.core.appender.mom.JmsManager.stop, org.apache.logging.log4j.core.appender.mom.JmsAppender.setStopped
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.JmsAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.logging.log4j.core.appender.mom.JmsAppender$Builder newBuilder() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.mom.JmsAppender$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.JmsAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
