package org.apache.logging.log4j.core.appender.db.jdbc;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/db/jdbc/FactoryMethodConnectionSource.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class FactoryMethodConnectionSource implements org.apache.logging.log4j.core.appender.db.jdbc.ConnectionSource {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final javax.sql.DataSource dataSource;
    private final java.lang.String description;

    // ========== МЕТОДЫ ==========

    private FactoryMethodConnectionSource(javax.sql.DataSource arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 26
        // Строковые константы: "factory{ public static ", "() }"
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.FactoryMethodConnectionSource.dataSource, org.apache.logging.log4j.core.appender.db.jdbc.FactoryMethodConnectionSource.description
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.sql.Connection getConnection() throws java.sql.SQLException {
        // Байткод инструкций: 4
        // Вызовы методов: javax.sql.DataSource.getConnection
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.FactoryMethodConnectionSource.dataSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.FactoryMethodConnectionSource.description
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.db.jdbc.FactoryMethodConnectionSource createConnectionSource(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 104
        // Строковые константы: "No class name or method name s...", "[", "Method [{}.{}()] returns unsup..."
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.util.LoaderUtil.loadClass, java.lang.Class.getMethod, java.lang.Exception.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.FactoryMethodConnectionSource.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
