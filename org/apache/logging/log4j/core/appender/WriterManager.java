package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/WriterManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class WriterManager extends org.apache.logging.log4j.core.appender.AbstractManager {

    // ========== ПОЛЯ ==========
    protected final org.apache.logging.log4j.core.StringLayout layout;
    private volatile java.io.Writer writer;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.appender.WriterManager getManager(java.lang.String arg0, java.lang.Object arg1, org.apache.logging.log4j.core.appender.ManagerFactory arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractManager.getManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public WriterManager(java.io.Writer arg0, java.lang.String arg1, org.apache.logging.log4j.core.StringLayout arg2, boolean arg3) {
        // Байткод инструкций: 39
        // Строковые константы: "Unable to write header"
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractManager.<init>, org.apache.logging.log4j.core.StringLayout.getHeader, org.apache.logging.log4j.core.StringLayout.getCharset, java.lang.String.<init>, java.io.Writer.write
        // Доступ к полям: org.apache.logging.log4j.core.appender.WriterManager.writer, org.apache.logging.log4j.core.appender.WriterManager.layout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void closeWriter() {
        // Байткод инструкций: 16
        // Строковые константы: "Unable to close stream"
        // Вызовы методов: java.io.Writer.close, org.apache.logging.log4j.core.appender.WriterManager.logError
        // Доступ к полям: org.apache.logging.log4j.core.appender.WriterManager.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void flush() {
        // Байткод инструкций: 26
        // Строковые константы: "Error flushing stream "
        // Вызовы методов: java.io.Writer.flush, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.WriterManager.getName, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.WriterManager.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.io.Writer getWriter() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.WriterManager.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOpen() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.appender.WriterManager.getCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean releaseSub(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.WriterManager.writeFooter, org.apache.logging.log4j.core.appender.WriterManager.closeWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void setWriter(java.io.Writer arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "Unable to write header"
        // Вызовы методов: org.apache.logging.log4j.core.StringLayout.getHeader, org.apache.logging.log4j.core.StringLayout.getCharset, java.lang.String.<init>, java.io.Writer.write, org.apache.logging.log4j.core.appender.WriterManager.logError
        // Доступ к полям: org.apache.logging.log4j.core.appender.WriterManager.layout, org.apache.logging.log4j.core.appender.WriterManager.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void write(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Error writing to stream "
        // Вызовы методов: java.io.Writer.write, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.WriterManager.getName, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.WriterManager.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeFooter() {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.core.StringLayout.getFooter, org.apache.logging.log4j.core.StringLayout.getCharset, java.lang.String.<init>, org.apache.logging.log4j.core.appender.WriterManager.write
        // Доступ к полям: org.apache.logging.log4j.core.appender.WriterManager.layout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
