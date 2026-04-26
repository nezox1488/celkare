package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/AbstractHttpData.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractHttpData extends io.netty.util.AbstractReferenceCounted implements io.netty.handler.codec.http.multipart.HttpData {

    // ========== ПОЛЯ ==========
    private static final java.util.regex.Pattern STRIP_PATTERN;
    private static final java.util.regex.Pattern REPLACE_PATTERN;
    private final java.lang.String name;
    protected long definedSize;
    protected long size;
    private java.nio.charset.Charset charset;
    private boolean completed;
    private long maxSize;

    // ========== МЕТОДЫ ==========

    protected AbstractHttpData(java.lang.String arg0, java.nio.charset.Charset arg1, long arg2) {
        // Байткод инструкций: 50
        // Строковые константы: "name", " ", "" и еще 1
        // Числовые константы: -1
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.<init>, java.lang.NullPointerException.<init>, java.util.regex.Pattern.matcher, java.util.regex.Matcher.replaceAll, java.lang.String.isEmpty
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET, io.netty.handler.codec.http.multipart.AbstractHttpData.charset, io.netty.handler.codec.http.multipart.AbstractHttpData.maxSize, io.netty.handler.codec.http.multipart.AbstractHttpData.REPLACE_PATTERN, io.netty.handler.codec.http.multipart.AbstractHttpData.STRIP_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getMaxSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractHttpData.maxSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setMaxSize(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractHttpData.maxSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkSize(long arg0) throws java.io.IOException {
        // Байткод инструкций: 17
        // Строковые константы: "Size exceed allowed maximum ca..."
        // Вызовы методов: java.io.IOException.<init>
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractHttpData.maxSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractHttpData.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isCompleted() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractHttpData.completed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void setCompleted() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractHttpData.completed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.nio.charset.Charset getCharset() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractHttpData.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCharset(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "charset"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractHttpData.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long length() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractHttpData.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long definedLength() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractHttpData.definedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.buffer.ByteBuf content() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractHttpData.getByteBuf, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void deallocate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractHttpData.delete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.multipart.HttpData retain() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData retain(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract io.netty.handler.codec.http.multipart.HttpData touch();

    public abstract io.netty.handler.codec.http.multipart.HttpData touch(java.lang.Object arg0);

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractHttpData.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractHttpData.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractHttpData.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractHttpData.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractHttpData.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractHttpData.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
