package org.apache.commons.compress.utils;

// Декомпилировано с демаппингом из: org/apache/commons/compress/utils/IOUtils.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class IOUtils {

    // ========== ПОЛЯ ==========
    private static final int COPY_BUF_SIZE = 8024;
    private static final int SKIP_BUF_SIZE = 4096;
    private static final byte[] SKIP_BUF;

    // ========== МЕТОДЫ ==========

    private IOUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long copy(java.io.InputStream arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.utils.IOUtils.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long copy(java.io.InputStream arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: java.io.InputStream.read, java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long skip(java.io.InputStream arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 52
        // Числовые константы: 4096
        // Вызовы методов: java.io.InputStream.skip, java.lang.Math.min, org.apache.commons.compress.utils.IOUtils.readFully и другие...
        // Доступ к полям: org.apache.commons.compress.utils.IOUtils.SKIP_BUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int readFully(java.io.InputStream arg0, byte[] arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.utils.IOUtils.readFully
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int readFully(java.io.InputStream arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>, java.io.InputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte[] toByteArray(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, org.apache.commons.compress.utils.IOUtils.copy, java.io.ByteArrayOutputStream.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void closeQuietly(java.io.Closeable arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.Closeable.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
