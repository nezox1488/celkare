package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/XmlStreamReader.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class XmlStreamReader extends java.io.Reader {

    // ========== ПОЛЯ ==========
    private static final int BUFFER_SIZE = 4096;
    private static final java.lang.String UTF_8 = "UTF-8";
    private static final java.lang.String US_ASCII = "US-ASCII";
    private static final java.lang.String UTF_16BE = "UTF-16BE";
    private static final java.lang.String UTF_16LE = "UTF-16LE";
    private static final java.lang.String UTF_32BE = "UTF-32BE";
    private static final java.lang.String UTF_32LE = "UTF-32LE";
    private static final java.lang.String UTF_16 = "UTF-16";
    private static final java.lang.String UTF_32 = "UTF-32";
    private static final java.lang.String EBCDIC = "CP1047";
    private static final org.apache.commons.io.ByteOrderMark[] BOMS;
    private static final org.apache.commons.io.ByteOrderMark[] XML_GUESS_BYTES;
    private final java.io.Reader reader;
    private final java.lang.String encoding;
    private final java.lang.String defaultEncoding;
    private static final java.util.regex.Pattern CHARSET_PATTERN;
    public static final java.util.regex.Pattern ENCODING_PATTERN;
    private static final java.lang.String RAW_EX_1 = "Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch";
    private static final java.lang.String RAW_EX_2 = "Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] unknown BOM";
    private static final java.lang.String HTTP_EX_1 = "Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], BOM must be NULL";
    private static final java.lang.String HTTP_EX_2 = "Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], encoding mismatch";
    private static final java.lang.String HTTP_EX_3 = "Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], Invalid MIME";

    // ========== МЕТОДЫ ==========

    public java.lang.String getDefaultEncoding() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.XmlStreamReader.defaultEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public XmlStreamReader(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.FileInputStream.<init>, org.apache.commons.io.input.XmlStreamReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public XmlStreamReader(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.input.XmlStreamReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public XmlStreamReader(java.io.InputStream arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.input.XmlStreamReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public XmlStreamReader(java.io.InputStream arg0, boolean arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 39
        // Вызовы методов: java.io.Reader.<init>, java.io.BufferedInputStream.<init>, org.apache.commons.io.input.BOMInputStream.<init>, org.apache.commons.io.input.XmlStreamReader.doRawStream, java.io.InputStreamReader.<init>
        // Доступ к полям: org.apache.commons.io.input.XmlStreamReader.defaultEncoding, org.apache.commons.io.input.XmlStreamReader.BOMS, org.apache.commons.io.input.XmlStreamReader.XML_GUESS_BYTES, org.apache.commons.io.input.XmlStreamReader.encoding, org.apache.commons.io.input.XmlStreamReader.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public XmlStreamReader(java.net.URL arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.net.URL.openConnection, org.apache.commons.io.input.XmlStreamReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public XmlStreamReader(java.net.URLConnection arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 64
        // Вызовы методов: java.io.Reader.<init>, java.net.URLConnection.getContentType, java.net.URLConnection.getInputStream, java.io.BufferedInputStream.<init>, org.apache.commons.io.input.BOMInputStream.<init> и другие...
        // Доступ к полям: org.apache.commons.io.input.XmlStreamReader.defaultEncoding, org.apache.commons.io.input.XmlStreamReader.BOMS, org.apache.commons.io.input.XmlStreamReader.XML_GUESS_BYTES, org.apache.commons.io.input.XmlStreamReader.encoding, org.apache.commons.io.input.XmlStreamReader.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public XmlStreamReader(java.io.InputStream arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.input.XmlStreamReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public XmlStreamReader(java.io.InputStream arg0, java.lang.String arg1, boolean arg2, java.lang.String arg3) throws java.io.IOException {
        // Байткод инструкций: 40
        // Вызовы методов: java.io.Reader.<init>, java.io.BufferedInputStream.<init>, org.apache.commons.io.input.BOMInputStream.<init>, org.apache.commons.io.input.XmlStreamReader.doHttpStream, java.io.InputStreamReader.<init>
        // Доступ к полям: org.apache.commons.io.input.XmlStreamReader.defaultEncoding, org.apache.commons.io.input.XmlStreamReader.BOMS, org.apache.commons.io.input.XmlStreamReader.XML_GUESS_BYTES, org.apache.commons.io.input.XmlStreamReader.encoding, org.apache.commons.io.input.XmlStreamReader.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public XmlStreamReader(java.io.InputStream arg0, java.lang.String arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.input.XmlStreamReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getEncoding() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.XmlStreamReader.encoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int read(char[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.Reader.read
        // Доступ к полям: org.apache.commons.io.input.XmlStreamReader.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.Reader.close
        // Доступ к полям: org.apache.commons.io.input.XmlStreamReader.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String doRawStream(org.apache.commons.io.input.BOMInputStream arg0, org.apache.commons.io.input.BOMInputStream arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 30
        // Вызовы методов: org.apache.commons.io.input.BOMInputStream.getBOMCharsetName, org.apache.commons.io.input.XmlStreamReader.getXmlProlog, org.apache.commons.io.input.XmlStreamReader.calculateRawEncoding, org.apache.commons.io.input.XmlStreamReader.doLenientDetection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String doHttpStream(org.apache.commons.io.input.BOMInputStream arg0, org.apache.commons.io.input.BOMInputStream arg1, java.lang.String arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: org.apache.commons.io.input.BOMInputStream.getBOMCharsetName, org.apache.commons.io.input.XmlStreamReader.getXmlProlog, org.apache.commons.io.input.XmlStreamReader.calculateHttpEncoding, org.apache.commons.io.input.XmlStreamReader.doLenientDetection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String doLenientDetection(java.lang.String arg0, org.apache.commons.io.input.XmlStreamReaderException arg1) throws java.io.IOException {
        // Байткод инструкций: 62
        // Строковые константы: "text/html", "text/html", "text/xml" и еще 1
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.length, java.lang.String.substring, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.commons.io.input.XmlStreamReader.defaultEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String calculateRawEncoding(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 293
        // Строковые константы: "UTF-8", "UTF-16", "UTF-16BE" и еще 17
        // Вызовы методов: java.lang.String.equals, java.text.MessageFormat.format, org.apache.commons.io.input.XmlStreamReaderException.<init> и другие...
        // Доступ к полям: org.apache.commons.io.input.XmlStreamReader.defaultEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String calculateHttpEncoding(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, boolean arg4) throws java.io.IOException {
        // Байткод инструкций: 281
        // Строковые константы: "Invalid encoding, CT-MIME [{0}...", "US-ASCII", "UTF-16BE" и еще 11
        // Вызовы методов: org.apache.commons.io.input.XmlStreamReader.getContentTypeMime, org.apache.commons.io.input.XmlStreamReader.getContentTypeEncoding, org.apache.commons.io.input.XmlStreamReader.isAppXml, org.apache.commons.io.input.XmlStreamReader.isTextXml, java.text.MessageFormat.format и другие...
        // Доступ к полям: org.apache.commons.io.input.XmlStreamReader.defaultEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String getContentTypeMime(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Строковые константы: ";"
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.substring, java.lang.String.trim
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String getContentTypeEncoding(java.lang.String arg0) {
        // Байткод инструкций: 45
        // Строковые константы: ";"
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.substring, java.util.regex.Pattern.matcher, java.util.regex.Matcher.find, java.util.regex.Matcher.group
        // Доступ к полям: org.apache.commons.io.input.XmlStreamReader.CHARSET_PATTERN, java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getXmlProlog(java.io.InputStream arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 150
        // Строковые константы: "", "Unexpected end of XML stream", "XML prolog or ROOT element not..." и еще 1
        // Вызовы методов: java.io.InputStream.mark, java.io.InputStream.read, java.lang.String.<init>, java.lang.String.indexOf, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.io.input.XmlStreamReader.ENCODING_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean isAppXml(java.lang.String arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "application/xml", "application/xml-dtd", "application/xml-external-parse..." и еще 2
        // Вызовы методов: java.lang.String.equals, java.lang.String.startsWith, java.lang.String.endsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isTextXml(java.lang.String arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "text/xml", "text/xml-external-parsed-entit...", "text/" и еще 1
        // Вызовы методов: java.lang.String.equals, java.lang.String.startsWith, java.lang.String.endsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
