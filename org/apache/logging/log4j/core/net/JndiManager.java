package org.apache.logging.log4j.core.net;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/JndiManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class JndiManager extends org.apache.logging.log4j.core.appender.AbstractManager {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.core.net.JndiManager$JndiManagerFactory FACTORY;
    private final javax.naming.Context context;

    // ========== МЕТОДЫ ==========

    private JndiManager(java.lang.String arg0, javax.naming.Context arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractManager.<init>
        // Доступ к полям: org.apache.logging.log4j.core.net.JndiManager.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.net.JndiManager getDefaultManager() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Class.getName, org.apache.logging.log4j.core.net.JndiManager.getManager
        // Доступ к полям: org.apache.logging.log4j.core.net.JndiManager.FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.net.JndiManager getDefaultManager(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.net.JndiManager.getManager
        // Доступ к полям: org.apache.logging.log4j.core.net.JndiManager.FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.net.JndiManager getJndiManager(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.util.Properties arg5) {
        // Байткод инструкций: 86
        // Строковые константы: "java.naming.factory.initial", "java.naming.provider.url", "The JNDI InitialContextFactory..." и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Class.getName, java.lang.StringBuilder.append, java.lang.Object.hashCode, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.JndiManager.FACTORY, org.apache.logging.log4j.core.net.JndiManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean releaseSub(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.JndiCloser.closeSilently
        // Доступ к полям: org.apache.logging.log4j.core.net.JndiManager.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object lookup(java.lang.String arg0) throws javax.naming.NamingException {
        // Байткод инструкций: 5
        // Вызовы методов: javax.naming.Context.lookup
        // Доступ к полям: org.apache.logging.log4j.core.net.JndiManager.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    JndiManager(java.lang.String arg0, javax.naming.Context arg1, org.apache.logging.log4j.core.net.JndiManager$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.net.JndiManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static org.apache.logging.log4j.Logger access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.net.JndiManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
