package org.apache.http.impl.entity;

// Декомпилировано с демаппингом из: org/apache/http/impl/entity/LaxContentLengthStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class LaxContentLengthStrategy implements org.apache.http.entity.ContentLengthStrategy {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.impl.entity.LaxContentLengthStrategy INSTANCE;
    private final int implicitLen;

    // ========== МЕТОДЫ ==========

    public LaxContentLengthStrategy(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.entity.LaxContentLengthStrategy.implicitLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LaxContentLengthStrategy() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.entity.LaxContentLengthStrategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long determineLength(org.apache.http.HttpMessage arg0) throws org.apache.http.HttpException {
        // Байткод инструкций: 110
        // Строковые константы: "HTTP message", "Transfer-Encoding", "Invalid Transfer-Encoding head..." и еще 4
        // Числовые константы: -1, -2, -1, -1, -1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpMessage.getFirstHeader, org.apache.http.Header.getElements, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.impl.entity.LaxContentLengthStrategy.implicitLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
