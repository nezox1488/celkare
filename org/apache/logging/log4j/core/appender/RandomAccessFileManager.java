package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/RandomAccessFileManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RandomAccessFileManager extends org.apache.logging.log4j.core.appender.OutputStreamManager {

    // ========== ПОЛЯ ==========
    static final int DEFAULT_BUFFER_SIZE = 262144;
    private static final org.apache.logging.log4j.core.appender.RandomAccessFileManager$RandomAccessFileManagerFactory FACTORY;
    private final java.lang.String advertiseURI;
    private final java.io.RandomAccessFile randomAccessFile;
    private final java.lang.ThreadLocal isEndOfBatch;

    // ========== МЕТОДЫ ==========

    protected RandomAccessFileManager(org.apache.logging.log4j.core.LoggerContext arg0, java.io.RandomAccessFile arg1, java.lang.String arg2, java.io.OutputStream arg3, int arg4, java.lang.String arg5, org.apache.logging.log4j.core.Layout arg6, boolean arg7) {
        // Байткод инструкций: 27
        // Вызовы методов: java.nio.ByteBuffer.wrap, org.apache.logging.log4j.core.appender.OutputStreamManager.<init>, java.lang.ThreadLocal.<init>, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.core.appender.RandomAccessFileManager.isEndOfBatch, org.apache.logging.log4j.core.appender.RandomAccessFileManager.randomAccessFile, org.apache.logging.log4j.core.appender.RandomAccessFileManager.advertiseURI, java.lang.Boolean.FALSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.RandomAccessFileManager getFileManager(java.lang.String arg0, boolean arg1, boolean arg2, int arg3, java.lang.String arg4, org.apache.logging.log4j.core.Layout arg5, org.apache.logging.log4j.core.config.Configuration arg6) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.core.appender.RandomAccessFileManager$FactoryData.<init>, org.apache.logging.log4j.core.appender.RandomAccessFileManager.getManager
        // Доступ к полям: org.apache.logging.log4j.core.appender.RandomAccessFileManager.FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Boolean isEndOfBatch() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.ThreadLocal.get
        // Доступ к полям: org.apache.logging.log4j.core.appender.RandomAccessFileManager.isEndOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEndOfBatch(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Boolean.valueOf, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.core.appender.RandomAccessFileManager.isEndOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeToDestination(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 29
        // Строковые константы: "Error writing to RandomAccessF..."
        // Вызовы методов: java.io.RandomAccessFile.write, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.RandomAccessFileManager.getName, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.RandomAccessFileManager.randomAccessFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void flush() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.RandomAccessFileManager.flushBuffer
        // Доступ к полям: org.apache.logging.log4j.core.appender.RandomAccessFileManager.byteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean closeOutputStream() {
        // Байткод инструкций: 17
        // Строковые константы: "Unable to close RandomAccessFi..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.RandomAccessFileManager.flush, java.io.RandomAccessFile.close, org.apache.logging.log4j.core.appender.RandomAccessFileManager.logError
        // Доступ к полям: org.apache.logging.log4j.core.appender.RandomAccessFileManager.randomAccessFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getFileName() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.appender.RandomAccessFileManager.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBufferSize() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.ByteBuffer.capacity
        // Доступ к полям: org.apache.logging.log4j.core.appender.RandomAccessFileManager.byteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Map getContentFormat() {
        // Байткод инструкций: 14
        // Строковые константы: "fileURI"
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.getContentFormat, java.util.HashMap.<init>, java.util.Map.put
        // Доступ к полям: org.apache.logging.log4j.core.appender.RandomAccessFileManager.advertiseURI
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
