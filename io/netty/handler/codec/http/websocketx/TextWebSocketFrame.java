package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/TextWebSocketFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class TextWebSocketFrame extends io.netty.handler.codec.http.websocketx.WebSocketFrame {

    // ========== МЕТОДЫ ==========

    public TextWebSocketFrame() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.handler.codec.http.websocketx.WebSocketFrame.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TextWebSocketFrame(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.fromText, io.netty.handler.codec.http.websocketx.WebSocketFrame.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TextWebSocketFrame(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TextWebSocketFrame(boolean arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.fromText, io.netty.handler.codec.http.websocketx.WebSocketFrame.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.buffer.ByteBuf fromText(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.String.isEmpty, io.netty.buffer.Unpooled.copiedBuffer
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.util.CharsetUtil.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public TextWebSocketFrame(boolean arg0, int arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String text() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.content, io.netty.buffer.ByteBuf.toString
        // Доступ к полям: io.netty.util.CharsetUtil.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.TextWebSocketFrame copy() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.TextWebSocketFrame duplicate() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.TextWebSocketFrame retainedDuplicate() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.TextWebSocketFrame replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.isFinalFragment, io.netty.handler.codec.http.websocketx.TextWebSocketFrame.rsv, io.netty.handler.codec.http.websocketx.TextWebSocketFrame.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.TextWebSocketFrame retain() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.TextWebSocketFrame retain(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.TextWebSocketFrame touch() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.TextWebSocketFrame touch(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.WebSocketFrame touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.WebSocketFrame touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.WebSocketFrame retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.WebSocketFrame retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.WebSocketFrame replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.WebSocketFrame retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.WebSocketFrame duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.WebSocketFrame copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.websocketx.TextWebSocketFrame.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
