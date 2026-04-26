package io.netty.handler.codec.http.cors;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/cors/CorsConfigBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class CorsConfigBuilder {

    // ========== ПОЛЯ ==========
    final java.util.Set origins;
    final boolean anyOrigin;
    boolean allowNullOrigin;
    boolean enabled;
    boolean allowCredentials;
    final java.util.Set exposeHeaders;
    long maxAge;
    final java.util.Set requestMethods;
    final java.util.Set requestHeaders;
    final java.util.Map preflightHeaders;
    private boolean noPreflightHeaders;
    boolean shortCircuit;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.http.cors.CorsConfigBuilder forAnyOrigin() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.cors.CorsConfigBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.cors.CorsConfigBuilder forOrigin(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "*"
        // Вызовы методов: java.lang.String.equals, io.netty.handler.codec.http.cors.CorsConfigBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.cors.CorsConfigBuilder forOrigins(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.cors.CorsConfigBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    CorsConfigBuilder(java.lang.String[] arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.<init>, java.util.HashMap.<init>, java.util.Arrays.asList, java.util.LinkedHashSet.<init>
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.enabled, io.netty.handler.codec.http.cors.CorsConfigBuilder.exposeHeaders, io.netty.handler.codec.http.cors.CorsConfigBuilder.requestMethods, io.netty.handler.codec.http.cors.CorsConfigBuilder.requestHeaders, io.netty.handler.codec.http.cors.CorsConfigBuilder.preflightHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CorsConfigBuilder() {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.<init>, java.util.HashMap.<init>, java.util.Collections.emptySet
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.enabled, io.netty.handler.codec.http.cors.CorsConfigBuilder.exposeHeaders, io.netty.handler.codec.http.cors.CorsConfigBuilder.requestMethods, io.netty.handler.codec.http.cors.CorsConfigBuilder.requestHeaders, io.netty.handler.codec.http.cors.CorsConfigBuilder.preflightHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.cors.CorsConfigBuilder allowNullOrigin() {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.allowNullOrigin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.cors.CorsConfigBuilder disable() {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.enabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.cors.CorsConfigBuilder exposeHeaders(java.lang.String[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Arrays.asList, java.util.Set.addAll
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.exposeHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.cors.CorsConfigBuilder exposeHeaders(java.lang.CharSequence[] arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.CharSequence.toString, java.util.Set.add
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.exposeHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.cors.CorsConfigBuilder allowCredentials() {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.allowCredentials
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.cors.CorsConfigBuilder maxAge(long arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.maxAge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.cors.CorsConfigBuilder allowedRequestMethods(io.netty.handler.codec.http.HttpMethod[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Arrays.asList, java.util.Set.addAll
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.requestMethods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.cors.CorsConfigBuilder allowedRequestHeaders(java.lang.String[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Arrays.asList, java.util.Set.addAll
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.requestHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.cors.CorsConfigBuilder allowedRequestHeaders(java.lang.CharSequence[] arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.CharSequence.toString, java.util.Set.add
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.requestHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.cors.CorsConfigBuilder preflightResponseHeader(java.lang.CharSequence arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.handler.codec.http.cors.CorsConfigBuilder$ConstantValueGenerator.<init>, java.util.Map.put, java.util.Arrays.asList, io.netty.handler.codec.http.cors.CorsConfigBuilder.preflightResponseHeader
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.preflightHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.cors.CorsConfigBuilder preflightResponseHeader(java.lang.CharSequence arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http.cors.CorsConfigBuilder$ConstantValueGenerator.<init>, java.util.Map.put
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.preflightHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.cors.CorsConfigBuilder preflightResponseHeader(java.lang.CharSequence arg0, java.util.concurrent.Callable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.preflightHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.cors.CorsConfigBuilder noPreflightResponseHeaders() {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.noPreflightHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.cors.CorsConfigBuilder shortCircuit() {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.shortCircuit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.cors.CorsConfig build() {
        // Байткод инструкций: 29
        // Строковые константы: "0"
        // Вызовы методов: java.util.Map.isEmpty, java.util.Map.put, io.netty.handler.codec.http.cors.CorsConfigBuilder$ConstantValueGenerator.<init>, io.netty.handler.codec.http.cors.CorsConfig.<init>
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.preflightHeaders, io.netty.handler.codec.http.cors.CorsConfigBuilder.noPreflightHeaders, io.netty.handler.codec.http.HttpHeaderNames.DATE, io.netty.handler.codec.http.cors.CorsConfigBuilder$DateValueGenerator.INSTANCE, io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
