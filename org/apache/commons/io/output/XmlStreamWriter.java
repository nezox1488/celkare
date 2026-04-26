package org.apache.commons.io.output;

// Декомпилировано с демаппингом из: org/apache/commons/io/output/XmlStreamWriter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class XmlStreamWriter extends java.io.Writer {

    // ========== ПОЛЯ ==========
    private static final int BUFFER_SIZE = 4096;
    private final java.io.OutputStream out;
    private final java.lang.String defaultEncoding;
    private java.io.StringWriter xmlPrologWriter;
    private java.io.Writer writer;
    private java.lang.String encoding;
    static final java.util.regex.Pattern ENCODING_PATTERN;

    // ========== МЕТОДЫ ==========

    public XmlStreamWriter(java.io.OutputStream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.output.XmlStreamWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public XmlStreamWriter(java.io.OutputStream arg0, java.lang.String arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "UTF-8"
        // Вызовы методов: java.io.Writer.<init>, java.io.StringWriter.<init>
        // Доступ к полям: org.apache.commons.io.output.XmlStreamWriter.xmlPrologWriter, org.apache.commons.io.output.XmlStreamWriter.out, org.apache.commons.io.output.XmlStreamWriter.defaultEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public XmlStreamWriter(java.io.File arg0) throws java.io.FileNotFoundException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.output.XmlStreamWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public XmlStreamWriter(java.io.File arg0, java.lang.String arg1) throws java.io.FileNotFoundException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.FileOutputStream.<init>, org.apache.commons.io.output.XmlStreamWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getEncoding() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.output.XmlStreamWriter.encoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDefaultEncoding() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.output.XmlStreamWriter.defaultEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.OutputStreamWriter.<init>, java.io.StringWriter.toString, java.io.Writer.write, java.io.Writer.close
        // Доступ к полям: org.apache.commons.io.output.XmlStreamWriter.writer, org.apache.commons.io.output.XmlStreamWriter.defaultEncoding, org.apache.commons.io.output.XmlStreamWriter.encoding, org.apache.commons.io.output.XmlStreamWriter.out, org.apache.commons.io.output.XmlStreamWriter.xmlPrologWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.Writer.flush
        // Доступ к полям: org.apache.commons.io.output.XmlStreamWriter.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void detectEncoding(char[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 128
        // Строковые константы: "<?xml", "?>"
        // Вызовы методов: java.io.StringWriter.getBuffer, java.lang.StringBuffer.length, java.io.StringWriter.write, java.lang.StringBuffer.substring, java.lang.String.equals и другие...
        // Доступ к полям: org.apache.commons.io.output.XmlStreamWriter.xmlPrologWriter, org.apache.commons.io.output.XmlStreamWriter.ENCODING_PATTERN, org.apache.commons.io.output.XmlStreamWriter.encoding, org.apache.commons.io.output.XmlStreamWriter.defaultEncoding, org.apache.commons.io.output.XmlStreamWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(char[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.io.output.XmlStreamWriter.detectEncoding, java.io.Writer.write
        // Доступ к полям: org.apache.commons.io.output.XmlStreamWriter.xmlPrologWriter, org.apache.commons.io.output.XmlStreamWriter.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
