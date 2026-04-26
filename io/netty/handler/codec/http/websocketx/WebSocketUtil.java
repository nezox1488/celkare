package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class WebSocketUtil {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.concurrent.FastThreadLocal MD5;
    private static final io.netty.util.concurrent.FastThreadLocal SHA1;

    // ========== МЕТОДЫ ==========

    static byte[] md5(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketUtil.digest
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketUtil.MD5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] sha1(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketUtil.digest
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketUtil.SHA1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] digest(io.netty.util.concurrent.FastThreadLocal arg0, byte[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocal.get, java.security.MessageDigest.reset, java.security.MessageDigest.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String base64(byte[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.Unpooled.wrappedBuffer, io.netty.handler.codec.base64.Base64.encode, io.netty.buffer.ByteBuf.toString, io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.util.CharsetUtil.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] randomBytes(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketUtil.randomNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int randomNumber(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Math.random
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private WebSocketUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
