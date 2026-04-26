package org.apache.http.client.entity;

// Декомпилировано с демаппингом из: org/apache/http/client/entity/LazyDecompressingInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class LazyDecompressingInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private final java.io.InputStream wrappedStream;
    private final org.apache.http.client.entity.DecompressingEntity decompressingEntity;
    private java.io.InputStream wrapperStream;

    // ========== МЕТОДЫ ==========

    public LazyDecompressingInputStream(java.io.InputStream arg0, org.apache.http.client.entity.DecompressingEntity arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.InputStream.<init>
        // Доступ к полям: org.apache.http.client.entity.LazyDecompressingInputStream.wrappedStream, org.apache.http.client.entity.LazyDecompressingInputStream.decompressingEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initWrapper() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.client.entity.DecompressingEntity.decorate
        // Доступ к полям: org.apache.http.client.entity.LazyDecompressingInputStream.wrapperStream, org.apache.http.client.entity.LazyDecompressingInputStream.decompressingEntity, org.apache.http.client.entity.LazyDecompressingInputStream.wrappedStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.client.entity.LazyDecompressingInputStream.initWrapper, java.io.InputStream.read
        // Доступ к полям: org.apache.http.client.entity.LazyDecompressingInputStream.wrapperStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.client.entity.LazyDecompressingInputStream.initWrapper, java.io.InputStream.read
        // Доступ к полям: org.apache.http.client.entity.LazyDecompressingInputStream.wrapperStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.client.entity.LazyDecompressingInputStream.initWrapper, java.io.InputStream.read
        // Доступ к полям: org.apache.http.client.entity.LazyDecompressingInputStream.wrapperStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.client.entity.LazyDecompressingInputStream.initWrapper, java.io.InputStream.skip
        // Доступ к полям: org.apache.http.client.entity.LazyDecompressingInputStream.wrapperStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean markSupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.client.entity.LazyDecompressingInputStream.initWrapper, java.io.InputStream.available
        // Доступ к полям: org.apache.http.client.entity.LazyDecompressingInputStream.wrapperStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: java.io.InputStream.close
        // Доступ к полям: org.apache.http.client.entity.LazyDecompressingInputStream.wrapperStream, org.apache.http.client.entity.LazyDecompressingInputStream.wrappedStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
