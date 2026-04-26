package org.apache.commons.io;

// Декомпилировано с демаппингом из: org/apache/commons/io/CopyUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CopyUtils {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_BUFFER_SIZE = 4096;

    // ========== МЕТОДЫ ==========

    public CopyUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(byte[] arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(byte[] arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.ByteArrayInputStream.<init>, org.apache.commons.io.CopyUtils.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(byte[] arg0, java.io.Writer arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.ByteArrayInputStream.<init>, org.apache.commons.io.CopyUtils.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int copy(java.io.InputStream arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: java.io.InputStream.read, java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int copy(java.io.Reader arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: java.io.Reader.read, java.io.Writer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void copy(java.io.InputStream arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, java.io.InputStreamReader.<init>, org.apache.commons.io.CopyUtils.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(java.io.InputStream arg0, java.io.Writer arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.InputStreamReader.<init>, org.apache.commons.io.CopyUtils.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(java.io.Reader arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, java.io.OutputStreamWriter.<init>, org.apache.commons.io.CopyUtils.copy, java.io.OutputStreamWriter.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(java.io.Reader arg0, java.io.OutputStream arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.OutputStreamWriter.<init>, org.apache.commons.io.CopyUtils.copy, java.io.OutputStreamWriter.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(java.lang.String arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.StringReader.<init>, java.nio.charset.Charset.defaultCharset, java.io.OutputStreamWriter.<init>, org.apache.commons.io.CopyUtils.copy, java.io.OutputStreamWriter.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(java.lang.String arg0, java.io.OutputStream arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.StringReader.<init>, java.io.OutputStreamWriter.<init>, org.apache.commons.io.CopyUtils.copy, java.io.OutputStreamWriter.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(java.lang.String arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.Writer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
