package org.apache.logging.log4j.core.appender.db.jpa;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/db/jpa/JpaDatabaseManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class JpaDatabaseManager extends org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager$JPADatabaseManagerFactory FACTORY;
    private final java.lang.String entityClassName;
    private final java.lang.reflect.Constructor entityConstructor;
    private final java.lang.String persistenceUnitName;
    private javax.persistence.EntityManagerFactory entityManagerFactory;
    private javax.persistence.EntityManager entityManager;
    private javax.persistence.EntityTransaction transaction;

    // ========== МЕТОДЫ ==========

    private JpaDatabaseManager(java.lang.String arg0, int arg1, java.lang.Class arg2, java.lang.reflect.Constructor arg3, java.lang.String arg4) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.<init>, java.lang.Class.getName
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.entityClassName, org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.entityConstructor, org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.persistenceUnitName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void startupInternal() {
        // Байткод инструкций: 6
        // Вызовы методов: javax.persistence.Persistence.createEntityManagerFactory
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.persistenceUnitName, org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.entityManagerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean shutdownInternal() {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.commitAndClose, javax.persistence.EntityManagerFactory.isOpen, javax.persistence.EntityManagerFactory.close
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.entityManager, org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.transaction, org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.entityManagerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void connectAndStart() {
        // Байткод инструкций: 26
        // Строковые константы: "Cannot write logging event or ..."
        // Вызовы методов: javax.persistence.EntityManagerFactory.createEntityManager, javax.persistence.EntityManager.getTransaction, javax.persistence.EntityTransaction.begin, org.apache.logging.log4j.core.appender.AppenderLoggingException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.entityManagerFactory, org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.entityManager, org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.transaction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeInternal(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 89
        // Строковые константы: "Cannot write logging event; JP...", "Failed to instantiate entity c...", "]." и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.isRunning, org.apache.logging.log4j.core.appender.AppenderLoggingException.<init>, java.lang.reflect.Constructor.newInstance, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.entityManagerFactory, org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.entityManager, org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.transaction, org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.entityConstructor, org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.entityClassName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean commitAndClose() {
        // Байткод инструкций: 160
        // Строковые константы: "Failed to close entity manager...", "Failed to close entity manager...", "Failed to close entity manager..."
        // Вызовы методов: javax.persistence.EntityTransaction.isActive, javax.persistence.EntityTransaction.commit, javax.persistence.EntityManager.isOpen, javax.persistence.EntityManager.close, org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.logWarn и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.transaction, org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.entityManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager getJPADatabaseManager(java.lang.String arg0, int arg1, java.lang.Class arg2, java.lang.reflect.Constructor arg3, java.lang.String arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager$FactoryData.<init>, org.apache.logging.log4j.core.appender.db.AbstractDatabaseManager.getManager
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    JpaDatabaseManager(java.lang.String arg0, int arg1, java.lang.Class arg2, java.lang.reflect.Constructor arg3, java.lang.String arg4, org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager$1 arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.JpaDatabaseManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
