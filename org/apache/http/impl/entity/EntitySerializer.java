package org.apache.http.impl.entity;

// Декомпилировано с демаппингом из: org/apache/http/impl/entity/EntitySerializer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class EntitySerializer {

    // ========== ПОЛЯ ==========
    private final org.apache.http.entity.ContentLengthStrategy lenStrategy;

    // ========== МЕТОДЫ ==========

    public EntitySerializer(org.apache.http.entity.ContentLengthStrategy arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Content length strategy"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.entity.EntitySerializer.lenStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.io.OutputStream doSerialize(org.apache.http.io.SessionOutputBuffer arg0, org.apache.http.HttpMessage arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 31
        // Числовые константы: -2, -1
        // Вызовы методов: org.apache.http.entity.ContentLengthStrategy.determineLength, org.apache.http.impl.io.ChunkedOutputStream.<init>, org.apache.http.impl.io.IdentityOutputStream.<init>, org.apache.http.impl.io.ContentLengthOutputStream.<init>
        // Доступ к полям: org.apache.http.impl.entity.EntitySerializer.lenStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void serialize(org.apache.http.io.SessionOutputBuffer arg0, org.apache.http.HttpMessage arg1, org.apache.http.HttpEntity arg2) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 23
        // Строковые константы: "Session output buffer", "HTTP message", "HTTP entity"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.entity.EntitySerializer.doSerialize, org.apache.http.HttpEntity.writeTo, java.io.OutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
