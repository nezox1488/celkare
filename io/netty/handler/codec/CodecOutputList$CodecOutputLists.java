package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/CodecOutputList$CodecOutputLists.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class CodecOutputList$CodecOutputLists implements io.netty.handler.codec.CodecOutputList$CodecOutputListRecycler {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.CodecOutputList[] elements;
    private final int mask;
    private int currentIdx;
    private int count;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    CodecOutputList$CodecOutputLists(int arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.MathUtil.safeFindNextPositivePowerOfTwo, io.netty.handler.codec.CodecOutputList.<init>
        // Доступ к полям: io.netty.handler.codec.CodecOutputList$CodecOutputLists.elements, io.netty.handler.codec.CodecOutputList$CodecOutputLists.count, io.netty.handler.codec.CodecOutputList$CodecOutputLists.currentIdx, io.netty.handler.codec.CodecOutputList$CodecOutputLists.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.CodecOutputList getOrCreate() {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.handler.codec.CodecOutputList.access$100, io.netty.handler.codec.CodecOutputList.<init>
        // Доступ к полям: io.netty.handler.codec.CodecOutputList$CodecOutputLists.count, io.netty.handler.codec.CodecOutputList$CodecOutputLists.currentIdx, io.netty.handler.codec.CodecOutputList$CodecOutputLists.mask, io.netty.handler.codec.CodecOutputList$CodecOutputLists.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void recycle(io.netty.handler.codec.CodecOutputList arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.handler.codec.CodecOutputList$CodecOutputLists.currentIdx, io.netty.handler.codec.CodecOutputList$CodecOutputLists.elements, io.netty.handler.codec.CodecOutputList$CodecOutputLists.mask, io.netty.handler.codec.CodecOutputList$CodecOutputLists.count, io.netty.handler.codec.CodecOutputList$CodecOutputLists.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
