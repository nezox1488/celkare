package org.apache.logging.log4j.core.net.server;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/server/InputStreamLogEventBridge.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class InputStreamLogEventBridge extends org.apache.logging.log4j.core.net.server.AbstractLogEventBridge {

    // ========== ПОЛЯ ==========
    private final int bufferSize;
    private final java.nio.charset.Charset charset;
    private final java.lang.String eventEndMarker;
    private final com.fasterxml.jackson.databind.ObjectReader objectReader;

    // ========== МЕТОДЫ ==========

    public InputStreamLogEventBridge(com.fasterxml.jackson.databind.ObjectMapper arg0, int arg1, java.nio.charset.Charset arg2, java.lang.String arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.core.net.server.AbstractLogEventBridge.<init>, com.fasterxml.jackson.databind.ObjectMapper.readerFor
        // Доступ к полям: org.apache.logging.log4j.core.net.server.InputStreamLogEventBridge.bufferSize, org.apache.logging.log4j.core.net.server.InputStreamLogEventBridge.charset, org.apache.logging.log4j.core.net.server.InputStreamLogEventBridge.eventEndMarker, org.apache.logging.log4j.core.net.server.InputStreamLogEventBridge.objectReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract int[] getEventIndices(java.lang.String arg0, int arg1);

    public void logEvents(java.io.InputStream arg0, org.apache.logging.log4j.core.LogEventListener arg1) throws java.io.IOException {
        // Байткод инструкций: 108
        // Строковые константы: "", ""
        // Вызовы методов: java.io.InputStream.read, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.<init>, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.server.InputStreamLogEventBridge.bufferSize, org.apache.logging.log4j.core.net.server.InputStreamLogEventBridge.charset, org.apache.logging.log4j.core.net.server.InputStreamLogEventBridge.eventEndMarker, org.apache.logging.log4j.core.net.server.InputStreamLogEventBridge.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.logging.log4j.core.impl.Log4jLogEvent unmarshal(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.fasterxml.jackson.databind.ObjectReader.readValue
        // Доступ к полям: org.apache.logging.log4j.core.net.server.InputStreamLogEventBridge.objectReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
