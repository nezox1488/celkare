package org.apache.logging.log4j.core.appender.db.jdbc;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/db/jdbc/ConnectionSource.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ConnectionSource {

    // ========== МЕТОДЫ ==========

    public abstract java.sql.Connection getConnection() throws java.sql.SQLException;

    public abstract java.lang.String toString();

}
