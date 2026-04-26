package io.netty.handler.codec.xml;

// Декомпилировано с демаппингом из: io/netty/handler/codec/xml/XmlDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class XmlDecoder extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private static final com.fasterxml.aalto.AsyncXMLInputFactory XML_INPUT_FACTORY;
    private static final io.netty.handler.codec.xml.XmlDocumentEnd XML_DOCUMENT_END;
    private final com.fasterxml.aalto.AsyncXMLStreamReader streamReader;
    private final com.fasterxml.aalto.AsyncByteArrayFeeder streamFeeder;

    // ========== МЕТОДЫ ==========

    public XmlDecoder() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, com.fasterxml.aalto.AsyncXMLInputFactory.createAsyncForByteArray, com.fasterxml.aalto.AsyncXMLStreamReader.getInputFeeder
        // Доступ к полям: io.netty.handler.codec.xml.XmlDecoder.XML_INPUT_FACTORY, io.netty.handler.codec.xml.XmlDecoder.streamReader, io.netty.handler.codec.xml.XmlDecoder.streamFeeder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 286
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readBytes, com.fasterxml.aalto.AsyncByteArrayFeeder.feedInput, io.netty.buffer.ByteBuf.skipBytes, com.fasterxml.aalto.AsyncByteArrayFeeder.needMoreInput и другие...
        // Доступ к полям: io.netty.handler.codec.xml.XmlDecoder.streamFeeder, io.netty.handler.codec.xml.XmlDecoder.streamReader, io.netty.handler.codec.xml.XmlDecoder.XML_DOCUMENT_END
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
