package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpHeaderDateFormat.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class HttpHeaderDateFormat extends java.text.SimpleDateFormat {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -925286159755905325;
    private final java.text.SimpleDateFormat format1;
    private final java.text.SimpleDateFormat format2;
    private static final io.netty.util.concurrent.FastThreadLocal dateFormatThreadLocal;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.http.HttpHeaderDateFormat get() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocal.get
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderDateFormat.dateFormatThreadLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private HttpHeaderDateFormat() {
        // Байткод инструкций: 19
        // Строковые константы: "E, dd MMM yyyy HH:mm:ss z", "GMT"
        // Вызовы методов: java.text.SimpleDateFormat.<init>, io.netty.handler.codec.http.HttpHeaderDateFormat$HttpHeaderDateFormatObsolete1.<init>, io.netty.handler.codec.http.HttpHeaderDateFormat$HttpHeaderDateFormatObsolete2.<init>, java.util.TimeZone.getTimeZone, io.netty.handler.codec.http.HttpHeaderDateFormat.setTimeZone
        // Доступ к полям: java.util.Locale.ENGLISH, io.netty.handler.codec.http.HttpHeaderDateFormat.format1, io.netty.handler.codec.http.HttpHeaderDateFormat.format2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Date parse(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.text.SimpleDateFormat.parse
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderDateFormat.format1, io.netty.handler.codec.http.HttpHeaderDateFormat.format2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    HttpHeaderDateFormat(io.netty.handler.codec.http.HttpHeaderDateFormat$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpHeaderDateFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
