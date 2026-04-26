package org.apache.logging.log4j.core.appender.db.jdbc;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/db/jdbc/DataSourceConnectionSource.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class DataSourceConnectionSource implements org.apache.logging.log4j.core.appender.db.jdbc.ConnectionSource {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final javax.sql.DataSource dataSource;
    private final java.lang.String description;

    // ========== МЕТОДЫ ==========

    private DataSourceConnectionSource(java.lang.String arg0, javax.sql.DataSource arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "dataSource{ name=", ", value=", " }"
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.DataSourceConnectionSource.dataSource, org.apache.logging.log4j.core.appender.db.jdbc.DataSourceConnectionSource.description
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.sql.Connection getConnection() throws java.sql.SQLException {
        // Байткод инструкций: 4
        // Вызовы методов: javax.sql.DataSource.getConnection
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.DataSourceConnectionSource.dataSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.DataSourceConnectionSource.description
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.db.jdbc.DataSourceConnectionSource createConnectionSource(java.lang.String arg0) {
        // Байткод инструкций: 52
        // Строковые константы: "No JNDI name provided.", "No data source found with JNDI...", "]."
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty, org.apache.logging.log4j.Logger.error, javax.naming.InitialContext.<init>, javax.naming.InitialContext.lookup, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.DataSourceConnectionSource.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
