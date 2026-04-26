package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/OutputStreamManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class OutputStreamManager extends org.apache.logging.log4j.core.appender.AbstractManager implements org.apache.logging.log4j.core.layout.ByteBufferDestination {

    // ========== ПОЛЯ ==========
    protected final org.apache.logging.log4j.core.Layout layout;
    protected java.nio.ByteBuffer byteBuffer;
    private volatile java.io.OutputStream field15;
    private boolean skipFooter;

    // ========== МЕТОДЫ ==========

    protected OutputStreamManager(java.io.OutputStream arg0, java.lang.String arg1, org.apache.logging.log4j.core.Layout arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.Constants.ENCODER_BYTE_BUFFER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected OutputStreamManager(java.io.OutputStream arg0, java.lang.String arg1, org.apache.logging.log4j.core.Layout arg2, boolean arg3, int arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: java.nio.ByteBuffer.wrap, org.apache.logging.log4j.core.appender.OutputStreamManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected OutputStreamManager(java.io.OutputStream arg0, java.lang.String arg1, org.apache.logging.log4j.core.Layout arg2, boolean arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 43
        // Строковые константы: "Unable to write header", "byteBuffer"
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractManager.<init>, org.apache.logging.log4j.core.Layout.getHeader, org.apache.logging.log4j.core.appender.OutputStreamManager.getOutputStream, java.io.OutputStream.write, org.apache.logging.log4j.core.appender.OutputStreamManager.logError
        // Доступ к полям: org.apache.logging.log4j.core.appender.OutputStreamManager.os, org.apache.logging.log4j.core.appender.OutputStreamManager.layout, org.apache.logging.log4j.core.appender.OutputStreamManager.byteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected OutputStreamManager(org.apache.logging.log4j.core.LoggerContext arg0, java.io.OutputStream arg1, java.lang.String arg2, boolean arg3, org.apache.logging.log4j.core.Layout arg4, boolean arg5, java.nio.ByteBuffer arg6) {
        // Байткод инструкций: 59
        // Строковые константы: "Invalid OutputStreamManager co...", "byteBuffer", "Unable to write header for "
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractManager.<init>, org.apache.logging.log4j.Logger.error, java.util.Objects.requireNonNull, org.apache.logging.log4j.core.Layout.getHeader, org.apache.logging.log4j.core.appender.OutputStreamManager.getOutputStream и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.OutputStreamManager.LOGGER, org.apache.logging.log4j.core.appender.OutputStreamManager.layout, org.apache.logging.log4j.core.appender.OutputStreamManager.byteBuffer, org.apache.logging.log4j.core.appender.OutputStreamManager.os
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.OutputStreamManager getManager(java.lang.String arg0, java.lang.Object arg1, org.apache.logging.log4j.core.appender.ManagerFactory arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractManager.getManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.io.OutputStream createOutputStream() throws java.io.IOException {
        // Байткод инструкций: 14
        // Строковые константы: " must implement createOutputSt..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getCanonicalName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void skipFooter(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.appender.OutputStreamManager.skipFooter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean releaseSub(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.writeFooter, org.apache.logging.log4j.core.appender.OutputStreamManager.closeOutputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void writeFooter() {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.Layout.getFooter, org.apache.logging.log4j.core.appender.OutputStreamManager.write
        // Доступ к полям: org.apache.logging.log4j.core.appender.OutputStreamManager.layout, org.apache.logging.log4j.core.appender.OutputStreamManager.skipFooter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpen() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.getCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasOutputStream() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.logging.log4j.core.appender.OutputStreamManager.os
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.io.OutputStream getOutputStream() throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.createOutputStream
        // Доступ к полям: org.apache.logging.log4j.core.appender.OutputStreamManager.os
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setOutputStream(java.io.OutputStream arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "Unable to write header"
        // Вызовы методов: org.apache.logging.log4j.core.Layout.getHeader, java.io.OutputStream.write, org.apache.logging.log4j.core.appender.OutputStreamManager.logError
        // Доступ к полям: org.apache.logging.log4j.core.appender.OutputStreamManager.layout, org.apache.logging.log4j.core.appender.OutputStreamManager.os
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void write(byte[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void write(byte[] arg0, boolean arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void write(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void write(byte[] arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 51
        // Вызовы методов: java.nio.ByteBuffer.position, org.apache.logging.log4j.core.appender.OutputStreamManager.writeToDestination, org.apache.logging.log4j.core.appender.OutputStreamManager.flushDestination, java.nio.ByteBuffer.capacity, org.apache.logging.log4j.core.appender.OutputStreamManager.flush и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.OutputStreamManager.byteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void writeToDestination(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 27
        // Строковые константы: "Error writing to stream "
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.getOutputStream, java.io.OutputStream.write, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.OutputStreamManager.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void flushDestination() {
        // Байткод инструкций: 28
        // Строковые константы: "Error flushing stream "
        // Вызовы методов: java.io.OutputStream.flush, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.OutputStreamManager.getName, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.OutputStreamManager.os
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void flushBuffer(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.ByteBuffer.flip, java.nio.ByteBuffer.limit, java.nio.ByteBuffer.array, org.apache.logging.log4j.core.appender.OutputStreamManager.writeToDestination, java.nio.ByteBuffer.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void flush() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.flushBuffer, org.apache.logging.log4j.core.appender.OutputStreamManager.flushDestination
        // Доступ к полям: org.apache.logging.log4j.core.appender.OutputStreamManager.byteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized boolean closeOutputStream() {
        // Байткод инструкций: 32
        // Строковые константы: "Unable to close stream"
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.flush, java.io.OutputStream.close, org.apache.logging.log4j.core.appender.OutputStreamManager.logError
        // Доступ к полям: org.apache.logging.log4j.core.appender.OutputStreamManager.os, java.lang.System.out, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.nio.ByteBuffer getByteBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.OutputStreamManager.byteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer drain(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.flushBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
