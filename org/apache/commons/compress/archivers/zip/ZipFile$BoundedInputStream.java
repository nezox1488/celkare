package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/ZipFile$BoundedInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class ZipFile$BoundedInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private long remaining;
    private long loc;
    private boolean addDummyByte;
    final org.apache.commons.compress.archivers.zip.ZipFile this$0;

    // ========== МЕТОДЫ ==========

    ZipFile$BoundedInputStream(org.apache.commons.compress.archivers.zip.ZipFile arg0, long arg1, long arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.InputStream.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile$BoundedInputStream.this$0, org.apache.commons.compress.archivers.zip.ZipFile$BoundedInputStream.addDummyByte, org.apache.commons.compress.archivers.zip.ZipFile$BoundedInputStream.remaining, org.apache.commons.compress.archivers.zip.ZipFile$BoundedInputStream.loc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 55
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipFile.access$600, java.io.RandomAccessFile.seek, java.io.RandomAccessFile.read и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile$BoundedInputStream.remaining, org.apache.commons.compress.archivers.zip.ZipFile$BoundedInputStream.addDummyByte, org.apache.commons.compress.archivers.zip.ZipFile$BoundedInputStream.this$0, org.apache.commons.compress.archivers.zip.ZipFile$BoundedInputStream.loc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 91
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipFile.access$600, java.io.RandomAccessFile.seek, java.io.RandomAccessFile.read и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile$BoundedInputStream.remaining, org.apache.commons.compress.archivers.zip.ZipFile$BoundedInputStream.addDummyByte, org.apache.commons.compress.archivers.zip.ZipFile$BoundedInputStream.this$0, org.apache.commons.compress.archivers.zip.ZipFile$BoundedInputStream.loc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void addDummy() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipFile$BoundedInputStream.addDummyByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
