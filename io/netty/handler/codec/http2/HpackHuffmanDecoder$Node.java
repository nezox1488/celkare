package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/HpackHuffmanDecoder$Node.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HpackHuffmanDecoder$Node {

    // ========== ПОЛЯ ==========
    private final int symbol;
    private final int bits;
    private final io.netty.handler.codec.http2.HpackHuffmanDecoder$Node[] children;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    HpackHuffmanDecoder$Node() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.symbol, io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.bits, io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    HpackHuffmanDecoder$Node(int arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.$assertionsDisabled, io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.symbol, io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.bits, io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isTerminal() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$000(io.netty.handler.codec.http2.HpackHuffmanDecoder$Node arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.isTerminal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static io.netty.handler.codec.http2.HpackHuffmanDecoder$Node[] access$100(io.netty.handler.codec.http2.HpackHuffmanDecoder$Node arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$300(io.netty.handler.codec.http2.HpackHuffmanDecoder$Node arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$400(io.netty.handler.codec.http2.HpackHuffmanDecoder$Node arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.HpackHuffmanDecoder$Node.symbol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
