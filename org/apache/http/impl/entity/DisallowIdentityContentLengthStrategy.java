package org.apache.http.impl.entity;

// Декомпилировано с демаппингом из: org/apache/http/impl/entity/DisallowIdentityContentLengthStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DisallowIdentityContentLengthStrategy implements org.apache.http.entity.ContentLengthStrategy {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.impl.entity.DisallowIdentityContentLengthStrategy INSTANCE;
    private final org.apache.http.entity.ContentLengthStrategy contentLengthStrategy;

    // ========== МЕТОДЫ ==========

    public DisallowIdentityContentLengthStrategy(org.apache.http.entity.ContentLengthStrategy arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.entity.DisallowIdentityContentLengthStrategy.contentLengthStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long determineLength(org.apache.http.HttpMessage arg0) throws org.apache.http.HttpException {
        // Байткод инструкций: 17
        // Строковые константы: "Identity transfer encoding can..."
        // Числовые константы: -1
        // Вызовы методов: org.apache.http.entity.ContentLengthStrategy.determineLength, org.apache.http.ProtocolException.<init>
        // Доступ к полям: org.apache.http.impl.entity.DisallowIdentityContentLengthStrategy.contentLengthStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
