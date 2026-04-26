package org.apache.http.impl.entity;

// Декомпилировано с демаппингом из: org/apache/http/impl/entity/EntityDeserializer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class EntityDeserializer {

    // ========== ПОЛЯ ==========
    private final org.apache.http.entity.ContentLengthStrategy lenStrategy;

    // ========== МЕТОДЫ ==========

    public EntityDeserializer(org.apache.http.entity.ContentLengthStrategy arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Content length strategy"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.entity.EntityDeserializer.lenStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.entity.BasicHttpEntity doDeserialize(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.HttpMessage arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 81
        // Строковые константы: "Content-Type", "Content-Encoding"
        // Числовые константы: -2, -1, -1, -1
        // Вызовы методов: org.apache.http.entity.BasicHttpEntity.<init>, org.apache.http.entity.ContentLengthStrategy.determineLength, org.apache.http.entity.BasicHttpEntity.setChunked, org.apache.http.entity.BasicHttpEntity.setContentLength, org.apache.http.impl.io.ChunkedInputStream.<init> и другие...
        // Доступ к полям: org.apache.http.impl.entity.EntityDeserializer.lenStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpEntity deserialize(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.HttpMessage arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 13
        // Строковые константы: "Session input buffer", "HTTP message"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.entity.EntityDeserializer.doDeserialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
