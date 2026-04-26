package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/HttpPostStandardRequestDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpPostStandardRequestDecoder implements io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http.multipart.HttpDataFactory factory;
    private final io.netty.handler.codec.http.HttpRequest request;
    private final java.nio.charset.Charset charset;
    private boolean isLastChunk;
    private final java.util.List bodyListHttpData;
    private final java.util.Map bodyMapHttpData;
    private io.netty.buffer.ByteBuf undecodedChunk;
    private int bodyListHttpDataRank;
    private io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus currentStatus;
    private io.netty.handler.codec.http.multipart.Attribute currentAttribute;
    private boolean destroyed;
    private int discardThreshold;

    // ========== МЕТОДЫ ==========

    public HttpPostStandardRequestDecoder(io.netty.handler.codec.http.HttpRequest arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 16384
        // Вызовы методов: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.<init>, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpPostStandardRequestDecoder(io.netty.handler.codec.http.multipart.HttpDataFactory arg0, io.netty.handler.codec.http.HttpRequest arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpPostStandardRequestDecoder(io.netty.handler.codec.http.multipart.HttpDataFactory arg0, io.netty.handler.codec.http.HttpRequest arg1, java.nio.charset.Charset arg2) {
        // Байткод инструкций: 54
        // Строковые константы: "request", "charset", "factory"
        // Числовые константы: 10485760
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, java.util.TreeMap.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.offer и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.bodyListHttpData, io.netty.handler.codec.http.multipart.CaseIgnoringComparator.INSTANCE, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.bodyMapHttpData, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.NOTSTARTED, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.currentStatus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkDestroyed() {
        // Байткод инструкций: 18
        // Строковые константы: " was destroyed already"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.destroyed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isMultipart() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.checkDestroyed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setDiscardThreshold(int arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "discardThreshold"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkPositiveOrZero
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.discardThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDiscardThreshold() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.discardThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List getBodyHttpDatas() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.checkDestroyed, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$NotEnoughDataDecoderException.<init>
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.isLastChunk, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.bodyListHttpData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getBodyHttpDatas(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.checkDestroyed, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$NotEnoughDataDecoderException.<init>, java.util.Map.get
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.isLastChunk, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.bodyMapHttpData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData getBodyHttpData(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.checkDestroyed, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$NotEnoughDataDecoderException.<init>, java.util.Map.get, java.util.List.get
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.isLastChunk, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.bodyMapHttpData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder offer(io.netty.handler.codec.http.HttpContent arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.checkDestroyed, io.netty.handler.codec.http.HttpContent.content, io.netty.buffer.ByteBuf.copy, io.netty.buffer.ByteBuf.writeBytes, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.parseBody
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.undecodedChunk, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.isLastChunk, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.discardThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasNext() {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.checkDestroyed, java.util.List.size, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$EndOfDataDecoderException.<init>, java.util.List.isEmpty
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.currentStatus, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.EPILOGUE, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.bodyListHttpDataRank, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.bodyListHttpData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData next() {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.checkDestroyed, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.hasNext, java.util.List.get
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.bodyListHttpData, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.bodyListHttpDataRank
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData currentPartialHttpData() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.currentAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void parseBody() {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.parseBodyAttributes
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.currentStatus, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.PREEPILOGUE, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.EPILOGUE, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.isLastChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void addHttpData(io.netty.handler.codec.http.multipart.InterfaceHttpData arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.handler.codec.http.multipart.InterfaceHttpData.getName, java.util.Map.get, java.util.ArrayList.<init>, java.util.Map.put, java.util.List.add
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.bodyMapHttpData, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.bodyListHttpData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void parseBodyAttributesStandard() {
        // Байткод инструкций: 311
        // Строковые константы: "", "Bad end of line"
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.readUnsignedByte, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.ordinal, io.netty.buffer.ByteBuf.toString и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.undecodedChunk, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.currentStatus, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.NOTSTARTED, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.DISPOSITION, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder$1.$SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void parseBodyAttributes() {
        // Байткод инструкций: 371
        // Строковые константы: "", "Bad end of line"
        // Вызовы методов: io.netty.buffer.ByteBuf.hasArray, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.parseBodyAttributesStandard, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.<init>, io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.ordinal и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.undecodedChunk, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.currentStatus, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.NOTSTARTED, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$MultiPartStatus.DISPOSITION, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setFinalBuffer(io.netty.buffer.ByteBuf arg0) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.handler.codec.http.multipart.Attribute.addContent, io.netty.handler.codec.http.multipart.Attribute.getByteBuf, io.netty.buffer.ByteBuf.toString, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.decodeAttribute, io.netty.handler.codec.http.multipart.Attribute.setValue
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.currentAttribute, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String decodeAttribute(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "Bad string: '"
        // Вызовы методов: io.netty.handler.codec.http.QueryStringDecoder.decodeComponent, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.http.multipart.HttpPostRequestDecoder$ErrorDataDecoderException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void destroy() {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.cleanFiles, io.netty.buffer.ByteBuf.refCnt, io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.destroyed, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.undecodedChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cleanFiles() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.checkDestroyed, io.netty.handler.codec.http.multipart.HttpDataFactory.cleanRequestHttpData
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.factory, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.request
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeHttpDataFromClean(io.netty.handler.codec.http.multipart.InterfaceHttpData arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.checkDestroyed, io.netty.handler.codec.http.multipart.HttpDataFactory.removeHttpDataFromClean
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.factory, io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.request
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpPostRequestDecoder offer(io.netty.handler.codec.http.HttpContent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostStandardRequestDecoder.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
