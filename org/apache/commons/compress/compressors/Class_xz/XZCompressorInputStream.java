package org.apache.commons.compress.compressors.xz;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/xz/XZCompressorInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class XZCompressorInputStream extends org.apache.commons.compress.compressors.CompressorInputStream {

    // ========== ПОЛЯ ==========
    private final java.io.InputStream field42;

    // ========== МЕТОДЫ ==========

    public static boolean matches(byte[] arg0, int arg1) {
        // Байткод инструкций: 29
        // Доступ к полям: org.tukaani.xz.XZ.HEADER_MAGIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public XZCompressorInputStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.compressors.xz.XZCompressorInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public XZCompressorInputStream(java.io.InputStream arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.compress.compressors.CompressorInputStream.<init>, org.tukaani.xz.XZInputStream.<init>, org.tukaani.xz.SingleXZInputStream.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.xz.XZCompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: java.io.InputStream.read, org.apache.commons.compress.compressors.xz.XZCompressorInputStream.count
        // Доступ к полям: org.apache.commons.compress.compressors.xz.XZCompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.InputStream.read, org.apache.commons.compress.compressors.xz.XZCompressorInputStream.count
        // Доступ к полям: org.apache.commons.compress.compressors.xz.XZCompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.InputStream.skip
        // Доступ к полям: org.apache.commons.compress.compressors.xz.XZCompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.InputStream.available
        // Доступ к полям: org.apache.commons.compress.compressors.xz.XZCompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.InputStream.close
        // Доступ к полям: org.apache.commons.compress.compressors.xz.XZCompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
