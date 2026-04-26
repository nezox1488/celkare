package org.apache.commons.compress.utils;

// Декомпилировано с демаппингом из: org/apache/commons/compress/utils/ChecksumVerifyingInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ChecksumVerifyingInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private final java.io.InputStream field42;
    private long bytesRemaining;
    private final long expectedChecksum;
    private final java.util.zip.Checksum checksum;

    // ========== МЕТОДЫ ==========

    public ChecksumVerifyingInputStream(java.util.zip.Checksum arg0, java.io.InputStream arg1, long arg2, long arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.InputStream.<init>
        // Доступ к полям: org.apache.commons.compress.utils.ChecksumVerifyingInputStream.checksum, org.apache.commons.compress.utils.ChecksumVerifyingInputStream.in, org.apache.commons.compress.utils.ChecksumVerifyingInputStream.expectedChecksum, org.apache.commons.compress.utils.ChecksumVerifyingInputStream.bytesRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 45
        // Строковые константы: "Checksum verification failed"
        // Вызовы методов: java.io.InputStream.read, java.util.zip.Checksum.update, java.util.zip.Checksum.getValue, java.io.IOException.<init>
        // Доступ к полям: org.apache.commons.compress.utils.ChecksumVerifyingInputStream.bytesRemaining, org.apache.commons.compress.utils.ChecksumVerifyingInputStream.in, org.apache.commons.compress.utils.ChecksumVerifyingInputStream.checksum, org.apache.commons.compress.utils.ChecksumVerifyingInputStream.expectedChecksum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.utils.ChecksumVerifyingInputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 43
        // Строковые константы: "Checksum verification failed"
        // Вызовы методов: java.io.InputStream.read, java.util.zip.Checksum.update, java.util.zip.Checksum.getValue, java.io.IOException.<init>
        // Доступ к полям: org.apache.commons.compress.utils.ChecksumVerifyingInputStream.in, org.apache.commons.compress.utils.ChecksumVerifyingInputStream.checksum, org.apache.commons.compress.utils.ChecksumVerifyingInputStream.bytesRemaining, org.apache.commons.compress.utils.ChecksumVerifyingInputStream.expectedChecksum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.compress.utils.ChecksumVerifyingInputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.InputStream.close
        // Доступ к полям: org.apache.commons.compress.utils.ChecksumVerifyingInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
