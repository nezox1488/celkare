package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/DefaultHttpDataFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultHttpDataFactory implements io.netty.handler.codec.http.multipart.HttpDataFactory {

    // ========== ПОЛЯ ==========
    public static final long MINSIZE = 16384;
    public static final long MAXSIZE = -1;
    private final boolean useDisk;
    private final boolean checkSize;
    private long minSize;
    private long maxSize;
    private java.nio.charset.Charset charset;
    private final java.util.Map requestFileDeleteMap;

    // ========== МЕТОДЫ ==========

    public DefaultHttpDataFactory() {
        // Байткод инструкций: 24
        // Числовые константы: -1, 16384
        // Вызовы методов: java.lang.Object.<init>, java.util.IdentityHashMap.<init>, java.util.Collections.synchronizedMap
        // Доступ к полям: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.maxSize, io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.charset, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.requestFileDeleteMap, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.useDisk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpDataFactory(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.<init>
        // Доступ к полям: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpDataFactory(boolean arg0) {
        // Байткод инструкций: 21
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.<init>, java.util.IdentityHashMap.<init>, java.util.Collections.synchronizedMap
        // Доступ к полям: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.maxSize, io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.charset, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.requestFileDeleteMap, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.useDisk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpDataFactory(boolean arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.<init>
        // Доступ к полям: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpDataFactory(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.<init>, java.util.IdentityHashMap.<init>, java.util.Collections.synchronizedMap
        // Доступ к полям: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.maxSize, io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.charset, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.requestFileDeleteMap, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.useDisk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpDataFactory(long arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.<init>
        // Доступ к полям: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMaxLimit(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.maxSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.List getList(io.netty.handler.codec.http.HttpRequest arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Map.get, java.util.ArrayList.<init>, java.util.Map.put
        // Доступ к полям: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.requestFileDeleteMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.Attribute createAttribute(io.netty.handler.codec.http.HttpRequest arg0, java.lang.String arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskAttribute.<init>, io.netty.handler.codec.http.multipart.Attribute.setMaxSize, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.getList, java.util.List.add, io.netty.handler.codec.http.multipart.MixedAttribute.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.useDisk, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.charset, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.maxSize, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.checkSize, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.minSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.Attribute createAttribute(io.netty.handler.codec.http.HttpRequest arg0, java.lang.String arg1, long arg2) {
        // Байткод инструкций: 66
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskAttribute.<init>, io.netty.handler.codec.http.multipart.Attribute.setMaxSize, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.getList, java.util.List.add, io.netty.handler.codec.http.multipart.MixedAttribute.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.useDisk, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.charset, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.maxSize, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.checkSize, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.minSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void checkHttpDataSize(io.netty.handler.codec.http.multipart.HttpData arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Attribute bigger than maxSize ..."
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpData.length, io.netty.handler.codec.http.multipart.HttpData.checkSize, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.multipart.Attribute createAttribute(io.netty.handler.codec.http.HttpRequest arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 102
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskAttribute.<init>, io.netty.handler.codec.http.multipart.Attribute.setMaxSize, io.netty.handler.codec.http.multipart.MixedAttribute.<init>, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.checkHttpDataSize, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.getList и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.useDisk, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.charset, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.maxSize, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.minSize, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.checkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.FileUpload createFileUpload(io.netty.handler.codec.http.HttpRequest arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.nio.charset.Charset arg5, long arg6) {
        // Байткод инструкций: 80
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.<init>, io.netty.handler.codec.http.multipart.FileUpload.setMaxSize, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.checkHttpDataSize, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.getList, java.util.List.add и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.useDisk, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.maxSize, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.checkSize, io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.minSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removeHttpDataFromClean(io.netty.handler.codec.http.HttpRequest arg0, io.netty.handler.codec.http.multipart.InterfaceHttpData arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.Map.get, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Iterator.remove
        // Доступ к полям: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.requestFileDeleteMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cleanRequestHttpData(io.netty.handler.codec.http.HttpRequest arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Map.remove, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.handler.codec.http.multipart.HttpData.release
        // Доступ к полям: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.requestFileDeleteMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cleanAllHttpData() {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue
        // Доступ к полям: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.requestFileDeleteMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cleanRequestHttpDatas(io.netty.handler.codec.http.HttpRequest arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.cleanRequestHttpData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cleanAllHttpDatas() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.DefaultHttpDataFactory.cleanAllHttpData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
