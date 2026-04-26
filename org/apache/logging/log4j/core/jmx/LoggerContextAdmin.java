package org.apache.logging.log4j.core.jmx;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jmx/LoggerContextAdmin.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LoggerContextAdmin extends javax.management.NotificationBroadcasterSupport implements org.apache.logging.log4j.core.jmx.LoggerContextAdminMBean, java.beans.PropertyChangeListener {

    // ========== ПОЛЯ ==========
    private static final int PAGE = 4096;
    private static final int TEXT_BUFFER = 65536;
    private static final int BUFFER_SIZE = 2048;
    private static final org.apache.logging.log4j.status.StatusLogger LOGGER;
    private final java.util.concurrent.atomic.AtomicLong sequenceNo;
    private final javax.management.ObjectName objectName;
    private final org.apache.logging.log4j.core.LoggerContext loggerContext;

    // ========== МЕТОДЫ ==========

    public LoggerContextAdmin(org.apache.logging.log4j.core.LoggerContext arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 54
        // Строковые константы: "loggerContext", "org.apache.logging.log4j2:type..."
        // Вызовы методов: org.apache.logging.log4j.core.jmx.LoggerContextAdmin.createNotificationInfo, javax.management.NotificationBroadcasterSupport.<init>, java.util.concurrent.atomic.AtomicLong.<init>, java.util.Objects.requireNonNull, org.apache.logging.log4j.core.LoggerContext.getName и другие...
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerContextAdmin.sequenceNo, org.apache.logging.log4j.core.jmx.LoggerContextAdmin.loggerContext, org.apache.logging.log4j.core.jmx.LoggerContextAdmin.objectName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static javax.management.MBeanNotificationInfo createNotificationInfo() {
        // Байткод инструкций: 19
        // Строковые константы: "com.apache.logging.log4j.core....", "Configuration reconfigured", "Configuration reconfigured"
        // Вызовы методов: java.lang.Class.getName, javax.management.MBeanNotificationInfo.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getStatus() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.getState, org.apache.logging.log4j.core.LifeCycle$State.toString
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerContextAdmin.loggerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.getName
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerContextAdmin.loggerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.config.Configuration getConfig() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.getConfiguration
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerContextAdmin.loggerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getConfigLocationUri() {
        // Байткод инструкций: 24
        // Строковые константы: ""
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.getConfigLocation, java.lang.String.valueOf, org.apache.logging.log4j.core.jmx.LoggerContextAdmin.getConfigName, java.io.File.<init>, java.io.File.toURI
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerContextAdmin.loggerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setConfigLocationUri(java.lang.String arg0) throws java.net.URISyntaxException, java.io.IOException {
        // Байткод инструкций: 82
        // Строковые константы: "Missing configuration location", "---------", "Remote request to reconfigure ..." и еще 3
        // Вызовы методов: java.lang.String.isEmpty, java.lang.IllegalArgumentException.<init>, org.apache.logging.log4j.status.StatusLogger.debug, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerContextAdmin.LOGGER, org.apache.logging.log4j.core.jmx.LoggerContextAdmin.loggerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void propertyChange(java.beans.PropertyChangeEvent arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "config", "com.apache.logging.log4j.core...."
        // Вызовы методов: java.beans.PropertyChangeEvent.getPropertyName, java.lang.String.equals, org.apache.logging.log4j.core.jmx.LoggerContextAdmin.getObjectName, org.apache.logging.log4j.core.jmx.LoggerContextAdmin.nextSeqNo, org.apache.logging.log4j.core.jmx.LoggerContextAdmin.now
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getConfigText() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.charset.Charset.name, org.apache.logging.log4j.core.jmx.LoggerContextAdmin.getConfigText
        // Доступ к полям: java.nio.charset.StandardCharsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getConfigText(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.getConfiguration, org.apache.logging.log4j.core.config.Configuration.getConfigurationSource, org.apache.logging.log4j.core.config.ConfigurationSource.resetInputStream, java.nio.charset.Charset.forName, org.apache.logging.log4j.core.config.ConfigurationSource.getInputStream
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerContextAdmin.loggerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String readContents(java.io.InputStream arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 57
        // Числовые константы: 65536
        // Вызовы методов: java.io.InputStreamReader.<init>, java.lang.StringBuilder.<init>, java.io.Reader.read, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setConfigText(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 50
        // Строковые константы: "---------", "Remote request to reconfigure ...", "Completed remote request to re..." и еще 3
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.debug, java.lang.String.getBytes, java.io.ByteArrayInputStream.<init>, org.apache.logging.log4j.core.config.ConfigurationSource.<init>, org.apache.logging.log4j.core.config.ConfigurationFactory.getInstance
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerContextAdmin.LOGGER, org.apache.logging.log4j.core.jmx.LoggerContextAdmin.loggerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getConfigName() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.jmx.LoggerContextAdmin.getConfig, org.apache.logging.log4j.core.config.Configuration.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getConfigClassName() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.jmx.LoggerContextAdmin.getConfig, java.lang.Object.getClass, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getConfigFilter() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.jmx.LoggerContextAdmin.getConfig, org.apache.logging.log4j.core.config.Configuration.getFilter, java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getConfigProperties() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.jmx.LoggerContextAdmin.getConfig, org.apache.logging.log4j.core.config.Configuration.getProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.management.ObjectName getObjectName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerContextAdmin.objectName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long nextSeqNo() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.getAndIncrement
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerContextAdmin.sequenceNo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long now() {
        // Байткод инструкций: 2
        // Вызовы методов: java.lang.System.currentTimeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
