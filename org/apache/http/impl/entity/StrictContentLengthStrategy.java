package org.apache.http.impl.entity;

// Декомпилировано с демаппингом из: org/apache/http/impl/entity/StrictContentLengthStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class StrictContentLengthStrategy implements org.apache.http.entity.ContentLengthStrategy {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.impl.entity.StrictContentLengthStrategy INSTANCE;
    private final int implicitLen;

    // ========== МЕТОДЫ ==========

    public StrictContentLengthStrategy(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.entity.StrictContentLengthStrategy.implicitLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StrictContentLengthStrategy() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.entity.StrictContentLengthStrategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long determineLength(org.apache.http.HttpMessage arg0) throws org.apache.http.HttpException {
        // Байткод инструкций: 111
        // Строковые константы: "HTTP message", "Transfer-Encoding", "chunked" и еще 6
        // Числовые константы: -2, -1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpMessage.getFirstHeader, org.apache.http.Header.getValue, java.lang.String.equalsIgnoreCase, org.apache.http.HttpMessage.getProtocolVersion и другие...
        // Доступ к полям: org.apache.http.HttpVersion.HTTP_1_0, org.apache.http.impl.entity.StrictContentLengthStrategy.implicitLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
