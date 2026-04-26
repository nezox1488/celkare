package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface HttpClientUpgradeHandler$UpgradeCodec {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.CharSequence protocol();

    public abstract java.util.Collection setUpgradeHeaders(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.HttpRequest arg1);

    public abstract void upgradeTo(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.FullHttpResponse arg1) throws java.lang.Exception;

}
