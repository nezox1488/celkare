package org.apache.commons.compress.archivers;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/ArchiveOutputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class ArchiveOutputStream extends java.io.OutputStream {

    // ========== ПОЛЯ ==========
    private final byte[] oneByte;
    static final int BYTE_MASK = 255;
    private long bytesWritten;

    // ========== МЕТОДЫ ==========

    public ArchiveOutputStream() {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.OutputStream.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.ArchiveOutputStream.oneByte, org.apache.commons.compress.archivers.ArchiveOutputStream.bytesWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void putArchiveEntry(org.apache.commons.compress.archivers.ArchiveEntry arg0) throws java.io.IOException;

    public abstract void closeArchiveEntry() throws java.io.IOException;

    public abstract void finish() throws java.io.IOException;

    public abstract org.apache.commons.compress.archivers.ArchiveEntry createArchiveEntry(java.io.File arg0, java.lang.String arg1) throws java.io.IOException;

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.compress.archivers.ArchiveOutputStream.write
        // Доступ к полям: org.apache.commons.compress.archivers.ArchiveOutputStream.oneByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void count(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.ArchiveOutputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void count(long arg0) {
        // Байткод инструкций: 12
        // Числовые константы: -1
        // Доступ к полям: org.apache.commons.compress.archivers.ArchiveOutputStream.bytesWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCount() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.ArchiveOutputStream.bytesWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getBytesWritten() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.ArchiveOutputStream.bytesWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean canWriteEntryData(org.apache.commons.compress.archivers.ArchiveEntry arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
