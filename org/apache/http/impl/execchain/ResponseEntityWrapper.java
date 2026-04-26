package org.apache.http.impl.execchain;

// Декомпилировано с демаппингом из: org/apache/http/impl/execchain/ResponseEntityWrapper.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class ResponseEntityWrapper extends org.apache.http.entity.HttpEntityWrapper implements org.apache.http.conn.EofSensorWatcher {

    // ========== ПОЛЯ ==========
    private final org.apache.http.impl.execchain.ConnectionHolder connReleaseTrigger;

    // ========== МЕТОДЫ ==========

    public ResponseEntityWrapper(org.apache.http.HttpEntity arg0, org.apache.http.impl.execchain.ConnectionHolder arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.entity.HttpEntityWrapper.<init>
        // Доступ к полям: org.apache.http.impl.execchain.ResponseEntityWrapper.connReleaseTrigger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cleanup() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.execchain.ConnectionHolder.abortConnection
        // Доступ к полям: org.apache.http.impl.execchain.ResponseEntityWrapper.connReleaseTrigger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void releaseConnection() throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.http.impl.execchain.ConnectionHolder.isReusable, org.apache.http.impl.execchain.ConnectionHolder.releaseConnection, org.apache.http.impl.execchain.ResponseEntityWrapper.cleanup
        // Доступ к полям: org.apache.http.impl.execchain.ResponseEntityWrapper.connReleaseTrigger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isRepeatable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.io.InputStream getContent() throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.HttpEntity.getContent, org.apache.http.conn.EofSensorInputStream.<init>
        // Доступ к полям: org.apache.http.impl.execchain.ResponseEntityWrapper.wrappedEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void consumeContent() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.execchain.ResponseEntityWrapper.releaseConnection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.http.HttpEntity.writeTo, org.apache.http.impl.execchain.ResponseEntityWrapper.releaseConnection, org.apache.http.impl.execchain.ResponseEntityWrapper.cleanup
        // Доступ к полям: org.apache.http.impl.execchain.ResponseEntityWrapper.wrappedEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean eofDetected(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.InputStream.close, org.apache.http.impl.execchain.ResponseEntityWrapper.releaseConnection, org.apache.http.impl.execchain.ResponseEntityWrapper.cleanup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean streamClosed(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 41
        // Вызовы методов: org.apache.http.impl.execchain.ConnectionHolder.isReleased, java.io.InputStream.close, org.apache.http.impl.execchain.ResponseEntityWrapper.releaseConnection, org.apache.http.impl.execchain.ResponseEntityWrapper.cleanup
        // Доступ к полям: org.apache.http.impl.execchain.ResponseEntityWrapper.connReleaseTrigger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean streamAbort(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.execchain.ResponseEntityWrapper.cleanup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
