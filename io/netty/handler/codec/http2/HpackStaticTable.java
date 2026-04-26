package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/HpackStaticTable.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HpackStaticTable {

    // ========== ПОЛЯ ==========
    private static final java.util.List STATIC_TABLE;
    private static final io.netty.handler.codec.http2.CharSequenceMap STATIC_INDEX_BY_NAME;
    static final int length;

    // ========== МЕТОДЫ ==========

    private static io.netty.handler.codec.http2.HpackHeaderField newEmptyHeaderField(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.AsciiString.cached, io.netty.handler.codec.http2.HpackHeaderField.<init>
        // Доступ к полям: io.netty.util.AsciiString.EMPTY_STRING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.http2.HpackHeaderField newHeaderField(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.AsciiString.cached, io.netty.handler.codec.http2.HpackHeaderField.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.HpackHeaderField getEntry(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.List.get
        // Доступ к полям: io.netty.handler.codec.http2.HpackStaticTable.STATIC_TABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int getIndex(java.lang.CharSequence arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.CharSequenceMap.get, java.lang.Integer.intValue
        // Доступ к полям: io.netty.handler.codec.http2.HpackStaticTable.STATIC_INDEX_BY_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getIndex(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.handler.codec.http2.HpackStaticTable.getIndex, io.netty.handler.codec.http2.HpackStaticTable.getEntry, io.netty.handler.codec.http2.HpackUtil.equalsConstantTime
        // Доступ к полям: io.netty.handler.codec.http2.HpackStaticTable.length, io.netty.handler.codec.http2.HpackHeaderField.name, io.netty.handler.codec.http2.HpackHeaderField.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static io.netty.handler.codec.http2.CharSequenceMap createMap() {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.List.size, io.netty.handler.codec.UnsupportedValueConverter.instance, io.netty.handler.codec.http2.CharSequenceMap.<init>, io.netty.handler.codec.http2.HpackStaticTable.getEntry, java.lang.Integer.valueOf
        // Доступ к полям: io.netty.handler.codec.http2.HpackStaticTable.STATIC_TABLE, io.netty.handler.codec.http2.HpackHeaderField.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private HpackStaticTable() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
