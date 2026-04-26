package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/HttpEntityDigester.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class HttpEntityDigester extends java.io.OutputStream {

    // ========== ПОЛЯ ==========
    private final java.security.MessageDigest digester;
    private boolean closed;
    private byte[] digest;

    // ========== МЕТОДЫ ==========

    HttpEntityDigester(java.security.MessageDigest arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.OutputStream.<init>, java.security.MessageDigest.reset
        // Доступ к полям: org.apache.http.impl.auth.HttpEntityDigester.digester
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Строковые константы: "Stream has been already closed"
        // Вызовы методов: java.io.IOException.<init>, java.security.MessageDigest.update
        // Доступ к полям: org.apache.http.impl.auth.HttpEntityDigester.closed, org.apache.http.impl.auth.HttpEntityDigester.digester
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 16
        // Строковые константы: "Stream has been already closed"
        // Вызовы методов: java.io.IOException.<init>, java.security.MessageDigest.update
        // Доступ к полям: org.apache.http.impl.auth.HttpEntityDigester.closed, org.apache.http.impl.auth.HttpEntityDigester.digester
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: java.security.MessageDigest.digest, java.io.OutputStream.close
        // Доступ к полям: org.apache.http.impl.auth.HttpEntityDigester.closed, org.apache.http.impl.auth.HttpEntityDigester.digester, org.apache.http.impl.auth.HttpEntityDigester.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] getDigest() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.auth.HttpEntityDigester.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
