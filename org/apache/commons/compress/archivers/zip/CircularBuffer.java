package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/CircularBuffer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class CircularBuffer {

    // ========== ПОЛЯ ==========
    private final int size;
    private final byte[] buffer;
    private int readIndex;
    private int writeIndex;

    // ========== МЕТОДЫ ==========

    CircularBuffer(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.CircularBuffer.size, org.apache.commons.compress.archivers.zip.CircularBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean available() {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.commons.compress.archivers.zip.CircularBuffer.readIndex, org.apache.commons.compress.archivers.zip.CircularBuffer.writeIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void put(int arg0) {
        // Байткод инструкций: 17
        // Доступ к полям: org.apache.commons.compress.archivers.zip.CircularBuffer.buffer, org.apache.commons.compress.archivers.zip.CircularBuffer.writeIndex, org.apache.commons.compress.archivers.zip.CircularBuffer.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int get() {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.commons.compress.archivers.zip.CircularBuffer.available
        // Доступ к полям: org.apache.commons.compress.archivers.zip.CircularBuffer.buffer, org.apache.commons.compress.archivers.zip.CircularBuffer.readIndex, org.apache.commons.compress.archivers.zip.CircularBuffer.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void copy(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Доступ к полям: org.apache.commons.compress.archivers.zip.CircularBuffer.writeIndex, org.apache.commons.compress.archivers.zip.CircularBuffer.buffer, org.apache.commons.compress.archivers.zip.CircularBuffer.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
