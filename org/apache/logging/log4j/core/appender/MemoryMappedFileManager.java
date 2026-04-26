package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/MemoryMappedFileManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MemoryMappedFileManager extends org.apache.logging.log4j.core.appender.OutputStreamManager {

    // ========== ПОЛЯ ==========
    static final int DEFAULT_REGION_LENGTH = 33554432;
    private static final int MAX_REMAP_COUNT = 10;
    private static final org.apache.logging.log4j.core.appender.MemoryMappedFileManager$MemoryMappedFileManagerFactory FACTORY;
    private static final double NANOS_PER_MILLISEC = 1000000.0;
    private final boolean immediateFlush;
    private final int regionLength;
    private final java.lang.String advertiseURI;
    private final java.io.RandomAccessFile randomAccessFile;
    private final java.lang.ThreadLocal isEndOfBatch;
    private java.nio.MappedByteBuffer mappedBuffer;
    private long mappingOffset;

    // ========== МЕТОДЫ ==========

    protected MemoryMappedFileManager(java.io.RandomAccessFile arg0, java.lang.String arg1, java.io.OutputStream arg2, boolean arg3, long arg4, int arg5, java.lang.String arg6, org.apache.logging.log4j.core.Layout arg7, boolean arg8) throws java.io.IOException {
        // Байткод инструкций: 51
        // Строковые константы: "RandomAccessFile"
        // Вызовы методов: java.nio.ByteBuffer.wrap, org.apache.logging.log4j.core.appender.OutputStreamManager.<init>, java.lang.ThreadLocal.<init>, java.util.Objects.requireNonNull, java.lang.ThreadLocal.set и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileManager.isEndOfBatch, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.immediateFlush, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.randomAccessFile, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.regionLength, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.advertiseURI
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.MemoryMappedFileManager getFileManager(java.lang.String arg0, boolean arg1, boolean arg2, int arg3, java.lang.String arg4, org.apache.logging.log4j.core.Layout arg5) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.appender.MemoryMappedFileManager$FactoryData.<init>, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.getManager
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileManager.FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Boolean isEndOfBatch() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.ThreadLocal.get
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileManager.isEndOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEndOfBatch(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Boolean.valueOf, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileManager.isEndOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void write(byte[] arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 37
        // Вызовы методов: java.nio.MappedByteBuffer.remaining, java.nio.MappedByteBuffer.put, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.remap
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileManager.mappedBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void remap() {
        // Байткод инструкций: 95
        // Строковые константы: "{} {} extending {} by {} bytes...", "{} {} extended {} OK in {} mil...", "Unable to remap"
        // Числовые константы: 1000000.0
        // Вызовы методов: java.nio.MappedByteBuffer.position, java.nio.MappedByteBuffer.remaining, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.unsafeUnmap, java.io.RandomAccessFile.length, java.lang.Object.getClass и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileManager.mappingOffset, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.mappedBuffer, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.regionLength, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.randomAccessFile, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void flush() {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.MappedByteBuffer.force
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileManager.mappedBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean closeOutputStream() {
        // Байткод инструкций: 53
        // Строковые константы: "Unable to unmap MappedBuffer", "MMapAppender closing. Setting ...", "Unable to close MemoryMappedFi..."
        // Вызовы методов: java.nio.MappedByteBuffer.position, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.unsafeUnmap, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.logError, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.getFileName, java.lang.Long.valueOf и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileManager.mappedBuffer, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.mappingOffset, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.LOGGER, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.randomAccessFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.nio.MappedByteBuffer mmap(java.nio.channels.FileChannel arg0, java.lang.String arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 82
        // Строковые константы: "MMapAppender remapping {} star...", "MMapAppender remapped {} OK in...", "user-mapped section open" и еще 1
        // Числовые константы: 1000000.0
        // Вызовы методов: java.lang.Long.valueOf, java.lang.Integer.valueOf, org.apache.logging.log4j.Logger.debug, java.lang.System.nanoTime, java.nio.channels.FileChannel.map и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileManager.LOGGER, java.nio.channels.FileChannel$MapMode.READ_WRITE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void unsafeUnmap(java.nio.MappedByteBuffer arg0) throws java.security.PrivilegedActionException {
        // Байткод инструкций: 25
        // Строковые константы: "MMapAppender unmapping old buf...", "MMapAppender unmapped buffer O..."
        // Числовые константы: 1000000.0
        // Вызовы методов: org.apache.logging.log4j.Logger.debug, java.lang.System.nanoTime, org.apache.logging.log4j.core.appender.MemoryMappedFileManager$1.<init>, java.security.AccessController.doPrivileged, java.lang.Float.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFileName() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.appender.MemoryMappedFileManager.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getRegionLength() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileManager.regionLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isImmediateFlush() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileManager.immediateFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map getContentFormat() {
        // Байткод инструкций: 14
        // Строковые константы: "fileURI"
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.getContentFormat, java.util.HashMap.<init>, java.util.Map.put
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileManager.advertiseURI
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void flushBuffer(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.nio.ByteBuffer getByteBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileManager.mappedBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer drain(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.MemoryMappedFileManager.remap
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileManager.mappedBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
