package org.apache.logging.log4j.core.appender.mom;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/mom/JmsManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class JmsManager extends org.apache.logging.log4j.core.appender.AbstractManager {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final org.apache.logging.log4j.core.appender.mom.JmsManager$JmsManagerFactory FACTORY;
    private final org.apache.logging.log4j.core.net.JndiManager jndiManager;
    private final javax.jms.Connection connection;
    private final javax.jms.Session session;
    private final javax.jms.Destination destination;

    // ========== МЕТОДЫ ==========

    private JmsManager(java.lang.String arg0, org.apache.logging.log4j.core.net.JndiManager arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5) throws javax.naming.NamingException, javax.jms.JMSException {
        // Байткод инструкций: 48
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractManager.<init>, org.apache.logging.log4j.core.net.JndiManager.lookup, javax.jms.ConnectionFactory.createConnection, javax.jms.Connection.createSession, javax.jms.Connection.start
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.JmsManager.jndiManager, org.apache.logging.log4j.core.appender.mom.JmsManager.connection, org.apache.logging.log4j.core.appender.mom.JmsManager.session, org.apache.logging.log4j.core.appender.mom.JmsManager.destination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.mom.JmsManager getJmsManager(java.lang.String arg0, org.apache.logging.log4j.core.net.JndiManager arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.core.appender.mom.JmsManager$JmsConfiguration.<init>, org.apache.logging.log4j.core.appender.mom.JmsManager.getManager
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.JmsManager.FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.jms.MessageConsumer createMessageConsumer() throws javax.jms.JMSException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.jms.Session.createConsumer
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.JmsManager.session, org.apache.logging.log4j.core.appender.mom.JmsManager.destination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.jms.MessageProducer createMessageProducer() throws javax.jms.JMSException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.jms.Session.createProducer
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.JmsManager.session, org.apache.logging.log4j.core.appender.mom.JmsManager.destination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.jms.Message createMessage(java.io.Serializable arg0) throws javax.jms.JMSException {
        // Байткод инструкций: 15
        // Вызовы методов: javax.jms.Session.createTextMessage, javax.jms.Session.createObjectMessage
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.JmsManager.session
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean releaseSub(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: javax.jms.Session.close, javax.jms.Connection.close, org.apache.logging.log4j.core.net.JndiManager.stop
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.JmsManager.session, org.apache.logging.log4j.core.appender.mom.JmsManager.connection, org.apache.logging.log4j.core.appender.mom.JmsManager.jndiManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    JmsManager(java.lang.String arg0, org.apache.logging.log4j.core.net.JndiManager arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5, org.apache.logging.log4j.core.appender.mom.JmsManager$1 arg6) throws javax.naming.NamingException, javax.jms.JMSException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.appender.mom.JmsManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static org.apache.logging.log4j.Logger access$800() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.JmsManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
