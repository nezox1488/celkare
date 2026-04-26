package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/AbstractLogger.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractLogger implements org.apache.logging.log4j.spi.ExtendedLogger, java.io.Serializable {

    // ========== ПОЛЯ ==========
    public static final org.apache.logging.log4j.Marker FLOW_MARKER;
    public static final org.apache.logging.log4j.Marker ENTRY_MARKER;
    public static final org.apache.logging.log4j.Marker EXIT_MARKER;
    public static final org.apache.logging.log4j.Marker EXCEPTION_MARKER;
    public static final org.apache.logging.log4j.Marker THROWING_MARKER;
    public static final org.apache.logging.log4j.Marker CATCHING_MARKER;
    public static final java.lang.Class DEFAULT_MESSAGE_FACTORY_CLASS;
    public static final java.lang.Class DEFAULT_FLOW_MESSAGE_FACTORY_CLASS;
    private static final long serialVersionUID = 2;
    private static final java.lang.String FQCN;
    private static final java.lang.String THROWING = "Throwing";
    private static final java.lang.String CATCHING = "Catching";
    protected final java.lang.String name;
    private final org.apache.logging.log4j.message.MessageFactory2 messageFactory;
    private final org.apache.logging.log4j.message.FlowMessageFactory flowMessageFactory;

    // ========== МЕТОДЫ ==========

    public AbstractLogger() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, java.lang.Class.getName, org.apache.logging.log4j.spi.AbstractLogger.createDefaultMessageFactory, org.apache.logging.log4j.spi.AbstractLogger.createDefaultFlowMessageFactory
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.name, org.apache.logging.log4j.spi.AbstractLogger.messageFactory, org.apache.logging.log4j.spi.AbstractLogger.flowMessageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AbstractLogger(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.createDefaultMessageFactory, org.apache.logging.log4j.spi.AbstractLogger.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AbstractLogger(java.lang.String arg0, org.apache.logging.log4j.message.MessageFactory arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.spi.AbstractLogger.createDefaultMessageFactory, org.apache.logging.log4j.spi.AbstractLogger.narrow, org.apache.logging.log4j.spi.AbstractLogger.createDefaultFlowMessageFactory
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.name, org.apache.logging.log4j.spi.AbstractLogger.messageFactory, org.apache.logging.log4j.spi.AbstractLogger.flowMessageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkMessageFactory(org.apache.logging.log4j.spi.ExtendedLogger arg0, org.apache.logging.log4j.message.MessageFactory arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "The Logger {} was created with...", "The Logger {} was created with..."
        // Вызовы методов: org.apache.logging.log4j.spi.ExtendedLogger.getName, org.apache.logging.log4j.spi.ExtendedLogger.getMessageFactory, java.lang.Object.equals, org.apache.logging.log4j.status.StatusLogger.getLogger, org.apache.logging.log4j.status.StatusLogger.warn
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.DEFAULT_MESSAGE_FACTORY_CLASS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void catching(org.apache.logging.log4j.Level arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.catching
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void catching(java.lang.String arg0, org.apache.logging.log4j.Level arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.catchingMsg, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.CATCHING_MARKER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void catching(java.lang.Throwable arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.catchingMsg, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.Level.ERROR, org.apache.logging.log4j.spi.AbstractLogger.CATCHING_MARKER, org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.logging.log4j.message.Message catchingMsg(java.lang.Throwable arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Catching"
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Class createClassForProperty(java.lang.String arg0, java.lang.Class arg1, java.lang.Class arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Class.getName, org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, org.apache.logging.log4j.util.LoaderUtil.loadClass, java.lang.Class.asSubclass
        // Доступ к полям: org.apache.logging.log4j.util.Constants.ENABLE_THREADLOCALS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Class createFlowClassForProperty(java.lang.String arg0, java.lang.Class arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, java.lang.Class.getName, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, org.apache.logging.log4j.util.LoaderUtil.loadClass, java.lang.Class.asSubclass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.message.MessageFactory2 createDefaultMessageFactory() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Class.newInstance, org.apache.logging.log4j.spi.AbstractLogger.narrow, java.lang.IllegalStateException.<init>
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.DEFAULT_MESSAGE_FACTORY_CLASS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.message.MessageFactory2 narrow(org.apache.logging.log4j.message.MessageFactory arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.spi.MessageFactory2Adapter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.message.FlowMessageFactory createDefaultFlowMessageFactory() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.newInstance, java.lang.IllegalStateException.<init>
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.DEFAULT_FLOW_MESSAGE_FACTORY_CLASS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.message.Message arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.CharSequence arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.CharSequence arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.util.Supplier arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.util.Supplier arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, org.apache.logging.log4j.util.Supplier[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, org.apache.logging.log4j.util.Supplier[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.util.MessageSupplier arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.util.MessageSupplier arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.logging.log4j.message.EntryMessage enter(java.lang.String arg0, java.lang.String arg1, org.apache.logging.log4j.util.Supplier[] arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.entryMsg, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.Level.TRACE, org.apache.logging.log4j.spi.AbstractLogger.ENTRY_MARKER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.message.EntryMessage enter(java.lang.String arg0, java.lang.String arg1, org.apache.logging.log4j.util.MessageSupplier[] arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.entryMsg, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.Level.TRACE, org.apache.logging.log4j.spi.AbstractLogger.ENTRY_MARKER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.message.EntryMessage enter(java.lang.String arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.entryMsg, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.Level.TRACE, org.apache.logging.log4j.spi.AbstractLogger.ENTRY_MARKER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.message.EntryMessage enter(java.lang.String arg0, org.apache.logging.log4j.util.MessageSupplier arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.util.MessageSupplier.get, org.apache.logging.log4j.message.FlowMessageFactory.newEntryMessage, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.Level.TRACE, org.apache.logging.log4j.spi.AbstractLogger.ENTRY_MARKER, org.apache.logging.log4j.spi.AbstractLogger.flowMessageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.message.EntryMessage enter(java.lang.String arg0, org.apache.logging.log4j.message.Message arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.message.FlowMessageFactory.newEntryMessage, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.Level.TRACE, org.apache.logging.log4j.spi.AbstractLogger.ENTRY_MARKER, org.apache.logging.log4j.spi.AbstractLogger.flowMessageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void entry() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.entry
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void entry(java.lang.Object[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.entry
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void entry(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.entryMsg, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.Level.TRACE, org.apache.logging.log4j.spi.AbstractLogger.ENTRY_MARKER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.logging.log4j.message.EntryMessage entryMsg(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 95
        // Строковые константы: "params(", ", "
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty, org.apache.logging.log4j.message.FlowMessageFactory.newEntryMessage, org.apache.logging.log4j.message.SimpleMessage.<init>, org.apache.logging.log4j.message.ParameterizedMessage.<init>, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.flowMessageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.message.EntryMessage entryMsg(java.lang.String arg0, org.apache.logging.log4j.util.MessageSupplier[] arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: org.apache.logging.log4j.util.MessageSupplier.get, org.apache.logging.log4j.message.Message.getFormattedMessage, org.apache.logging.log4j.spi.AbstractLogger.entryMsg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.message.EntryMessage entryMsg(java.lang.String arg0, org.apache.logging.log4j.util.Supplier[] arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: org.apache.logging.log4j.util.Supplier.get, org.apache.logging.log4j.message.Message.getFormattedMessage, org.apache.logging.log4j.spi.AbstractLogger.entryMsg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void error(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.message.Message arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.CharSequence arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.CharSequence arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.util.Supplier arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.util.Supplier arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, org.apache.logging.log4j.util.Supplier[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, org.apache.logging.log4j.util.Supplier[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.util.MessageSupplier arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.util.MessageSupplier arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exit() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.exit
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object exit(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.exit
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object exit(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.exitMsg, org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.Level.TRACE, org.apache.logging.log4j.spi.AbstractLogger.EXIT_MARKER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object exit(java.lang.String arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.exitMsg, org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.Level.TRACE, org.apache.logging.log4j.spi.AbstractLogger.EXIT_MARKER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.message.Message exitMsg(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "Exit", "Exit: ", "Exit with(" и еще 1
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.message.Message arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.CharSequence arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.CharSequence arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.util.Supplier arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.util.Supplier arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, org.apache.logging.log4j.util.Supplier[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.String arg0, org.apache.logging.log4j.util.Supplier[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.util.MessageSupplier arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.util.MessageSupplier arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.message.MessageFactory getMessageFactory() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void info(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.message.Message arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.CharSequence arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.CharSequence arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.util.Supplier arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.util.Supplier arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, org.apache.logging.log4j.util.Supplier[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, org.apache.logging.log4j.util.Supplier[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.util.MessageSupplier arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.util.MessageSupplier arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDebugEnabled() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled
        // Доступ к полям: org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDebugEnabled(org.apache.logging.log4j.Marker arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled
        // Доступ к полям: org.apache.logging.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isErrorEnabled() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled
        // Доступ к полям: org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isErrorEnabled(org.apache.logging.log4j.Marker arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled
        // Доступ к полям: org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFatalEnabled() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled
        // Доступ к полям: org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFatalEnabled(org.apache.logging.log4j.Marker arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled
        // Доступ к полям: org.apache.logging.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInfoEnabled() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled
        // Доступ к полям: org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInfoEnabled(org.apache.logging.log4j.Marker arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled
        // Доступ к полям: org.apache.logging.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTraceEnabled() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled
        // Доступ к полям: org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTraceEnabled(org.apache.logging.log4j.Marker arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled
        // Доступ к полям: org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isWarnEnabled() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled
        // Доступ к полям: org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isWarnEnabled(org.apache.logging.log4j.Marker arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled
        // Доступ к полям: org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, org.apache.logging.log4j.message.Message arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, org.apache.logging.log4j.message.Message arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.CharSequence arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.Object arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.message.Message arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.message.Message arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.CharSequence arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.Object arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.util.Supplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.util.Supplier arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, org.apache.logging.log4j.util.Supplier arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, org.apache.logging.log4j.util.Supplier[] arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, org.apache.logging.log4j.util.Supplier arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, org.apache.logging.log4j.util.Supplier[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, org.apache.logging.log4j.util.MessageSupplier arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, org.apache.logging.log4j.util.MessageSupplier arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.util.MessageSupplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.util.MessageSupplier arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.util.MessageSupplier arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.Object arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.CharSequence arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.util.Supplier arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, org.apache.logging.log4j.util.Supplier[] arg4) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object[] arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 30
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12) {
        // Байткод инструкций: 32
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12, java.lang.Object arg13) {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logIfEnabled(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.logMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.CharSequence arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.Object arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.util.MessageSupplier arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.util.LambdaUtil.get, org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.util.Supplier arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.logging.log4j.util.LambdaUtil.getMessage, org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage, org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object[] arg4) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage, org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage, org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage, org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage, org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage, org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage, org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage, org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage, org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage, org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage, org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12, java.lang.Object arg13) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage, org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, org.apache.logging.log4j.util.Supplier[] arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.util.LambdaUtil.getAll, org.apache.logging.log4j.message.MessageFactory2.newMessage, org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void printf(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.message.StringFormattedMessage.<init>, org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void printf(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.message.StringFormattedMessage.<init>, org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void logMessageSafely(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logMessage, org.apache.logging.log4j.message.ReusableMessageFactory.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Throwable throwing(java.lang.Throwable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.throwing
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable throwing(org.apache.logging.log4j.Level arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.throwing
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Throwable throwing(java.lang.String arg0, org.apache.logging.log4j.Level arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.spi.AbstractLogger.throwingMsg, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.THROWING_MARKER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.message.Message throwingMsg(java.lang.Throwable arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Throwing"
        // Вызовы методов: org.apache.logging.log4j.message.MessageFactory2.newMessage
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.messageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void trace(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.message.Message arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.CharSequence arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.CharSequence arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.util.Supplier arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.util.Supplier arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, org.apache.logging.log4j.util.Supplier[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, org.apache.logging.log4j.util.Supplier[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.util.MessageSupplier arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.util.MessageSupplier arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.message.EntryMessage traceEntry() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.enter
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.EntryMessage traceEntry(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.enter
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.EntryMessage traceEntry(org.apache.logging.log4j.util.Supplier[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.enter
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.EntryMessage traceEntry(java.lang.String arg0, org.apache.logging.log4j.util.Supplier[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.enter
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.EntryMessage traceEntry(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.enter
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void traceExit() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.exit
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object traceExit(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.exit
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object traceExit(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.exit
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void traceExit(org.apache.logging.log4j.message.EntryMessage arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.message.FlowMessageFactory.newExitMessage, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.Level.TRACE, org.apache.logging.log4j.spi.AbstractLogger.EXIT_MARKER, org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.spi.AbstractLogger.flowMessageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object traceExit(org.apache.logging.log4j.message.EntryMessage arg0, java.lang.Object arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.message.FlowMessageFactory.newExitMessage, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.Level.TRACE, org.apache.logging.log4j.spi.AbstractLogger.EXIT_MARKER, org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.spi.AbstractLogger.flowMessageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object traceExit(org.apache.logging.log4j.message.Message arg0, java.lang.Object arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.isEnabled, org.apache.logging.log4j.message.FlowMessageFactory.newExitMessage, org.apache.logging.log4j.spi.AbstractLogger.logMessageSafely
        // Доступ к полям: org.apache.logging.log4j.Level.TRACE, org.apache.logging.log4j.spi.AbstractLogger.EXIT_MARKER, org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.spi.AbstractLogger.flowMessageFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void warn(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.message.Message.getThrowable, org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.message.Message arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.CharSequence arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.CharSequence arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.util.Supplier arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.util.Supplier arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, org.apache.logging.log4j.util.Supplier[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, org.apache.logging.log4j.util.Supplier[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.util.MessageSupplier arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.util.MessageSupplier arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.logIfEnabled
        // Доступ к полям: org.apache.logging.log4j.spi.AbstractLogger.FQCN, org.apache.logging.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
