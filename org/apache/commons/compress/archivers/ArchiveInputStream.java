package org.apache.commons.compress.archivers;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/ArchiveInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class ArchiveInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private final byte[] SINGLE;
    private static final int BYTE_MASK = 255;
    private long bytesRead;

    // ========== МЕТОДЫ ==========

    public ArchiveInputStream() {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.InputStream.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.ArchiveInputStream.SINGLE, org.apache.commons.compress.archivers.ArchiveInputStream.bytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract org.apache.commons.compress.archivers.ArchiveEntry getNextEntry() throws java.io.IOException;

    public int read() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.commons.compress.archivers.ArchiveInputStream.read
        // Доступ к полям: org.apache.commons.compress.archivers.ArchiveInputStream.SINGLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void count(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.ArchiveInputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void count(long arg0) {
        // Байткод инструкций: 12
        // Числовые константы: -1
        // Доступ к полям: org.apache.commons.compress.archivers.ArchiveInputStream.bytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void pushedBackBytes(long arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: org.apache.commons.compress.archivers.ArchiveInputStream.bytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCount() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.ArchiveInputStream.bytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getBytesRead() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.ArchiveInputStream.bytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean canReadEntryData(org.apache.commons.compress.archivers.ArchiveEntry arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
