package org.apache.logging.log4j.core.jmx;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jmx/StatusLoggerAdmin.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class StatusLoggerAdmin extends javax.management.NotificationBroadcasterSupport implements org.apache.logging.log4j.status.StatusListener, org.apache.logging.log4j.core.jmx.StatusLoggerAdminMBean {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.atomic.AtomicLong sequenceNo;
    private final javax.management.ObjectName objectName;
    private final java.lang.String contextName;
    private org.apache.logging.log4j.Level level;

    // ========== МЕТОДЫ ==========

    public StatusLoggerAdmin(java.lang.String arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 54
        // Строковые константы: "org.apache.logging.log4j2:type..."
        // Вызовы методов: org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.createNotificationInfo, javax.management.NotificationBroadcasterSupport.<init>, java.util.concurrent.atomic.AtomicLong.<init>, org.apache.logging.log4j.core.jmx.Server.escape, java.lang.String.format и другие...
        // Доступ к полям: org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.sequenceNo, org.apache.logging.log4j.Level.WARN, org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.level, org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.contextName, org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.objectName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void removeListeners(java.lang.String arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.getLogger, org.apache.logging.log4j.status.StatusLogger.getListeners, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.contextName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static javax.management.MBeanNotificationInfo createNotificationInfo() {
        // Байткод инструкций: 23
        // Строковые константы: "com.apache.logging.log4j.core....", "com.apache.logging.log4j.core....", "StatusLogger has logged an eve..." и еще 1
        // Вызовы методов: java.lang.Class.getName, javax.management.MBeanNotificationInfo.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getStatusDataHistory() {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.getStatusData, java.util.List.size, java.util.List.get, org.apache.logging.log4j.status.StatusData.getFormattedStatus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getStatusData() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.getLogger, org.apache.logging.log4j.status.StatusLogger.getStatusData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLevel() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.Level.name
        // Доступ к полям: org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.Level getStatusLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLevel(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.Level.toLevel
        // Доступ к полям: org.apache.logging.log4j.Level.ERROR, org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getContextName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.contextName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void log(org.apache.logging.log4j.status.StatusData arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "com.apache.logging.log4j.core....", "com.apache.logging.log4j.core...."
        // Вызовы методов: org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.getObjectName, org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.nextSeqNo, org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.nowMillis, org.apache.logging.log4j.status.StatusData.getFormattedStatus, javax.management.Notification.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.management.ObjectName getObjectName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.objectName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long nextSeqNo() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.getAndIncrement
        // Доступ к полям: org.apache.logging.log4j.core.jmx.StatusLoggerAdmin.sequenceNo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long nowMillis() {
        // Байткод инструкций: 2
        // Вызовы методов: java.lang.System.currentTimeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
