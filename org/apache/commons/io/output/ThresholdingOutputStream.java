package org.apache.commons.io.output;

// Декомпилировано с демаппингом из: org/apache/commons/io/output/ThresholdingOutputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class ThresholdingOutputStream extends java.io.OutputStream {

    // ========== ПОЛЯ ==========
    private final int threshold;
    private long written;
    private boolean thresholdExceeded;

    // ========== МЕТОДЫ ==========

    public ThresholdingOutputStream(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.OutputStream.<init>
        // Доступ к полям: org.apache.commons.io.output.ThresholdingOutputStream.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.io.output.ThresholdingOutputStream.checkThreshold, org.apache.commons.io.output.ThresholdingOutputStream.getStream, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.io.output.ThresholdingOutputStream.written
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.io.output.ThresholdingOutputStream.checkThreshold, org.apache.commons.io.output.ThresholdingOutputStream.getStream, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.io.output.ThresholdingOutputStream.written
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.io.output.ThresholdingOutputStream.checkThreshold, org.apache.commons.io.output.ThresholdingOutputStream.getStream, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.io.output.ThresholdingOutputStream.written
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.output.ThresholdingOutputStream.getStream, java.io.OutputStream.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.io.output.ThresholdingOutputStream.flush, org.apache.commons.io.output.ThresholdingOutputStream.getStream, java.io.OutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getThreshold() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.output.ThresholdingOutputStream.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getByteCount() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.output.ThresholdingOutputStream.written
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isThresholdExceeded() {
        // Байткод инструкций: 13
        // Доступ к полям: org.apache.commons.io.output.ThresholdingOutputStream.written, org.apache.commons.io.output.ThresholdingOutputStream.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void checkThreshold(int arg0) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.io.output.ThresholdingOutputStream.thresholdReached
        // Доступ к полям: org.apache.commons.io.output.ThresholdingOutputStream.thresholdExceeded, org.apache.commons.io.output.ThresholdingOutputStream.written, org.apache.commons.io.output.ThresholdingOutputStream.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void resetByteCount() {
        // Байткод инструкций: 7
        // Доступ к полям: org.apache.commons.io.output.ThresholdingOutputStream.thresholdExceeded, org.apache.commons.io.output.ThresholdingOutputStream.written
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setByteCount(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.io.output.ThresholdingOutputStream.written
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.io.OutputStream getStream() throws java.io.IOException;

    protected abstract void thresholdReached() throws java.io.IOException;

}
