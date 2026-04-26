package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/PemValue.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class PemValue extends io.netty.util.AbstractReferenceCounted implements io.netty.handler.ssl.PemEncoded {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.ByteBuf content;
    private final boolean sensitive;

    // ========== МЕТОДЫ ==========

    public PemValue(io.netty.buffer.ByteBuf arg0, boolean arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "content"
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.ssl.PemValue.content, io.netty.handler.ssl.PemValue.sensitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSensitive() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.PemValue.sensitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.buffer.ByteBuf content() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.ssl.PemValue.refCnt, io.netty.util.IllegalReferenceCountException.<init>
        // Доступ к полям: io.netty.handler.ssl.PemValue.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemValue copy() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.copy, io.netty.handler.ssl.PemValue.replace
        // Доступ к полям: io.netty.handler.ssl.PemValue.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemValue duplicate() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.duplicate, io.netty.handler.ssl.PemValue.replace
        // Доступ к полям: io.netty.handler.ssl.PemValue.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemValue retainedDuplicate() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.retainedDuplicate, io.netty.handler.ssl.PemValue.replace
        // Доступ к полям: io.netty.handler.ssl.PemValue.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemValue replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.PemValue.<init>
        // Доступ к полям: io.netty.handler.ssl.PemValue.sensitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemValue touch() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemValue touch(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.touch
        // Доступ к полям: io.netty.handler.ssl.PemValue.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemValue retain() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemValue retain(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void deallocate() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.ssl.SslUtils.zeroout, io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.ssl.PemValue.sensitive, io.netty.handler.ssl.PemValue.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemValue.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.PemValue.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemValue.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.PemValue.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemEncoded touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.PemValue.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemEncoded touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemValue.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemEncoded retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.PemValue.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemEncoded retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemValue.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemEncoded replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.PemValue.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemEncoded retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemValue.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemEncoded duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemValue.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemEncoded copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemValue.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.PemValue.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemValue.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.PemValue.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemValue.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.PemValue.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemValue.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemValue.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemValue.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
