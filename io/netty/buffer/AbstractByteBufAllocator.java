package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/AbstractByteBufAllocator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractByteBufAllocator implements io.netty.buffer.ByteBufAllocator {

    // ========== ПОЛЯ ==========
    static final int DEFAULT_INITIAL_CAPACITY = 256;
    static final int DEFAULT_MAX_CAPACITY = 2147483647;
    static final int DEFAULT_MAX_COMPONENTS = 16;
    static final int CALCULATE_THRESHOLD = 4194304;
    private final boolean directByDefault;
    private final io.netty.buffer.ByteBuf emptyBuf;

    // ========== МЕТОДЫ ==========

    protected static io.netty.buffer.ByteBuf toLeakAwareBuffer(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.util.ResourceLeakDetector.getLevel, io.netty.util.ResourceLeakDetector$Level.ordinal, io.netty.util.ResourceLeakDetector.track, io.netty.buffer.SimpleLeakAwareByteBuf.<init>, io.netty.buffer.AdvancedLeakAwareByteBuf.<init>
        // Доступ к полям: io.netty.buffer.AbstractByteBufAllocator$1.$SwitchMap$io$netty$util$ResourceLeakDetector$Level, io.netty.buffer.AbstractByteBuf.leakDetector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static io.netty.buffer.CompositeByteBuf toLeakAwareBuffer(io.netty.buffer.CompositeByteBuf arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.util.ResourceLeakDetector.getLevel, io.netty.util.ResourceLeakDetector$Level.ordinal, io.netty.util.ResourceLeakDetector.track, io.netty.buffer.SimpleLeakAwareCompositeByteBuf.<init>, io.netty.buffer.AdvancedLeakAwareCompositeByteBuf.<init>
        // Доступ к полям: io.netty.buffer.AbstractByteBufAllocator$1.$SwitchMap$io$netty$util$ResourceLeakDetector$Level, io.netty.buffer.AbstractByteBuf.leakDetector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected AbstractByteBufAllocator() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractByteBufAllocator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractByteBufAllocator(boolean arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.buffer.EmptyByteBuf.<init>
        // Доступ к полям: io.netty.buffer.AbstractByteBufAllocator.directByDefault, io.netty.buffer.AbstractByteBufAllocator.emptyBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf buffer() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.AbstractByteBufAllocator.directBuffer, io.netty.buffer.AbstractByteBufAllocator.heapBuffer
        // Доступ к полям: io.netty.buffer.AbstractByteBufAllocator.directByDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf buffer(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.AbstractByteBufAllocator.directBuffer, io.netty.buffer.AbstractByteBufAllocator.heapBuffer
        // Доступ к полям: io.netty.buffer.AbstractByteBufAllocator.directByDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf buffer(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.AbstractByteBufAllocator.directBuffer, io.netty.buffer.AbstractByteBufAllocator.heapBuffer
        // Доступ к полям: io.netty.buffer.AbstractByteBufAllocator.directByDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf ioBuffer() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.buffer.AbstractByteBufAllocator.directBuffer, io.netty.buffer.AbstractByteBufAllocator.heapBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf ioBuffer(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.buffer.AbstractByteBufAllocator.directBuffer, io.netty.buffer.AbstractByteBufAllocator.heapBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf ioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.buffer.AbstractByteBufAllocator.directBuffer, io.netty.buffer.AbstractByteBufAllocator.heapBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf heapBuffer() {
        // Байткод инструкций: 5
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.AbstractByteBufAllocator.heapBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf heapBuffer(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.AbstractByteBufAllocator.heapBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf heapBuffer(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBufAllocator.validate, io.netty.buffer.AbstractByteBufAllocator.newHeapBuffer
        // Доступ к полям: io.netty.buffer.AbstractByteBufAllocator.emptyBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf directBuffer() {
        // Байткод инструкций: 5
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.AbstractByteBufAllocator.directBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf directBuffer(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.AbstractByteBufAllocator.directBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf directBuffer(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.AbstractByteBufAllocator.validate, io.netty.buffer.AbstractByteBufAllocator.newDirectBuffer
        // Доступ к полям: io.netty.buffer.AbstractByteBufAllocator.emptyBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf compositeBuffer() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.AbstractByteBufAllocator.compositeDirectBuffer, io.netty.buffer.AbstractByteBufAllocator.compositeHeapBuffer
        // Доступ к полям: io.netty.buffer.AbstractByteBufAllocator.directByDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf compositeBuffer(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.AbstractByteBufAllocator.compositeDirectBuffer, io.netty.buffer.AbstractByteBufAllocator.compositeHeapBuffer
        // Доступ к полям: io.netty.buffer.AbstractByteBufAllocator.directByDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf compositeHeapBuffer() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractByteBufAllocator.compositeHeapBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf compositeHeapBuffer(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.<init>, io.netty.buffer.AbstractByteBufAllocator.toLeakAwareBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf compositeDirectBuffer() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractByteBufAllocator.compositeDirectBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf compositeDirectBuffer(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.<init>, io.netty.buffer.AbstractByteBufAllocator.toLeakAwareBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void validate(int arg0, int arg1) {
        // Байткод инструкций: 40
        // Строковые константы: "initialCapacity: ", " (expected: 0+)", "initialCapacity: %d (expected:..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract io.netty.buffer.ByteBuf newHeapBuffer(int arg0, int arg1);

    protected abstract io.netty.buffer.ByteBuf newDirectBuffer(int arg0, int arg1);

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Строковые константы: "(directByDefault: "
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.buffer.AbstractByteBufAllocator.directByDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int calculateNewCapacity(int arg0, int arg1) {
        // Байткод инструкций: 89
        // Строковые константы: "minNewCapacity: ", " (expected: 0+)", "minNewCapacity: %d (expected: ..."
        // Числовые константы: 4194304, 4194304, 4194304, 4194304, 4194304 и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.Integer.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
