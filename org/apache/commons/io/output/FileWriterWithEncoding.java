package org.apache.commons.io.output;

// Декомпилировано с демаппингом из: org/apache/commons/io/output/FileWriterWithEncoding.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FileWriterWithEncoding extends java.io.Writer {

    // ========== ПОЛЯ ==========
    private final java.io.Writer out;

    // ========== МЕТОДЫ ==========

    public FileWriterWithEncoding(java.lang.String arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.File.<init>, org.apache.commons.io.output.FileWriterWithEncoding.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileWriterWithEncoding(java.lang.String arg0, java.lang.String arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.File.<init>, org.apache.commons.io.output.FileWriterWithEncoding.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileWriterWithEncoding(java.lang.String arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.File.<init>, org.apache.commons.io.output.FileWriterWithEncoding.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileWriterWithEncoding(java.lang.String arg0, java.nio.charset.Charset arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.File.<init>, org.apache.commons.io.output.FileWriterWithEncoding.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileWriterWithEncoding(java.lang.String arg0, java.nio.charset.CharsetEncoder arg1) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.File.<init>, org.apache.commons.io.output.FileWriterWithEncoding.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileWriterWithEncoding(java.lang.String arg0, java.nio.charset.CharsetEncoder arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.File.<init>, org.apache.commons.io.output.FileWriterWithEncoding.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileWriterWithEncoding(java.io.File arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.output.FileWriterWithEncoding.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileWriterWithEncoding(java.io.File arg0, java.lang.String arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.Writer.<init>, org.apache.commons.io.output.FileWriterWithEncoding.initWriter
        // Доступ к полям: org.apache.commons.io.output.FileWriterWithEncoding.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileWriterWithEncoding(java.io.File arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.output.FileWriterWithEncoding.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileWriterWithEncoding(java.io.File arg0, java.nio.charset.Charset arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.Writer.<init>, org.apache.commons.io.output.FileWriterWithEncoding.initWriter
        // Доступ к полям: org.apache.commons.io.output.FileWriterWithEncoding.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileWriterWithEncoding(java.io.File arg0, java.nio.charset.CharsetEncoder arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.output.FileWriterWithEncoding.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileWriterWithEncoding(java.io.File arg0, java.nio.charset.CharsetEncoder arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.Writer.<init>, org.apache.commons.io.output.FileWriterWithEncoding.initWriter
        // Доступ к полям: org.apache.commons.io.output.FileWriterWithEncoding.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.io.Writer initWriter(java.io.File arg0, java.lang.Object arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 94
        // Строковые константы: "File is missing", "Encoding is missing"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.File.exists, java.io.FileOutputStream.<init>, java.io.OutputStreamWriter.<init>, org.apache.commons.io.IOUtils.closeQuietly и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.Writer.write
        // Доступ к полям: org.apache.commons.io.output.FileWriterWithEncoding.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(char[] arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.Writer.write
        // Доступ к полям: org.apache.commons.io.output.FileWriterWithEncoding.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(char[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.Writer.write
        // Доступ к полям: org.apache.commons.io.output.FileWriterWithEncoding.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.Writer.write
        // Доступ к полям: org.apache.commons.io.output.FileWriterWithEncoding.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(java.lang.String arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.Writer.write
        // Доступ к полям: org.apache.commons.io.output.FileWriterWithEncoding.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.Writer.flush
        // Доступ к полям: org.apache.commons.io.output.FileWriterWithEncoding.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.Writer.close
        // Доступ к полям: org.apache.commons.io.output.FileWriterWithEncoding.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
