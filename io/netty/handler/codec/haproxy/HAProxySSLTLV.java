package io.netty.handler.codec.haproxy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/haproxy/HAProxySSLTLV.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class HAProxySSLTLV extends io.netty.handler.codec.haproxy.HAProxyTLV {

    // ========== ПОЛЯ ==========
    private final int verify;
    private final java.util.List tlvs;
    private final byte clientBitField;

    // ========== МЕТОДЫ ==========

    HAProxySSLTLV(int arg0, byte arg1, java.util.List arg2, io.netty.buffer.ByteBuf arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.haproxy.HAProxyTLV.<init>, java.util.Collections.unmodifiableList
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyTLV$Type.PP2_TYPE_SSL, io.netty.handler.codec.haproxy.HAProxySSLTLV.verify, io.netty.handler.codec.haproxy.HAProxySSLTLV.tlvs, io.netty.handler.codec.haproxy.HAProxySSLTLV.clientBitField
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isPP2ClientCertConn() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxySSLTLV.clientBitField
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isPP2ClientSSL() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxySSLTLV.clientBitField
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isPP2ClientCertSess() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxySSLTLV.clientBitField
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int verify() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxySSLTLV.verify
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List encapsulatedTLVs() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxySSLTLV.tlvs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
