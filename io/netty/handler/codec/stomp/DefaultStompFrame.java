package io.netty.handler.codec.stomp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/stomp/DefaultStompFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultStompFrame extends io.netty.handler.codec.stomp.DefaultStompHeadersSubframe implements io.netty.handler.codec.stomp.StompFrame {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.ByteBuf content;

    // ========== МЕТОДЫ ==========

    public DefaultStompFrame(io.netty.handler.codec.stomp.StompCommand arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.handler.codec.stomp.DefaultStompFrame.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultStompFrame(io.netty.handler.codec.stomp.StompCommand arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultStompFrame(io.netty.handler.codec.stomp.StompCommand arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.stomp.DefaultStompHeaders arg2) {
        // Байткод инструкций: 16
        // Строковые константы: "content"
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompHeadersSubframe.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.stomp.DefaultStompFrame.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf content() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.stomp.DefaultStompFrame.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.StompFrame copy() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.copy, io.netty.handler.codec.stomp.DefaultStompFrame.replace
        // Доступ к полям: io.netty.handler.codec.stomp.DefaultStompFrame.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.StompFrame duplicate() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.duplicate, io.netty.handler.codec.stomp.DefaultStompFrame.replace
        // Доступ к полям: io.netty.handler.codec.stomp.DefaultStompFrame.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.StompFrame retainedDuplicate() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.retainedDuplicate, io.netty.handler.codec.stomp.DefaultStompFrame.replace
        // Доступ к полям: io.netty.handler.codec.stomp.DefaultStompFrame.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.StompFrame replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompHeaders.copy, io.netty.handler.codec.stomp.DefaultStompFrame.<init>
        // Доступ к полям: io.netty.handler.codec.stomp.DefaultStompFrame.command, io.netty.handler.codec.stomp.DefaultStompFrame.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int refCnt() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.refCnt
        // Доступ к полям: io.netty.handler.codec.stomp.DefaultStompFrame.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.stomp.StompFrame retain() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.retain
        // Доступ к полям: io.netty.handler.codec.stomp.DefaultStompFrame.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.StompFrame retain(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.retain
        // Доступ к полям: io.netty.handler.codec.stomp.DefaultStompFrame.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.StompFrame touch() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.touch
        // Доступ к полям: io.netty.handler.codec.stomp.DefaultStompFrame.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.StompFrame touch(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.touch
        // Доступ к полям: io.netty.handler.codec.stomp.DefaultStompFrame.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean release() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.stomp.DefaultStompFrame.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean release(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.stomp.DefaultStompFrame.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 24
        // Строковые константы: "DefaultStompFrame{command=", ", headers=", ", content="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.buffer.ByteBuf.toString, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.stomp.DefaultStompFrame.command, io.netty.handler.codec.stomp.DefaultStompFrame.headers, io.netty.handler.codec.stomp.DefaultStompFrame.content, io.netty.util.CharsetUtil.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.LastStompContentSubframe touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.LastStompContentSubframe touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.LastStompContentSubframe retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.LastStompContentSubframe retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.LastStompContentSubframe replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.LastStompContentSubframe retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.LastStompContentSubframe duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.LastStompContentSubframe copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.StompContentSubframe touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.StompContentSubframe touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.StompContentSubframe retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.StompContentSubframe retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.StompContentSubframe replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.StompContentSubframe retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.StompContentSubframe duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.stomp.StompContentSubframe copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.stomp.DefaultStompFrame.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
