package org.apache.logging.log4j.core.appender.db.jdbc;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/db/jdbc/JdbcDatabaseManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class JdbcDatabaseManager extends org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager$JdbcDatabaseManagerFactory INSTANCE;
    private final java.util.List columnMappings;
    private final java.util.List columnConfigs;
    private final org.apache.logging.log4j.core.appender.db.jdbc.ConnectionSource connectionSource;
    private final java.lang.String sqlStatement;
    private java.sql.Connection connection;
    private java.sql.PreparedStatement statement;
    private boolean isBatchSupported;

    // ========== МЕТОДЫ ==========

    private JdbcDatabaseManager(java.lang.String arg0, int arg1, org.apache.logging.log4j.core.appender.db.jdbc.ConnectionSource arg2, java.lang.String arg3, java.util.List arg4, java.util.List arg5) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.connectionSource, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.sqlStatement, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.columnConfigs, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.columnMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void startupInternal() throws java.lang.Exception {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jdbc.ConnectionSource.getConnection, java.sql.Connection.getMetaData, java.sql.DatabaseMetaData.supportsBatchUpdates, org.apache.logging.log4j.core.util.Closer.closeSilently
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.connectionSource, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.connection, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.isBatchSupported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean shutdownInternal() {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.commitAndClose
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.connection, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.statement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void connectAndStart() {
        // Байткод инструкций: 29
        // Строковые константы: "Cannot write logging event or ..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jdbc.ConnectionSource.getConnection, java.sql.Connection.setAutoCommit, java.sql.Connection.prepareStatement, org.apache.logging.log4j.core.appender.AppenderLoggingException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.connectionSource, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.connection, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.sqlStatement, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.statement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeInternal(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 296
        // Строковые константы: "Cannot write logging event; JD...", "No records inserted in databas...", "Failed to insert record for lo..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.isRunning, java.sql.Connection.isClosed, java.sql.PreparedStatement.isClosed, org.apache.logging.log4j.core.appender.AppenderLoggingException.<init>, java.util.List.iterator и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.connection, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.statement, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.columnMappings, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.columnConfigs, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.isBatchSupported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean commitAndClose() {
        // Байткод инструкций: 159
        // Строковые константы: "Failed to close SQL statement ...", "Failed to close database conne...", "Failed to commit transaction l..." и еще 2
        // Вызовы методов: java.sql.Connection.isClosed, java.sql.PreparedStatement.executeBatch, java.sql.Connection.commit, org.apache.logging.log4j.core.util.Closer.close, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.logWarn и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.connection, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.isBatchSupported, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.statement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager getJDBCDatabaseManager(java.lang.String arg0, int arg1, org.apache.logging.log4j.core.appender.db.jdbc.ConnectionSource arg2, java.lang.String arg3, org.apache.logging.log4j.core.appender.db.jdbc.ColumnConfig[] arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager$FactoryData.<init>, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.getFactory, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.getManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager getManager(java.lang.String arg0, int arg1, org.apache.logging.log4j.core.appender.db.jdbc.ConnectionSource arg2, java.lang.String arg3, org.apache.logging.log4j.core.appender.db.jdbc.ColumnConfig[] arg4, org.apache.logging.log4j.core.appender.db.ColumnMapping[] arg5) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager$FactoryData.<init>, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.getFactory, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.getManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager$JdbcDatabaseManagerFactory getFactory() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    JdbcDatabaseManager(java.lang.String arg0, int arg1, org.apache.logging.log4j.core.appender.db.jdbc.ConnectionSource arg2, java.lang.String arg3, java.util.List arg4, java.util.List arg5, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager$1 arg6) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
