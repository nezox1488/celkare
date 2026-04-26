package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/HttpPostMultipartRequestDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpPostMultipartRequestDecoder implements io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http.multipart.HttpDataFactory factory;
    private final io.netty.handler.codec.http.HttpRequest request;
    private java.nio.charset.Charset charset;
    private boolean isLastChunk;
    private final java.util.List bodyListHttpData;
    private final java.util.Map bodyMapHttpData;
    private io.netty.buffer.ByteBuf undecodedChunk;
    private int bodyListHttpDataRank;
    private java.lang.String multipartDataBoundary;
    private java.lang.String multipartMixedBoundary;
    private io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus currentStatus;
    private java.util.Map currentFieldAttributes;
    private io.netty.handler.codec.http.multipart.FileUpload currentFileUpload;
    private io.netty.handler.codec.http.multipart.Attribute currentAttribute;
    private boolean destroyed;
    private int discardThreshold;
    private static final java.lang.String FILENAME_ENCODED;

    // ========== МЕТОДЫ ==========

    public HttpPostMultipartRequestDecoder(io.netty.handler.codec.http.HttpRequest arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 16384
        // Вызовы методов: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.<init>, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpPostMultipartRequestDecoder(io.netty.handler.codec.http.multipart.HttpDataFactory arg0, io.netty.handler.codec.http.HttpRequest arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpPostMultipartRequestDecoder(io.netty.handler.codec.http.multipart.HttpDataFactory arg0, io.netty.handler.codec.http.HttpRequest arg1, java.nio.charset.Charset arg2) {
        // Байткод инструкций: 61
        // Строковые константы: "request", "charset", "factory"
        // Числовые константы: 10485760
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, java.util.TreeMap.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http.HttpRequest.headers и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.bodyListHttpData, io.netty.handler.codec.http.multipart.CaseIgnoringComparator.INSTANCE, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.bodyMapHttpData, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.NOTSTARTED, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.currentStatus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setMultipart(java.lang.String arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder.getMultipartDataBoundary, java.nio.charset.Charset.forName
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.multipartDataBoundary, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.charset, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.HEADERDELIMITER, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.currentStatus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkDestroyed() {
        // Байткод инструкций: 18
        // Строковые константы: " was destroyed already"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.destroyed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isMultipart() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.checkDestroyed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setDiscardThreshold(int arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "discardThreshold"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkPositiveOrZero
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.discardThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDiscardThreshold() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.discardThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List getBodyHttpDatas() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.checkDestroyed, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$NotEnoughDataDecoderException.<init>
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.isLastChunk, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.bodyListHttpData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getBodyHttpDatas(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.checkDestroyed, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$NotEnoughDataDecoderException.<init>, java.util.Map.get
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.isLastChunk, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.bodyMapHttpData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData getBodyHttpData(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.checkDestroyed, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$NotEnoughDataDecoderException.<init>, java.util.Map.get, java.util.List.get
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.isLastChunk, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.bodyMapHttpData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder offer(io.netty.handler.codec.http.HttpContent arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.checkDestroyed, io.netty.handler.codec.http.HttpContent.content, io.netty.buffer.ByteBuf.copy, io.netty.buffer.ByteBuf.writeBytes, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.parseBody
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.undecodedChunk, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.isLastChunk, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.discardThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasNext() {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.checkDestroyed, java.util.List.size, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$EndOfDataDecoderException.<init>, java.util.List.isEmpty
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.currentStatus, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.EPILOGUE, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.bodyListHttpDataRank, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.bodyListHttpData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData next() {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.checkDestroyed, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.hasNext, java.util.List.get
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.bodyListHttpData, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.bodyListHttpDataRank
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData currentPartialHttpData() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.currentFileUpload, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.currentAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void parseBody() {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.parseBodyMultipart
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.currentStatus, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.PREEPILOGUE, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.EPILOGUE, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.isLastChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void addHttpData(io.netty.handler.codec.http.multipart.InterfaceHttpData arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.handler.codec.http.multipart.InterfaceHttpData.getName, java.util.Map.get, java.util.ArrayList.<init>, java.util.Map.put, java.util.List.add
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.bodyMapHttpData, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.bodyListHttpData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void parseBodyMultipart() {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.decodeMultipart, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.addHttpData
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.undecodedChunk, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.currentStatus, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.PREEPILOGUE, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.EPILOGUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.http.multipart.InterfaceHttpData decodeMultipart(io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus arg0) {
        // Байткод инструкций: 221
        // Строковые константы: "Should not be called with the ...", "Should not be called with the ...", "Shouldn't reach here."
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.ordinal, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException.<init>, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.findMultipartDelimiter, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.findMultipartDisposition, java.util.Map.get и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder$1.$SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.multipartDataBoundary, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.DISPOSITION, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.PREEPILOGUE, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.currentFieldAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void skipControlCharacters(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 61
        // Строковые константы: "Access out of bounds"
        // Вызовы методов: io.netty.buffer.ByteBuf.hasArray, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.skipControlCharactersStandard, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$NotEnoughDataDecoderException.<init>, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.<init>, java.lang.Character.isISOControl и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.pos, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.limit, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void skipControlCharactersStandard(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.buffer.ByteBuf.readUnsignedByte, java.lang.Character.isISOControl, java.lang.Character.isWhitespace, io.netty.buffer.ByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.http.multipart.InterfaceHttpData findMultipartDelimiter(java.lang.String arg0, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus arg1, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus arg2) {
        // Байткод инструкций: 92
        // Строковые константы: "--", "No Multipart delimiter found"
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.skipControlCharacters, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.skipOneLine, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.readDelimiter, java.lang.String.equals и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.undecodedChunk, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.currentStatus, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.HEADERDELIMITER, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.currentFieldAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http.multipart.InterfaceHttpData findMultipartDisposition() {
        // Байткод инструкций: 428
        // Строковые константы: "=", "--", "Mixed Multipart found in a pre..." и еще 2
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, java.util.TreeMap.<init>, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.skipOneLine, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.skipControlCharacters, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.readLine и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.undecodedChunk, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.currentStatus, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.DISPOSITION, io.netty.handler.codec.http.multipart.CaseIgnoringComparator.INSTANCE, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.currentFieldAttributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http.multipart.Attribute getContentDispositionAttribute(java.lang.String[] arg0) {
        // Байткод инструкций: 89
        // Строковые константы: "'"
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.cleanString, io.netty.util.AsciiString.contentEquals, java.lang.String.length, java.lang.String.charAt, java.lang.String.substring и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderValues.FILENAME, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.FILENAME_ENCODED, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.factory, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.request
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http.multipart.InterfaceHttpData getFileUpload(java.lang.String arg0) {
        // Байткод инструкций: 247
        // Строковые константы: "TransferEncoding Unknown: ", "application/octet-stream"
        // Вызовы методов: java.util.Map.get, io.netty.handler.codec.http.multipart.Attribute.getValue, java.lang.String.toLowerCase, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException.<init>, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$TransferEncodingMechanism.value и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.currentFieldAttributes, io.netty.handler.codec.http.HttpHeaderNames.CONTENT_TRANSFER_ENCODING, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.charset, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$TransferEncodingMechanism.BIT7, io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void destroy() {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.checkDestroyed, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.cleanFiles, io.netty.buffer.ByteBuf.refCnt, io.netty.buffer.ByteBuf.release, java.util.List.size
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.destroyed, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.undecodedChunk, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.bodyListHttpDataRank, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.bodyListHttpData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cleanFiles() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.checkDestroyed, io.netty.handler.codec.http.multipart.HttpDataFactory.cleanRequestHttpData
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.factory, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.request
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeHttpDataFromClean(io.netty.handler.codec.http.multipart.InterfaceHttpData arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.checkDestroyed, io.netty.handler.codec.http.multipart.HttpDataFactory.removeHttpDataFromClean
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.factory, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.request
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cleanMixedAttributes() {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.currentFieldAttributes, io.netty.handler.codec.http.HttpHeaderValues.CHARSET, io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH, io.netty.handler.codec.http.HttpHeaderNames.CONTENT_TRANSFER_ENCODING, io.netty.handler.codec.http.HttpHeaderNames.CONTENT_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String readLineStandard(io.netty.buffer.ByteBuf arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 77
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.readByte, io.netty.buffer.ByteBuf.getByte и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String readLine(io.netty.buffer.ByteBuf arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 126
        // Вызовы методов: io.netty.buffer.ByteBuf.hasArray, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.readLineStandard, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.<init>, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.Unpooled.buffer и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.pos, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.limit, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String readDelimiterStandard(io.netty.buffer.ByteBuf arg0, java.lang.String arg1) {
        // Байткод инструкций: 177
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, java.lang.StringBuilder.<init>, java.lang.String.length, io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.readByte и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String readDelimiter(io.netty.buffer.ByteBuf arg0, java.lang.String arg1) {
        // Байткод инструкций: 288
        // Вызовы методов: io.netty.buffer.ByteBuf.hasArray, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.readDelimiterStandard, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.<init>, io.netty.buffer.ByteBuf.readerIndex, java.lang.String.length и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.pos, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.limit, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean loadDataMultipartStandard(io.netty.buffer.ByteBuf arg0, java.lang.String arg1, io.netty.handler.codec.http.multipart.HttpData arg2) {
        // Байткод инструкций: 94
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, java.lang.String.length, io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.readByte, java.lang.String.codePointAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean loadDataMultipart(io.netty.buffer.ByteBuf arg0, java.lang.String arg1, io.netty.handler.codec.http.multipart.HttpData arg2) {
        // Байткод инструкций: 123
        // Вызовы методов: io.netty.buffer.ByteBuf.hasArray, io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.loadDataMultipartStandard, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.<init>, io.netty.buffer.ByteBuf.readerIndex, java.lang.String.length и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.pos, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.limit, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.String cleanString(java.lang.String arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.String.charAt, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean skipOneLine() {
        // Байткод инструкций: 69
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.readByte, io.netty.buffer.ByteBuf.readerIndex и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.undecodedChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.String[] splitMultipartHeader(java.lang.String arg0) {
        // Байткод инструкций: 135
        // Строковые константы: "", ","
        // Вызовы методов: java.util.ArrayList.<init>, io.netty.handler.codec.http.multipart.HttpPostBodyUtil.findNonWhitespace, java.lang.String.length, java.lang.String.charAt, java.lang.Character.isWhitespace и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String[] splitMultipartHeaderValues(java.lang.String arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.get, io.netty.util.internal.InternalThreadLocalMap.arrayList, java.lang.String.length, java.lang.String.charAt, java.lang.String.substring и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder offer(io.netty.handler.codec.http.HttpContent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostMultipartRequestDecoder.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
