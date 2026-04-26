package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/FileBackedOutputStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class FileBackedOutputStream extends java.io.OutputStream {

    // ========== ПОЛЯ ==========
    private final int fileThreshold;
    private final boolean resetOnFinalize;
    private final com.google.common.io.ByteSource source;
    private java.io.OutputStream out;
    private com.google.common.io.FileBackedOutputStream$MemoryOutput memory;
    private java.io.File file;

    // ========== МЕТОДЫ ==========

    synchronized java.io.File getFile() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.io.FileBackedOutputStream.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public FileBackedOutputStream(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.FileBackedOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileBackedOutputStream(int arg0, boolean arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.io.OutputStream.<init>, com.google.common.io.FileBackedOutputStream$MemoryOutput.<init>, com.google.common.io.FileBackedOutputStream$1.<init>, com.google.common.io.FileBackedOutputStream$2.<init>
        // Доступ к полям: com.google.common.io.FileBackedOutputStream.fileThreshold, com.google.common.io.FileBackedOutputStream.resetOnFinalize, com.google.common.io.FileBackedOutputStream.memory, com.google.common.io.FileBackedOutputStream.out, com.google.common.io.FileBackedOutputStream.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.io.ByteSource asByteSource() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.io.FileBackedOutputStream.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized java.io.InputStream openInputStream() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.FileInputStream.<init>, com.google.common.io.FileBackedOutputStream$MemoryOutput.getBuffer, com.google.common.io.FileBackedOutputStream$MemoryOutput.getCount, java.io.ByteArrayInputStream.<init>
        // Доступ к полям: com.google.common.io.FileBackedOutputStream.file, com.google.common.io.FileBackedOutputStream.memory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void reset() throws java.io.IOException {
        // Байткод инструкций: 99
        // Строковые константы: "Could not delete: ", "Could not delete: "
        // Вызовы методов: com.google.common.io.FileBackedOutputStream.close, com.google.common.io.FileBackedOutputStream$MemoryOutput.<init>, com.google.common.io.FileBackedOutputStream$MemoryOutput.reset, java.io.File.delete, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.google.common.io.FileBackedOutputStream.memory, com.google.common.io.FileBackedOutputStream.out, com.google.common.io.FileBackedOutputStream.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.io.FileBackedOutputStream.update, java.io.OutputStream.write
        // Доступ к полям: com.google.common.io.FileBackedOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.io.FileBackedOutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.io.FileBackedOutputStream.update, java.io.OutputStream.write
        // Доступ к полям: com.google.common.io.FileBackedOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.OutputStream.close
        // Доступ к полям: com.google.common.io.FileBackedOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void flush() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.OutputStream.flush
        // Доступ к полям: com.google.common.io.FileBackedOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void update(int arg0) throws java.io.IOException {
        // Байткод инструкций: 48
        // Строковые константы: "FileBackedOutputStream"
        // Вызовы методов: com.google.common.io.FileBackedOutputStream$MemoryOutput.getCount, java.io.File.createTempFile, java.io.File.deleteOnExit, java.io.FileOutputStream.<init>, com.google.common.io.FileBackedOutputStream$MemoryOutput.getBuffer
        // Доступ к полям: com.google.common.io.FileBackedOutputStream.file, com.google.common.io.FileBackedOutputStream.memory, com.google.common.io.FileBackedOutputStream.fileThreshold, com.google.common.io.FileBackedOutputStream.resetOnFinalize, com.google.common.io.FileBackedOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.io.InputStream access$100(com.google.common.io.FileBackedOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.io.FileBackedOutputStream.openInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
