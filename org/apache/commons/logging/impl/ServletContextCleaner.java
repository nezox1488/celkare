package org.apache.commons.logging.impl;

// Декомпилировано с демаппингом из: org/apache/commons/logging/impl/ServletContextCleaner.class
// Версия Java: 196653
// Обфусцированные имена заменены на читаемые

public class ServletContextCleaner implements javax.servlet.ServletContextListener {

    // ========== ПОЛЯ ==========
    private static final java.lang.Class[] RELEASE_SIGNATURE;
    static java.lang.Class class$java$lang$ClassLoader;

    // ========== МЕТОДЫ ==========

    public ServletContextCleaner() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void contextDestroyed(javax.servlet.ServletContextEvent arg0) {
        // Байткод инструкций: 69
        // Строковые константы: "org.apache.commons.logging.Log...", "release", "LogFactory instance found whic..." и еще 2
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getContextClassLoader, java.lang.ClassLoader.loadClass, java.lang.Class.getMethod, java.lang.reflect.Method.invoke и другие...
        // Доступ к полям: org.apache.commons.logging.impl.ServletContextCleaner.RELEASE_SIGNATURE, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void contextInitialized(javax.servlet.ServletContextEvent arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Class class$(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.forName, java.lang.Throwable.getMessage, java.lang.NoClassDefFoundError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
