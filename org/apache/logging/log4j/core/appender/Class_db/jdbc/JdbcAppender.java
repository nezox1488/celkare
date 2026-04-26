package org.apache.logging.log4j.core.appender.db.jdbc;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/db/jdbc/JdbcAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class JdbcAppender extends org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender {

    // ========== ПОЛЯ ==========
    private final java.lang.String description;

    // ========== МЕТОДЫ ==========

    private JdbcAppender(java.lang.String arg0, org.apache.logging.log4j.core.Filter arg1, boolean arg2, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager arg3) {
        // Байткод инструкций: 23
        // Строковые константы: "{ manager=", " }"
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.AbstractDatabaseAppender.<init>, java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.appender.db.jdbc.JdbcAppender.getName, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.db.jdbc.JdbcAppender.getManager
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.JdbcAppender.description
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.JdbcAppender.description
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.db.jdbc.JdbcAppender createAppender(java.lang.String arg0, java.lang.String arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.appender.db.jdbc.ConnectionSource arg3, java.lang.String arg4, java.lang.String arg5, org.apache.logging.log4j.core.appender.db.jdbc.ColumnConfig[] arg6) {
        // Байткод инструкций: 44
        // Строковые константы: "Name cannot be empty", "ConnectionSource cannot be nul...", "Table name cannot be empty" и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.util.Assert.requireNonEmpty, java.util.Objects.requireNonNull, org.apache.logging.log4j.core.appender.AbstractAppender.parseInt, org.apache.logging.log4j.core.util.Booleans.parseBoolean, org.apache.logging.log4j.core.appender.db.jdbc.JdbcAppender.newBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.db.jdbc.JdbcAppender$Builder newBuilder() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jdbc.JdbcAppender$Builder.<init>, org.apache.logging.log4j.core.appender.db.jdbc.JdbcAppender$Builder.asBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jdbc.JdbcAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    JdbcAppender(java.lang.String arg0, org.apache.logging.log4j.core.Filter arg1, boolean arg2, org.apache.logging.log4j.core.appender.db.jdbc.JdbcDatabaseManager arg3, org.apache.logging.log4j.core.appender.db.jdbc.JdbcAppender$1 arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jdbc.JdbcAppender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
