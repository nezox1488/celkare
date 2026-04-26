package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/PemPrivateKey.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class PemPrivateKey extends io.netty.util.AbstractReferenceCounted implements java.security.PrivateKey, io.netty.handler.ssl.PemEncoded {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 7978017465645018936;
    private static final byte[] BEGIN_PRIVATE_KEY;
    private static final byte[] END_PRIVATE_KEY;
    private static final java.lang.String PKCS8_FORMAT = "PKCS#8";
    private final io.netty.buffer.ByteBuf content;

    // ========== МЕТОДЫ ==========

    static io.netty.handler.ssl.PemEncoded toPEM(io.netty.buffer.ByteBufAllocator arg0, boolean arg1, java.security.PrivateKey arg2) {
        // Байткод инструкций: 101
        // Вызовы методов: io.netty.handler.ssl.PemEncoded.retain, java.security.PrivateKey.getEncoded, io.netty.buffer.Unpooled.wrappedBuffer, io.netty.handler.ssl.SslUtils.toBase64, io.netty.buffer.ByteBuf.readableBytes и другие...
        // Доступ к полям: io.netty.handler.ssl.PemPrivateKey.BEGIN_PRIVATE_KEY, io.netty.handler.ssl.PemPrivateKey.END_PRIVATE_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.PemPrivateKey valueOf(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.Unpooled.wrappedBuffer, io.netty.handler.ssl.PemPrivateKey.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.PemPrivateKey valueOf(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private PemPrivateKey(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "content"
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.ssl.PemPrivateKey.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSensitive() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.buffer.ByteBuf content() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.refCnt, io.netty.util.IllegalReferenceCountException.<init>
        // Доступ к полям: io.netty.handler.ssl.PemPrivateKey.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemPrivateKey copy() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.copy, io.netty.handler.ssl.PemPrivateKey.replace
        // Доступ к полям: io.netty.handler.ssl.PemPrivateKey.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemPrivateKey duplicate() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.duplicate, io.netty.handler.ssl.PemPrivateKey.replace
        // Доступ к полям: io.netty.handler.ssl.PemPrivateKey.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemPrivateKey retainedDuplicate() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.retainedDuplicate, io.netty.handler.ssl.PemPrivateKey.replace
        // Доступ к полям: io.netty.handler.ssl.PemPrivateKey.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemPrivateKey replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemPrivateKey touch() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.touch
        // Доступ к полям: io.netty.handler.ssl.PemPrivateKey.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemPrivateKey touch(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.touch
        // Доступ к полям: io.netty.handler.ssl.PemPrivateKey.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemPrivateKey retain() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemPrivateKey retain(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void deallocate() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.SslUtils.zerooutAndRelease
        // Доступ к полям: io.netty.handler.ssl.PemPrivateKey.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] getEncoded() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getAlgorithm() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 2
        // Строковые константы: "PKCS#8"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void destroy() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.refCnt, io.netty.handler.ssl.PemPrivateKey.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDestroyed() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemEncoded touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemEncoded touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemEncoded retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemEncoded retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemEncoded replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemEncoded retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemEncoded duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.PemEncoded copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.PemPrivateKey.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
