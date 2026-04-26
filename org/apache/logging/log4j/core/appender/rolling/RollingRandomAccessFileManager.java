package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/RollingRandomAccessFileManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RollingRandomAccessFileManager extends org.apache.logging.log4j.core.appender.rolling.RollingFileManager {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT_BUFFER_SIZE = 262144;
    private static final org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager$RollingRandomAccessFileManagerFactory FACTORY;
    private java.io.RandomAccessFile randomAccessFile;
    private final java.lang.ThreadLocal isEndOfBatch;

    // ========== МЕТОДЫ ==========

    public RollingRandomAccessFileManager(org.apache.logging.log4j.core.LoggerContext arg0, java.io.RandomAccessFile arg1, java.lang.String arg2, java.lang.String arg3, java.io.OutputStream arg4, boolean arg5, boolean arg6, int arg7, long arg8, long arg9, org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy arg10, org.apache.logging.log4j.core.appender.rolling.RolloverStrategy arg11, java.lang.String arg12, org.apache.logging.log4j.core.Layout arg13, boolean arg14) {
        // Байткод инструкций: 33
        // Вызовы методов: java.nio.ByteBuffer.wrap, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.<init>, java.lang.ThreadLocal.<init>, java.lang.ThreadLocal.set, org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.writeHeader
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.isEndOfBatch, org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.randomAccessFile, java.lang.Boolean.FALSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeHeader() {
        // Байткод инструкций: 36
        // Строковые константы: "Unable to write header"
        // Вызовы методов: org.apache.logging.log4j.core.Layout.getHeader, java.io.RandomAccessFile.length, java.io.RandomAccessFile.write, org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.logError
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.layout, org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.randomAccessFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager getRollingRandomAccessFileManager(java.lang.String arg0, java.lang.String arg1, boolean arg2, boolean arg3, int arg4, org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy arg5, org.apache.logging.log4j.core.appender.rolling.RolloverStrategy arg6, java.lang.String arg7, org.apache.logging.log4j.core.Layout arg8, org.apache.logging.log4j.core.config.Configuration arg9) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager$FactoryData.<init>, org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.getManager
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Boolean isEndOfBatch() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.ThreadLocal.get
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.isEndOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEndOfBatch(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Boolean.valueOf, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.isEndOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void write(byte[] arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void writeToDestination(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 36
        // Строковые константы: "Error writing to RandomAccessF..."
        // Вызовы методов: java.io.RandomAccessFile.write, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.getName, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.randomAccessFile, org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void createFileAfterRollover() throws java.io.IOException {
        // Байткод инструкций: 21
        // Строковые константы: "rw"
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.getFileName, java.io.RandomAccessFile.<init>, org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.isAppend, java.io.RandomAccessFile.length, java.io.RandomAccessFile.seek
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.randomAccessFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void flush() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.flushBuffer
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.byteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean closeOutputStream() {
        // Байткод инструкций: 17
        // Строковые константы: "Unable to close RandomAccessFi..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.flush, java.io.RandomAccessFile.close, org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.logError
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.randomAccessFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getBufferSize() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ByteBuffer.capacity
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.byteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void updateData(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager$FactoryData.getRolloverStrategy, org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.setRolloverStrategy, org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager$FactoryData.getTriggeringPolicy, org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.setTriggeringPolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static org.apache.logging.log4j.Logger access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$300() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$1100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$1200() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
