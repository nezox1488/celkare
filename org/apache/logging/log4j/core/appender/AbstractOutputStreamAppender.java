package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/AbstractOutputStreamAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractOutputStreamAppender extends org.apache.logging.log4j.core.appender.AbstractAppender {

    // ========== ПОЛЯ ==========
    private final boolean immediateFlush;
    private final org.apache.logging.log4j.core.appender.OutputStreamManager manager;

    // ========== МЕТОДЫ ==========

    protected AbstractOutputStreamAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, boolean arg3, boolean arg4, org.apache.logging.log4j.core.appender.OutputStreamManager arg5) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.manager, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.immediateFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getImmediateFlush() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.immediateFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.appender.OutputStreamManager getManager() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void start() {
        // Байткод инструкций: 37
        // Строковые константы: "No layout set for the appender...", "].", "No OutputStreamManager set for..." и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.getLayout, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.getName, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.LOGGER, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.stop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean stop(long arg0, java.util.concurrent.TimeUnit arg1, boolean arg2) {
        // Байткод инструкций: 28
        // Строковые константы: "Appender {} stopped with statu..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender.stop, org.apache.logging.log4j.core.appender.OutputStreamManager.stop, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.setStopped, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.getName, java.lang.Boolean.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.manager, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void append(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "Unable to write to stream ", " for appender ", ": "
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.tryAppend, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.OutputStreamManager.getName, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.getName
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryAppend(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.directEncodeEvent, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.writeByteArrayToManager
        // Доступ к полям: org.apache.logging.log4j.core.util.Constants.ENABLE_DIRECT_ENCODERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void directEncodeEvent(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.getLayout, org.apache.logging.log4j.core.Layout.encode, org.apache.logging.log4j.core.LogEvent.isEndOfBatch, org.apache.logging.log4j.core.appender.OutputStreamManager.flush
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.manager, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.immediateFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeByteArrayToManager(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.getLayout, org.apache.logging.log4j.core.Layout.toByteArray, org.apache.logging.log4j.core.LogEvent.isEndOfBatch, org.apache.logging.log4j.core.appender.OutputStreamManager.write
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.manager, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.immediateFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
