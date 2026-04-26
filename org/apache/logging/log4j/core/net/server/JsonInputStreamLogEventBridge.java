package org.apache.logging.log4j.core.net.server;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/server/JsonInputStreamLogEventBridge.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class JsonInputStreamLogEventBridge extends org.apache.logging.log4j.core.net.server.InputStreamLogEventBridge {

    // ========== ПОЛЯ ==========
    private static final int[] END_PAIR;
    private static final char EVENT_END_MARKER = 125;
    private static final char EVENT_START_MARKER = 123;
    private static final char JSON_ESC = 92;
    private static final char JSON_STR_DELIM = 34;
    private static final boolean THREAD_CONTEXT_MAP_AS_LIST = 0;

    // ========== МЕТОДЫ ==========

    public JsonInputStreamLogEventBridge() {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.logging.log4j.core.net.server.JsonInputStreamLogEventBridge.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JsonInputStreamLogEventBridge(int arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.jackson.Log4jJsonObjectMapper.<init>, java.lang.String.valueOf, org.apache.logging.log4j.core.net.server.InputStreamLogEventBridge.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int[] getEventIndices(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.toCharArray и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.server.JsonInputStreamLogEventBridge.END_PAIR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
