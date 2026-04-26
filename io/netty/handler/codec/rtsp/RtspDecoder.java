package io.netty.handler.codec.rtsp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/rtsp/RtspDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class RtspDecoder extends io.netty.handler.codec.http.HttpObjectDecoder {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.http.HttpResponseStatus UNKNOWN_STATUS;
    private boolean isDecodingRequest;
    private static final java.util.regex.Pattern versionPattern;
    public static final int DEFAULT_MAX_INITIAL_LINE_LENGTH = 4096;
    public static final int DEFAULT_MAX_HEADER_SIZE = 8192;
    public static final int DEFAULT_MAX_CONTENT_LENGTH = 8192;

    // ========== МЕТОДЫ ==========

    public RtspDecoder() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.rtsp.RtspDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RtspDecoder(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RtspDecoder(int arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.handler.codec.http.HttpMessage createMessage(java.lang.String[] arg0) throws java.lang.Exception {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches, io.netty.handler.codec.rtsp.RtspVersions.valueOf, java.lang.Integer.parseInt, io.netty.handler.codec.http.HttpResponseStatus.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.rtsp.RtspDecoder.versionPattern, io.netty.handler.codec.rtsp.RtspDecoder.isDecodingRequest, io.netty.handler.codec.rtsp.RtspDecoder.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isContentAlwaysEmpty(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.isContentAlwaysEmpty, io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.contains
        // Доступ к полям: io.netty.handler.codec.rtsp.RtspHeaderNames.CONTENT_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.handler.codec.http.HttpMessage createInvalidMessage() {
        // Байткод инструкций: 21
        // Строковые константы: "/bad-request"
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.<init>, io.netty.handler.codec.http.DefaultFullHttpResponse.<init>
        // Доступ к полям: io.netty.handler.codec.rtsp.RtspDecoder.isDecodingRequest, io.netty.handler.codec.rtsp.RtspVersions.RTSP_1_0, io.netty.handler.codec.rtsp.RtspMethods.OPTIONS, io.netty.handler.codec.rtsp.RtspDecoder.validateHeaders, io.netty.handler.codec.rtsp.RtspDecoder.UNKNOWN_STATUS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isDecodingRequest() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.rtsp.RtspDecoder.isDecodingRequest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
