package org.apache.commons.compress.archivers.dump;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/dump/TapeInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class TapeInputStream extends java.io.FilterInputStream {

    // ========== ПОЛЯ ==========
    private byte[] blockBuffer;
    private int currBlkIdx;
    private int blockSize;
    private static final int recordSize = 1024;
    private int readOffset;
    private boolean isCompressed;
    private long bytesRead;

    // ========== МЕТОДЫ ==========

    public TapeInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.io.FilterInputStream.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.dump.TapeInputStream.blockBuffer, org.apache.commons.compress.archivers.dump.TapeInputStream.currBlkIdx, org.apache.commons.compress.archivers.dump.TapeInputStream.blockSize, org.apache.commons.compress.archivers.dump.TapeInputStream.readOffset, org.apache.commons.compress.archivers.dump.TapeInputStream.isCompressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void resetBlockSize(int arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.System.arraycopy, org.apache.commons.compress.archivers.dump.TapeInputStream.readFully
        // Доступ к полям: org.apache.commons.compress.archivers.dump.TapeInputStream.isCompressed, org.apache.commons.compress.archivers.dump.TapeInputStream.blockSize, org.apache.commons.compress.archivers.dump.TapeInputStream.blockBuffer, org.apache.commons.compress.archivers.dump.TapeInputStream.currBlkIdx, org.apache.commons.compress.archivers.dump.TapeInputStream.readOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: java.io.InputStream.available
        // Доступ к полям: org.apache.commons.compress.archivers.dump.TapeInputStream.readOffset, org.apache.commons.compress.archivers.dump.TapeInputStream.blockSize, org.apache.commons.compress.archivers.dump.TapeInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 5
        // Строковые константы: "all reads must be multiple of ..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 78
        // Строковые константы: "all reads must be multiple of ..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.compress.archivers.dump.TapeInputStream.readBlock, java.lang.System.arraycopy и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.dump.TapeInputStream.readOffset, org.apache.commons.compress.archivers.dump.TapeInputStream.blockSize, org.apache.commons.compress.archivers.dump.TapeInputStream.blockBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 87
        // Строковые константы: "all reads must be multiple of ..."
        // Числовые константы: 1024, -1
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.compress.archivers.dump.TapeInputStream.readBlock и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.dump.TapeInputStream.readOffset, org.apache.commons.compress.archivers.dump.TapeInputStream.blockSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.InputStream.close
        // Доступ к полям: org.apache.commons.compress.archivers.dump.TapeInputStream.in, java.lang.System.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] peek() throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.commons.compress.archivers.dump.TapeInputStream.readBlock, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.compress.archivers.dump.TapeInputStream.readOffset, org.apache.commons.compress.archivers.dump.TapeInputStream.blockSize, org.apache.commons.compress.archivers.dump.TapeInputStream.blockBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] readRecord() throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.compress.archivers.dump.TapeInputStream.read, org.apache.commons.compress.archivers.dump.ShortFileException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean readBlock(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 199
        // Строковые константы: "input buffer is closed", "bad data", "BZLIB2" и еще 1
        // Числовые константы: 4, 268435455
        // Вызовы методов: java.io.IOException.<init>, org.apache.commons.compress.archivers.dump.TapeInputStream.readFully, org.apache.commons.compress.archivers.dump.DumpArchiveUtil.convert32, java.util.Arrays.fill, org.apache.commons.compress.archivers.dump.DumpArchiveConstants$COMPRESSION_TYPE.find и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.dump.TapeInputStream.in, org.apache.commons.compress.archivers.dump.TapeInputStream.isCompressed, org.apache.commons.compress.archivers.dump.TapeInputStream.currBlkIdx, org.apache.commons.compress.archivers.dump.TapeInputStream.blockBuffer, org.apache.commons.compress.archivers.dump.TapeInputStream.blockSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean readFully(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.compress.utils.IOUtils.readFully, org.apache.commons.compress.archivers.dump.ShortFileException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.dump.TapeInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getBytesRead() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.dump.TapeInputStream.bytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
