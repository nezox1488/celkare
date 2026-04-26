package org.apache.commons.io;

// Декомпилировано с демаппингом из: org/apache/commons/io/IOUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class IOUtils {

    // ========== ПОЛЯ ==========
    public static final int EOF = -1;
    public static final char DIR_SEPARATOR_UNIX = 47;
    public static final char DIR_SEPARATOR_WINDOWS = 92;
    public static final char DIR_SEPARATOR;
    public static final java.lang.String LINE_SEPARATOR_UNIX = "
";
    public static final java.lang.String LINE_SEPARATOR_WINDOWS = "
";
    public static final java.lang.String LINE_SEPARATOR;
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    private static final int SKIP_BUFFER_SIZE = 2048;
    private static char[] SKIP_CHAR_BUFFER;
    private static byte[] SKIP_BYTE_BUFFER;

    // ========== МЕТОДЫ ==========

    public IOUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void close(java.net.URLConnection arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.net.HttpURLConnection.disconnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void closeQuietly(java.io.Reader arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.io.IOUtils.closeQuietly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void closeQuietly(java.io.Writer arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.io.IOUtils.closeQuietly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void closeQuietly(java.io.InputStream arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.io.IOUtils.closeQuietly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void closeQuietly(java.io.OutputStream arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.io.IOUtils.closeQuietly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void closeQuietly(java.io.Closeable arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.Closeable.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void closeQuietly(java.io.Closeable[] arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.commons.io.IOUtils.closeQuietly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void closeQuietly(java.net.Socket arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.net.Socket.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void closeQuietly(java.nio.channels.Selector arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.channels.Selector.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void closeQuietly(java.net.ServerSocket arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.net.ServerSocket.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.io.InputStream toBufferedInputStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.io.output.ByteArrayOutputStream.toBufferedInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.InputStream toBufferedInputStream(java.io.InputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.output.ByteArrayOutputStream.toBufferedInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.BufferedReader toBufferedReader(java.io.Reader arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.BufferedReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.BufferedReader toBufferedReader(java.io.Reader arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.BufferedReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.BufferedReader buffer(java.io.Reader arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.BufferedReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.BufferedReader buffer(java.io.Reader arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.BufferedReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.BufferedWriter buffer(java.io.Writer arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.BufferedWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.BufferedWriter buffer(java.io.Writer arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.BufferedWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.BufferedOutputStream buffer(java.io.OutputStream arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.BufferedOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.BufferedOutputStream buffer(java.io.OutputStream arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.BufferedOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.BufferedInputStream buffer(java.io.InputStream arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.BufferedInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.BufferedInputStream buffer(java.io.InputStream arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.BufferedInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toByteArray(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.io.output.ByteArrayOutputStream.<init>, org.apache.commons.io.IOUtils.copy, org.apache.commons.io.output.ByteArrayOutputStream.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toByteArray(java.io.InputStream arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 22
        // Строковые константы: "Size cannot be greater than In..."
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, org.apache.commons.io.IOUtils.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toByteArray(java.io.InputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 69
        // Строковые константы: "Size must be equal or greater ...", "Unexpected readed size. curren...", ", excepted: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.io.InputStream.read и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toByteArray(java.io.Reader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.IOUtils.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toByteArray(java.io.Reader arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.io.output.ByteArrayOutputStream.<init>, org.apache.commons.io.IOUtils.copy, org.apache.commons.io.output.ByteArrayOutputStream.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toByteArray(java.io.Reader arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toByteArray(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, java.lang.String.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toByteArray(java.net.URI arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.net.URI.toURL, org.apache.commons.io.IOUtils.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toByteArray(java.net.URL arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.net.URL.openConnection, org.apache.commons.io.IOUtils.toByteArray, org.apache.commons.io.IOUtils.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toByteArray(java.net.URLConnection arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.net.URLConnection.getInputStream, org.apache.commons.io.IOUtils.toByteArray, java.io.InputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] toCharArray(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.IOUtils.toCharArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] toCharArray(java.io.InputStream arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.CharArrayWriter.<init>, org.apache.commons.io.IOUtils.copy, java.io.CharArrayWriter.toCharArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] toCharArray(java.io.InputStream arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.toCharArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] toCharArray(java.io.Reader arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.CharArrayWriter.<init>, org.apache.commons.io.IOUtils.copy, java.io.CharArrayWriter.toCharArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.IOUtils.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(java.io.InputStream arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.io.output.StringBuilderWriter.<init>, org.apache.commons.io.IOUtils.copy, org.apache.commons.io.output.StringBuilderWriter.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(java.io.InputStream arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(java.io.Reader arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.io.output.StringBuilderWriter.<init>, org.apache.commons.io.IOUtils.copy, org.apache.commons.io.output.StringBuilderWriter.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(java.net.URI arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.IOUtils.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(java.net.URI arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.net.URI.toURL, org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(java.net.URI arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(java.net.URL arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.IOUtils.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(java.net.URL arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: java.net.URL.openStream, org.apache.commons.io.IOUtils.toString, java.io.InputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(java.net.URL arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(byte[] arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List readLines(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.IOUtils.readLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List readLines(java.io.InputStream arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, java.io.InputStreamReader.<init>, org.apache.commons.io.IOUtils.readLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List readLines(java.io.InputStream arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.readLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List readLines(java.io.Reader arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.commons.io.IOUtils.toBufferedReader, java.util.ArrayList.<init>, java.io.BufferedReader.readLine, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.LineIterator lineIterator(java.io.Reader arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.LineIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.LineIterator lineIterator(java.io.InputStream arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, java.io.InputStreamReader.<init>, org.apache.commons.io.LineIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.LineIterator lineIterator(java.io.InputStream arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.lineIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.InputStream toInputStream(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.IOUtils.toInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.InputStream toInputStream(java.lang.CharSequence arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.CharSequence.toString, org.apache.commons.io.IOUtils.toInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.InputStream toInputStream(java.lang.CharSequence arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.toInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.InputStream toInputStream(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.IOUtils.toInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.InputStream toInputStream(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, java.lang.String.getBytes, java.io.ByteArrayInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.InputStream toInputStream(java.lang.String arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, java.lang.String.getBytes, java.io.ByteArrayInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void write(byte[] arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeChunked(byte[] arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Math.min, java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(byte[] arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.IOUtils.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(byte[] arg0, java.io.Writer arg1, java.nio.charset.Charset arg2) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, java.lang.String.<init>, java.io.Writer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(byte[] arg0, java.io.Writer arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(char[] arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.Writer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeChunked(char[] arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Math.min, java.io.Writer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(char[] arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.IOUtils.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(char[] arg0, java.io.OutputStream arg1, java.nio.charset.Charset arg2) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.String.<init>, org.apache.commons.io.Charsets.toCharset, java.lang.String.getBytes, java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(char[] arg0, java.io.OutputStream arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.lang.CharSequence arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, org.apache.commons.io.IOUtils.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.lang.CharSequence arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.IOUtils.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.lang.CharSequence arg0, java.io.OutputStream arg1, java.nio.charset.Charset arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.CharSequence.toString, org.apache.commons.io.IOUtils.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.lang.CharSequence arg0, java.io.OutputStream arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.lang.String arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.Writer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.lang.String arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.IOUtils.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.lang.String arg0, java.io.OutputStream arg1, java.nio.charset.Charset arg2) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, java.lang.String.getBytes, java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.lang.String arg0, java.io.OutputStream arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.lang.StringBuffer arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.StringBuffer.toString, java.io.Writer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.lang.StringBuffer arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.IOUtils.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.lang.StringBuffer arg0, java.io.OutputStream arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.StringBuffer.toString, org.apache.commons.io.Charsets.toCharset, java.lang.String.getBytes, java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeLines(java.util.Collection arg0, java.lang.String arg1, java.io.OutputStream arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.IOUtils.writeLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeLines(java.util.Collection arg0, java.lang.String arg1, java.io.OutputStream arg2, java.nio.charset.Charset arg3) throws java.io.IOException {
        // Байткод инструкций: 39
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Object.toString
        // Доступ к полям: org.apache.commons.io.IOUtils.LINE_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeLines(java.util.Collection arg0, java.lang.String arg1, java.io.OutputStream arg2, java.lang.String arg3) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.writeLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeLines(java.util.Collection arg0, java.lang.String arg1, java.io.Writer arg2) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Object.toString, java.io.Writer.write
        // Доступ к полям: org.apache.commons.io.IOUtils.LINE_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int copy(java.io.InputStream arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 14
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.commons.io.IOUtils.copyLarge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long copy(java.io.InputStream arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.IOUtils.copyLarge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long copyLarge(java.io.InputStream arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.IOUtils.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long copyLarge(java.io.InputStream arg0, java.io.OutputStream arg1, byte[] arg2) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.InputStream.read, java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long copyLarge(java.io.InputStream arg0, java.io.OutputStream arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.io.IOUtils.copyLarge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long copyLarge(java.io.InputStream arg0, java.io.OutputStream arg1, long arg2, long arg3, byte[] arg4) throws java.io.IOException {
        // Байткод инструкций: 73
        // Вызовы методов: org.apache.commons.io.IOUtils.skipFully, java.io.InputStream.read, java.io.OutputStream.write, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void copy(java.io.InputStream arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.IOUtils.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(java.io.InputStream arg0, java.io.Writer arg1, java.nio.charset.Charset arg2) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, java.io.InputStreamReader.<init>, org.apache.commons.io.IOUtils.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(java.io.InputStream arg0, java.io.Writer arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int copy(java.io.Reader arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 14
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.commons.io.IOUtils.copyLarge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long copyLarge(java.io.Reader arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.IOUtils.copyLarge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long copyLarge(java.io.Reader arg0, java.io.Writer arg1, char[] arg2) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.Reader.read, java.io.Writer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long copyLarge(java.io.Reader arg0, java.io.Writer arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.io.IOUtils.copyLarge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long copyLarge(java.io.Reader arg0, java.io.Writer arg1, long arg2, long arg3, char[] arg4) throws java.io.IOException {
        // Байткод инструкций: 73
        // Вызовы методов: org.apache.commons.io.IOUtils.skipFully, java.io.Reader.read, java.io.Writer.write, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void copy(java.io.Reader arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.IOUtils.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(java.io.Reader arg0, java.io.OutputStream arg1, java.nio.charset.Charset arg2) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, java.io.OutputStreamWriter.<init>, org.apache.commons.io.IOUtils.copy, java.io.OutputStreamWriter.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(java.io.Reader arg0, java.io.OutputStream arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean contentEquals(java.io.InputStream arg0, java.io.InputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 57
        // Вызовы методов: java.io.BufferedInputStream.<init>, java.io.InputStream.read и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean contentEquals(java.io.Reader arg0, java.io.Reader arg1) throws java.io.IOException {
        // Байткод инструкций: 45
        // Вызовы методов: org.apache.commons.io.IOUtils.toBufferedReader, java.io.Reader.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean contentEqualsIgnoreEOL(java.io.Reader arg0, java.io.Reader arg1) throws java.io.IOException {
        // Байткод инструкций: 50
        // Вызовы методов: org.apache.commons.io.IOUtils.toBufferedReader, java.io.BufferedReader.readLine, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long skip(java.io.InputStream arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 56
        // Строковые константы: "Skip count must be non-negativ..."
        // Числовые константы: 2048
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.Math.min и другие...
        // Доступ к полям: org.apache.commons.io.IOUtils.SKIP_BYTE_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long skip(java.nio.channels.ReadableByteChannel arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 61
        // Строковые константы: "Skip count must be non-negativ..."
        // Числовые константы: 2048, 2048
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long skip(java.io.Reader arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 56
        // Строковые константы: "Skip count must be non-negativ..."
        // Числовые константы: 2048
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.Math.min и другие...
        // Доступ к полям: org.apache.commons.io.IOUtils.SKIP_CHAR_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void skipFully(java.io.InputStream arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 43
        // Строковые константы: "Bytes to skip must not be nega...", "Bytes to skip: ", " actual: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, org.apache.commons.io.IOUtils.skip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void skipFully(java.nio.channels.ReadableByteChannel arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 43
        // Строковые константы: "Bytes to skip must not be nega...", "Bytes to skip: ", " actual: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, org.apache.commons.io.IOUtils.skip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void skipFully(java.io.Reader arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 26
        // Строковые константы: "Chars to skip: ", " actual: "
        // Вызовы методов: org.apache.commons.io.IOUtils.skip, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.EOFException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int read(java.io.Reader arg0, char[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 47
        // Строковые константы: "Length must not be negative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.io.Reader.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int read(java.io.Reader arg0, char[] arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.IOUtils.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int read(java.io.InputStream arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 47
        // Строковые константы: "Length must not be negative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.io.InputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int read(java.io.InputStream arg0, byte[] arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.IOUtils.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int read(java.nio.channels.ReadableByteChannel arg0, java.nio.ByteBuffer arg1) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: java.nio.ByteBuffer.remaining, java.nio.channels.ReadableByteChannel.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void readFully(java.io.Reader arg0, char[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 27
        // Строковые константы: "Length to read: ", " actual: "
        // Вызовы методов: org.apache.commons.io.IOUtils.read, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.EOFException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void readFully(java.io.Reader arg0, char[] arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.IOUtils.readFully
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void readFully(java.io.InputStream arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 27
        // Строковые константы: "Length to read: ", " actual: "
        // Вызовы методов: org.apache.commons.io.IOUtils.read, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.EOFException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void readFully(java.io.InputStream arg0, byte[] arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.IOUtils.readFully
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static byte[] readFully(java.io.InputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.io.IOUtils.readFully
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void readFully(java.nio.channels.ReadableByteChannel arg0, java.nio.ByteBuffer arg1) throws java.io.IOException {
        // Байткод инструкций: 28
        // Строковые константы: "Length to read: ", " actual: "
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.apache.commons.io.IOUtils.read, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
