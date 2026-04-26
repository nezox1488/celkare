package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/HttpPostRequestEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpPostRequestEncoder implements io.netty.handler.stream.ChunkedInput {

    // ========== ПОЛЯ ==========
    private static final java.util.Map$Entry[] percentEncodings;
    private final io.netty.handler.codec.http.multipart.HttpDataFactory factory;
    private final io.netty.handler.codec.http.HttpRequest request;
    private final java.nio.charset.Charset charset;
    private boolean isChunked;
    private final java.util.List bodyListDatas;
    final java.util.List multipartHttpDatas;
    private final boolean isMultipart;
    java.lang.String multipartDataBoundary;
    java.lang.String multipartMixedBoundary;
    private boolean headerFinalized;
    private final io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$EncoderMode encoderMode;
    private boolean isLastChunk;
    private boolean isLastChunkSent;
    private io.netty.handler.codec.http.multipart.FileUpload currentFileUpload;
    private boolean duringMixedMode;
    private long globalBodySize;
    private long globalProgress;
    private java.util.ListIterator iterator;
    private io.netty.buffer.ByteBuf currentBuffer;
    private io.netty.handler.codec.http.multipart.InterfaceHttpData currentData;
    private boolean isKey;

    // ========== МЕТОДЫ ==========

    public HttpPostRequestEncoder(io.netty.handler.codec.http.HttpRequest arg0, boolean arg1) throws io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$ErrorDataEncoderException {
        // Байткод инструкций: 11
        // Числовые константы: 16384
        // Вызовы методов: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.<init>, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$EncoderMode.RFC1738
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpPostRequestEncoder(io.netty.handler.codec.http.multipart.HttpDataFactory arg0, io.netty.handler.codec.http.HttpRequest arg1, boolean arg2) throws io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$ErrorDataEncoderException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$EncoderMode.RFC1738
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpPostRequestEncoder(io.netty.handler.codec.http.multipart.HttpDataFactory arg0, io.netty.handler.codec.http.HttpRequest arg1, boolean arg2, java.nio.charset.Charset arg3, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$EncoderMode arg4) throws io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$ErrorDataEncoderException {
        // Байткод инструкций: 63
        // Строковые константы: "request", "charset", "factory" и еще 1
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http.HttpRequest.method, io.netty.handler.codec.http.HttpMethod.equals, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$ErrorDataEncoderException.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.isKey, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.request, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.charset, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.factory, io.netty.handler.codec.http.HttpMethod.TRACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cleanFiles() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpDataFactory.cleanRequestHttpData
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.factory, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.request
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isMultipart() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.isMultipart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void initDataMultipart() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.getNewMultipartDelimiter
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.multipartDataBoundary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initMixedMultipart() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.getNewMultipartDelimiter
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.multipartMixedBoundary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String getNewMultipartDelimiter() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.PlatformDependent.threadLocalRandom, java.util.Random.nextLong, java.lang.Long.toHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getBodyListAttributes() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.bodyListDatas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBodyHttpDatas(java.util.List arg0) throws io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$ErrorDataEncoderException {
        // Байткод инструкций: 40
        // Строковые константы: "datas"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.List.clear, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.globalBodySize, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.bodyListDatas, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.currentFileUpload, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.duringMixedMode, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.multipartHttpDatas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addBodyAttribute(java.lang.String arg0, java.lang.String arg1) throws io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$ErrorDataEncoderException {
        // Байткод инструкций: 23
        // Строковые константы: "", "name"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http.multipart.HttpDataFactory.createAttribute, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.addBodyHttpData
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.factory, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.request
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addBodyFileUpload(java.lang.String arg0, java.io.File arg1, java.lang.String arg2, boolean arg3) throws io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$ErrorDataEncoderException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.File.getName, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.addBodyFileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addBodyFileUpload(java.lang.String arg0, java.lang.String arg1, java.io.File arg2, java.lang.String arg3, boolean arg4) throws io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$ErrorDataEncoderException {
        // Байткод инструкций: 65
        // Строковые константы: "name", "file", "" и еще 2
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$TransferEncodingMechanism.value, java.io.File.length, io.netty.handler.codec.http.multipart.HttpDataFactory.createFileUpload, io.netty.handler.codec.http.multipart.FileUpload.setContent и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostBodyUtil$TransferEncodingMechanism.BINARY, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.factory, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.request
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addBodyFileUploads(java.lang.String arg0, java.io.File[] arg1, java.lang.String[] arg2, boolean[] arg3) throws io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$ErrorDataEncoderException {
        // Байткод инструкций: 39
        // Строковые константы: "Different array length"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.addBodyFileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addBodyHttpData(io.netty.handler.codec.http.multipart.InterfaceHttpData arg0) throws io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$ErrorDataEncoderException {
        // Байткод инструкций: 781
        // Строковые константы: "Cannot add value once finalize...", "data", "\n--" и еще 64
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$ErrorDataEncoderException.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, java.util.List.add, io.netty.handler.codec.http.multipart.Attribute.getName, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.encodeAttribute и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.headerFinalized, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.bodyListDatas, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.isMultipart, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.charset, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.HttpRequest finalizeRequest() throws io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$ErrorDataEncoderException {
        // Байткод инструкций: 274
        // Строковые константы: "\n--", "--", "\n--" и еще 3
        // Числовые константы: 8096
        // Вызовы методов: io.netty.handler.codec.http.multipart.InternalAttribute.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.http.multipart.InternalAttribute.addValue и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.headerFinalized, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.isMultipart, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.charset, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.duringMixedMode, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.multipartMixedBoundary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isChunked() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.isChunked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String encodeAttribute(java.lang.String arg0, java.nio.charset.Charset arg1) throws io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$ErrorDataEncoderException {
        // Байткод инструкций: 56
        // Строковые константы: ""
        // Вызовы методов: java.nio.charset.Charset.name, java.net.URLEncoder.encode, java.util.Map$Entry.getValue, java.util.Map$Entry.getKey, java.util.regex.Pattern.matcher и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.encoderMode, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$EncoderMode.RFC3986, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.percentEncodings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.buffer.ByteBuf fillByteBuf() {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readRetainedSlice
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.currentBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http.HttpContent encodeNextChunkMultipart(int arg0) throws io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$ErrorDataEncoderException {
        // Байткод инструкций: 87
        // Вызовы методов: io.netty.handler.codec.http.multipart.InternalAttribute.toByteBuf, io.netty.handler.codec.http.multipart.HttpData.getChunk, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$ErrorDataEncoderException.<init>, io.netty.buffer.ByteBuf.capacity, io.netty.buffer.Unpooled.wrappedBuffer и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.currentData, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.currentBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http.HttpContent encodeNextChunkUrlEncoded(int arg0) throws io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$ErrorDataEncoderException {
        // Байткод инструкций: 254
        // Строковые константы: "=", "=", "&"
        // Вызовы методов: io.netty.handler.codec.http.multipart.InterfaceHttpData.getName, java.lang.String.getBytes, io.netty.buffer.Unpooled.wrappedBuffer, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.fillByteBuf и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.currentData, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.isKey, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.currentBuffer, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.HttpContent readChunk(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent readChunk(io.netty.buffer.ByteBufAllocator arg0) throws java.lang.Exception {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.nextChunk, io.netty.handler.codec.http.HttpContent.content, io.netty.buffer.ByteBuf.readableBytes
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.isLastChunkSent, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.globalProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http.HttpContent nextChunk() throws io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$ErrorDataEncoderException {
        // Байткод инструкций: 96
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.calculateRemainingSize, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.fillByteBuf, io.netty.handler.codec.http.DefaultHttpContent.<init>, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.encodeNextChunkMultipart, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.encodeNextChunkUrlEncoded и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.isLastChunk, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.isLastChunkSent, io.netty.handler.codec.http.LastHttpContent.EMPTY_LAST_CONTENT, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.currentData, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.isMultipart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int calculateRemainingSize() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.currentBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private io.netty.handler.codec.http.HttpContent lastChunk() {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpContent.<init>
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.isLastChunk, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.currentBuffer, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.isLastChunkSent, io.netty.handler.codec.http.LastHttpContent.EMPTY_LAST_CONTENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEndOfInput() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.isLastChunkSent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long length() {
        // Байткод инструкций: 13
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.isMultipart, io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.globalBodySize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long progress() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.globalProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Object readChunk(io.netty.buffer.ByteBufAllocator arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object readChunk(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostRequestEncoder.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
