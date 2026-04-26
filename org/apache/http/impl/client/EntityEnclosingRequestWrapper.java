package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/EntityEnclosingRequestWrapper.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class EntityEnclosingRequestWrapper extends org.apache.http.impl.client.RequestWrapper implements org.apache.http.HttpEntityEnclosingRequest {

    // ========== ПОЛЯ ==========
    private org.apache.http.HttpEntity entity;
    private boolean consumed;

    // ========== МЕТОДЫ ==========

    public EntityEnclosingRequestWrapper(org.apache.http.HttpEntityEnclosingRequest arg0) throws org.apache.http.ProtocolException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.client.RequestWrapper.<init>, org.apache.http.HttpEntityEnclosingRequest.getEntity, org.apache.http.impl.client.EntityEnclosingRequestWrapper.setEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpEntity getEntity() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.EntityEnclosingRequestWrapper.entity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEntity(org.apache.http.HttpEntity arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.http.impl.client.EntityEnclosingRequestWrapper$EntityWrapper.<init>
        // Доступ к полям: org.apache.http.impl.client.EntityEnclosingRequestWrapper.entity, org.apache.http.impl.client.EntityEnclosingRequestWrapper.consumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean expectContinue() {
        // Байткод инструкций: 17
        // Строковые константы: "Expect", "100-continue"
        // Вызовы методов: org.apache.http.impl.client.EntityEnclosingRequestWrapper.getFirstHeader, org.apache.http.Header.getValue, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isRepeatable() {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.http.HttpEntity.isRepeatable
        // Доступ к полям: org.apache.http.impl.client.EntityEnclosingRequestWrapper.entity, org.apache.http.impl.client.EntityEnclosingRequestWrapper.consumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$002(org.apache.http.impl.client.EntityEnclosingRequestWrapper arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.impl.client.EntityEnclosingRequestWrapper.consumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
