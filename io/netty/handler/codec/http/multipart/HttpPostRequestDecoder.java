package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/HttpPostRequestDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpPostRequestDecoder implements io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder {

    // ========== ПОЛЯ ==========
    static final int DEFAULT_DISCARD_THRESHOLD = 10485760;
    private final io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder decoder;

    // ========== МЕТОДЫ ==========

    public HttpPostRequestDecoder(io.netty.handler.codec.http.HttpRequest arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 16384
        // Вызовы методов: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.<init>, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpPostRequestDecoder(io.netty.handler.codec.http.multipart.HttpDataFactory arg0, io.netty.handler.codec.http.HttpRequest arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpPostRequestDecoder(io.netty.handler.codec.http.multipart.HttpDataFactory arg0, io.netty.handler.codec.http.HttpRequest arg1, java.nio.charset.Charset arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "factory", "request", "charset"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.isMultipart, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.<init>, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isMultipart(io.netty.handler.codec.http.HttpRequest arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.codec.http.HttpRequest.headers, io.netty.handler.codec.http.HttpHeaders.contains, io.netty.handler.codec.http.HttpHeaders.get, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.getMultipartDataBoundary
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.CONTENT_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected static java.lang.String[] getMultipartDataBoundary(java.lang.String arg0) {
        // Байткод инструкций: 153
        // Строковые константы: "Needs a boundary value", "--", "--"
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.splitHeaderContentType, io.netty.util.AsciiString.toString, java.lang.String.length, java.lang.String.regionMatches, io.netty.util.internal.StringUtil.substringAfter и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderValues.MULTIPART_FORM_DATA, io.netty.handler.codec.http.HttpHeaderValues.BOUNDARY, io.netty.handler.codec.http.HttpHeaderValues.CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isMultipart() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder.isMultipart
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setDiscardThreshold(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder.setDiscardThreshold
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDiscardThreshold() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder.getDiscardThreshold
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List getBodyHttpDatas() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder.getBodyHttpDatas
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getBodyHttpDatas(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder.getBodyHttpDatas
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData getBodyHttpData(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder.getBodyHttpData
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder offer(io.netty.handler.codec.http.HttpContent arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder.offer
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasNext() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder.hasNext
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData next() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder.next
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData currentPartialHttpData() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder.currentPartialHttpData
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void destroy() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder.destroy
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cleanFiles() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder.cleanFiles
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeHttpDataFromClean(io.netty.handler.codec.http.multipart.InterfaceHttpData arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder.removeHttpDataFromClean
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String[] splitHeaderContentType(java.lang.String arg0) {
        // Байткод инструкций: 117
        // Строковые константы: "", "", ""
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostBodyUtil.findNonWhitespace, java.lang.String.indexOf, java.lang.String.charAt, io.netty.handler.codec.http.multipart.HttpPostBodyUtil.findEndOfString, java.lang.String.substring и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
