package org.apache.commons.io.output;

// Декомпилировано с демаппингом из: org/apache/commons/io/output/DeferredFileOutputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DeferredFileOutputStream extends org.apache.commons.io.output.ThresholdingOutputStream {

    // ========== ПОЛЯ ==========
    private org.apache.commons.io.output.ByteArrayOutputStream memoryOutputStream;
    private java.io.OutputStream currentOutputStream;
    private java.io.File outputFile;
    private final java.lang.String prefix;
    private final java.lang.String suffix;
    private final java.io.File directory;
    private boolean closed;

    // ========== МЕТОДЫ ==========

    public DeferredFileOutputStream(int arg0, java.io.File arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.io.output.DeferredFileOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DeferredFileOutputStream(int arg0, java.lang.String arg1, java.lang.String arg2, java.io.File arg3) {
        // Байткод инструкций: 16
        // Строковые константы: "Temporary file prefix is missi..."
        // Вызовы методов: org.apache.commons.io.output.DeferredFileOutputStream.<init>, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private DeferredFileOutputStream(int arg0, java.io.File arg1, java.lang.String arg2, java.lang.String arg3, java.io.File arg4) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.commons.io.output.ThresholdingOutputStream.<init>, org.apache.commons.io.output.ByteArrayOutputStream.<init>
        // Доступ к полям: org.apache.commons.io.output.DeferredFileOutputStream.closed, org.apache.commons.io.output.DeferredFileOutputStream.outputFile, org.apache.commons.io.output.DeferredFileOutputStream.memoryOutputStream, org.apache.commons.io.output.DeferredFileOutputStream.currentOutputStream, org.apache.commons.io.output.DeferredFileOutputStream.prefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.io.OutputStream getStream() throws java.io.IOException {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.output.DeferredFileOutputStream.currentOutputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void thresholdReached() throws java.io.IOException {
        // Байткод инструкций: 40
        // Вызовы методов: java.io.File.createTempFile, java.io.FileOutputStream.<init>, org.apache.commons.io.output.ByteArrayOutputStream.writeTo, java.io.FileOutputStream.close
        // Доступ к полям: org.apache.commons.io.output.DeferredFileOutputStream.prefix, org.apache.commons.io.output.DeferredFileOutputStream.suffix, org.apache.commons.io.output.DeferredFileOutputStream.directory, org.apache.commons.io.output.DeferredFileOutputStream.outputFile, org.apache.commons.io.output.DeferredFileOutputStream.memoryOutputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isInMemory() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.io.output.DeferredFileOutputStream.isThresholdExceeded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte[] getData() {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.io.output.ByteArrayOutputStream.toByteArray
        // Доступ к полям: org.apache.commons.io.output.DeferredFileOutputStream.memoryOutputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File getFile() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.output.DeferredFileOutputStream.outputFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.output.ThresholdingOutputStream.close
        // Доступ к полям: org.apache.commons.io.output.DeferredFileOutputStream.closed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 42
        // Строковые константы: "Stream not closed"
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.io.output.DeferredFileOutputStream.isInMemory, org.apache.commons.io.output.ByteArrayOutputStream.writeTo, java.io.FileInputStream.<init>, org.apache.commons.io.IOUtils.copy
        // Доступ к полям: org.apache.commons.io.output.DeferredFileOutputStream.closed, org.apache.commons.io.output.DeferredFileOutputStream.memoryOutputStream, org.apache.commons.io.output.DeferredFileOutputStream.outputFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
