package io.netty.handler.codec.http.cors;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/cors/CorsConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class CorsConfig {

    // ========== ПОЛЯ ==========
    private final java.util.Set origins;
    private final boolean anyOrigin;
    private final boolean enabled;
    private final java.util.Set exposeHeaders;
    private final boolean allowCredentials;
    private final long maxAge;
    private final java.util.Set allowedRequestMethods;
    private final java.util.Set allowedRequestHeaders;
    private final boolean allowNullOrigin;
    private final java.util.Map preflightHeaders;
    private final boolean shortCircuit;

    // ========== МЕТОДЫ ==========

    CorsConfig(io.netty.handler.codec.http.cors.CorsConfigBuilder arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.Object.<init>, java.util.LinkedHashSet.<init>
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfigBuilder.origins, io.netty.handler.codec.http.cors.CorsConfig.origins, io.netty.handler.codec.http.cors.CorsConfigBuilder.anyOrigin, io.netty.handler.codec.http.cors.CorsConfig.anyOrigin, io.netty.handler.codec.http.cors.CorsConfigBuilder.enabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isCorsSupportEnabled() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfig.enabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isAnyOriginSupported() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfig.anyOrigin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String origin() {
        // Байткод инструкций: 14
        // Строковые константы: "*"
        // Вызовы методов: java.util.Set.isEmpty, java.util.Set.iterator, java.util.Iterator.next
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfig.origins
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set origins() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfig.origins
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isNullOriginAllowed() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfig.allowNullOrigin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set exposedHeaders() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableSet
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfig.exposeHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isCredentialsAllowed() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfig.allowCredentials
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long maxAge() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfig.maxAge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Set allowedRequestMethods() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableSet
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfig.allowedRequestMethods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set allowedRequestHeaders() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableSet
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfig.allowedRequestHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpHeaders preflightResponseHeaders() {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.Map.isEmpty, io.netty.handler.codec.http.DefaultHttpHeaders.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfig.preflightHeaders, io.netty.handler.codec.http.EmptyHttpHeaders.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isShortCircuit() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfig.shortCircuit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isShortCurcuit() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.cors.CorsConfig.isShortCircuit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Object getValue(java.util.concurrent.Callable arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Could not generate value for c..."
        // Вызовы методов: java.util.concurrent.Callable.call, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 55
        // Строковые константы: "[enabled=", ", origins=", ", anyOrigin=" и еще 6
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsConfig.enabled, io.netty.handler.codec.http.cors.CorsConfig.origins, io.netty.handler.codec.http.cors.CorsConfig.anyOrigin, io.netty.handler.codec.http.cors.CorsConfig.exposeHeaders, io.netty.handler.codec.http.cors.CorsConfig.allowCredentials
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.cors.CorsConfig$Builder withAnyOrigin() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.cors.CorsConfig$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.cors.CorsConfig$Builder withOrigin(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "*"
        // Вызовы методов: java.lang.String.equals, io.netty.handler.codec.http.cors.CorsConfig$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.cors.CorsConfig$Builder withOrigins(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.cors.CorsConfig$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
