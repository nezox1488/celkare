package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/HttpPostBodyUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HttpPostBodyUtil {

    // ========== ПОЛЯ ==========
    public static final int chunkSize = 8096;
    public static final java.lang.String DEFAULT_BINARY_CONTENT_TYPE = "application/octet-stream";
    public static final java.lang.String DEFAULT_TEXT_CONTENT_TYPE = "text/plain";

    // ========== МЕТОДЫ ==========

    private HttpPostBodyUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int findNonWhitespace(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.Character.isWhitespace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int findEndOfString(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.Character.isWhitespace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
