package org.apache.commons.compress.compressors.pack200;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/pack200/StreamBridge.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

abstract class StreamBridge extends java.io.FilterOutputStream {

    // ========== ПОЛЯ ==========
    private java.io.InputStream input;
    private final java.lang.Object INPUT_LOCK;

    // ========== МЕТОДЫ ==========

    protected StreamBridge(java.io.OutputStream arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.FilterOutputStream.<init>, java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.StreamBridge.INPUT_LOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected StreamBridge() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.StreamBridge.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.io.InputStream getInput() throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.StreamBridge.getInputView
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.StreamBridge.INPUT_LOCK, org.apache.commons.compress.compressors.pack200.StreamBridge.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.io.InputStream getInputView() throws java.io.IOException;

    void stop() throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.StreamBridge.close, java.io.InputStream.close
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.StreamBridge.INPUT_LOCK, org.apache.commons.compress.compressors.pack200.StreamBridge.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
