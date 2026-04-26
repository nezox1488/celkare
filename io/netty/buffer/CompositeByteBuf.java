package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/CompositeByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CompositeByteBuf extends io.netty.buffer.AbstractReferenceCountedByteBuf implements java.lang.Iterable {

    // ========== ПОЛЯ ==========
    private static final java.nio.ByteBuffer EMPTY_NIO_BUFFER;
    private static final java.util.Iterator EMPTY_ITERATOR;
    private final io.netty.buffer.ByteBufAllocator alloc;
    private final boolean direct;
    private final io.netty.buffer.CompositeByteBuf$ComponentList components;
    private final int maxNumComponents;
    private boolean freed;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public CompositeByteBuf(io.netty.buffer.ByteBufAllocator arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 25
        // Строковые константы: "alloc"
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.<init>, java.lang.NullPointerException.<init>, io.netty.buffer.CompositeByteBuf.newList
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.alloc, io.netty.buffer.CompositeByteBuf.direct, io.netty.buffer.CompositeByteBuf.maxNumComponents, io.netty.buffer.CompositeByteBuf.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CompositeByteBuf(io.netty.buffer.ByteBufAllocator arg0, boolean arg1, int arg2, io.netty.buffer.ByteBuf[] arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CompositeByteBuf(io.netty.buffer.ByteBufAllocator arg0, boolean arg1, int arg2, io.netty.buffer.ByteBuf[] arg3, int arg4, int arg5) {
        // Байткод инструкций: 59
        // Строковые константы: "alloc", "maxNumComponents: ", " (expected: >= 2)"
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.alloc, io.netty.buffer.CompositeByteBuf.direct, io.netty.buffer.CompositeByteBuf.maxNumComponents, io.netty.buffer.CompositeByteBuf.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CompositeByteBuf(io.netty.buffer.ByteBufAllocator arg0, boolean arg1, int arg2, java.lang.Iterable arg3) {
        // Байткод инструкций: 57
        // Строковые константы: "alloc", "maxNumComponents: ", " (expected: >= 2)"
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.alloc, io.netty.buffer.CompositeByteBuf.direct, io.netty.buffer.CompositeByteBuf.maxNumComponents, io.netty.buffer.CompositeByteBuf.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.buffer.CompositeByteBuf$ComponentList newList(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Math.min, io.netty.buffer.CompositeByteBuf$ComponentList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    CompositeByteBuf(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 16
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.<init>
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.alloc, io.netty.buffer.CompositeByteBuf.direct, io.netty.buffer.CompositeByteBuf.maxNumComponents, io.netty.buffer.CompositeByteBuf.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.CompositeByteBuf addComponent(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf addComponents(io.netty.buffer.ByteBuf[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf addComponents(java.lang.Iterable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf addComponent(int arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf addComponent(boolean arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "buffer"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.CompositeByteBuf.addComponent0, io.netty.buffer.CompositeByteBuf.consolidateIfNeeded
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf addComponents(boolean arg0, io.netty.buffer.ByteBuf[] arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.CompositeByteBuf.addComponents0, io.netty.buffer.CompositeByteBuf.consolidateIfNeeded
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf addComponents(boolean arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.CompositeByteBuf.addComponents0, io.netty.buffer.CompositeByteBuf.consolidateIfNeeded
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf addComponent(boolean arg0, int arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 14
        // Строковые константы: "buffer"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.buffer.CompositeByteBuf.addComponent0, io.netty.buffer.CompositeByteBuf.consolidateIfNeeded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int addComponent0(boolean arg0, int arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 109
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.buffer.CompositeByteBuf.checkComponentIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.order, io.netty.buffer.ByteBuf.slice и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.$assertionsDisabled, java.nio.ByteOrder.BIG_ENDIAN, io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.CompositeByteBuf addComponents(int arg0, io.netty.buffer.ByteBuf[] arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponents0, io.netty.buffer.CompositeByteBuf.consolidateIfNeeded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int addComponents0(boolean arg0, int arg1, io.netty.buffer.ByteBuf[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 95
        // Строковые константы: "buffers"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.buffer.CompositeByteBuf.checkComponentIndex, io.netty.buffer.CompositeByteBuf.addComponent0, io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.ByteBuf.release и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.CompositeByteBuf addComponents(int arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponents0, io.netty.buffer.CompositeByteBuf.consolidateIfNeeded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int addComponents0(boolean arg0, int arg1, java.lang.Iterable arg2) {
        // Байткод инструкций: 121
        // Строковые константы: "buffers"
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.addComponent0, io.netty.util.internal.ObjectUtil.checkNotNull, java.util.ArrayList.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void consolidateIfNeeded() {
        // Байткод инструкций: 64
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.CompositeByteBuf.allocBuffer, io.netty.buffer.ByteBuf.writeBytes, io.netty.buffer.CompositeByteBuf$Component.freeIfNecessary и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf.maxNumComponents, io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkComponentIndex(int arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "cIndex: %d (expected: >= 0 && ..."
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.ensureAccessible, io.netty.buffer.CompositeByteBuf$ComponentList.size, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkComponentIndex(int arg0, int arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "cIndex: %d, numComponents: %d ..."
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.ensureAccessible, io.netty.buffer.CompositeByteBuf$ComponentList.size, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateComponentOffsets(int arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.CompositeByteBuf$ComponentList.get и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.offset, io.netty.buffer.CompositeByteBuf$Component.length, io.netty.buffer.CompositeByteBuf$Component.endOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.CompositeByteBuf removeComponent(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkComponentIndex, io.netty.buffer.CompositeByteBuf$ComponentList.remove, io.netty.buffer.CompositeByteBuf$Component.freeIfNecessary, io.netty.buffer.CompositeByteBuf.updateComponentOffsets
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf removeComponents(int arg0, int arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkComponentIndex, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.CompositeByteBuf$Component.freeIfNecessary, io.netty.buffer.CompositeByteBuf$ComponentList.removeRange, io.netty.buffer.CompositeByteBuf.updateComponentOffsets и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.ensureAccessible, io.netty.buffer.CompositeByteBuf$ComponentList.isEmpty, io.netty.buffer.CompositeByteBuf$CompositeByteBufIterator.<init>
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf.EMPTY_ITERATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List decompose(int arg0, int arg1) {
        // Байткод инструкций: 102
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkIndex, java.util.Collections.emptyList, io.netty.buffer.CompositeByteBuf.toComponentIndex, io.netty.buffer.CompositeByteBuf$ComponentList.size, java.util.ArrayList.<init> и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDirect() {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.ByteBuf.isDirect
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasArray() {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.ByteBuf.hasArray
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte[] array() {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.ByteBuf.array, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.util.internal.EmptyArrays.EMPTY_BYTES, io.netty.buffer.CompositeByteBuf$Component.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int arrayOffset() {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.ByteBuf.arrayOffset, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean hasMemoryAddress() {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.ByteBuf.hasMemoryAddress, io.netty.buffer.CompositeByteBuf$ComponentList.get
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.buffer.CompositeByteBuf$Component.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long memoryAddress() {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.ByteBuf.memoryAddress, io.netty.buffer.CompositeByteBuf$ComponentList.get, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.buffer.CompositeByteBuf$Component.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int capacity() {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.CompositeByteBuf$ComponentList.get
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.endOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.CompositeByteBuf capacity(int arg0) {
        // Байткод инструкций: 147
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkNewCapacity, io.netty.buffer.CompositeByteBuf.capacity, io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.CompositeByteBuf.allocBuffer, io.netty.buffer.ByteBuf.setIndex и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf.maxNumComponents, io.netty.buffer.CompositeByteBuf$Component.length, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufAllocator alloc() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.alloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteOrder order() {
        // Байткод инструкций: 2
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int numComponents() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$ComponentList.size
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int maxNumComponents() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.maxNumComponents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int toComponentIndex(int arg0) {
        // Байткод инструкций: 55
        // Строковые константы: "should not reach here"
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkIndex, io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.CompositeByteBuf$ComponentList.get, java.lang.Error.<init> и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int toByteIndex(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkComponentIndex, io.netty.buffer.CompositeByteBuf$ComponentList.get
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte getByte(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf._getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected byte _getByte(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.getByte
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShort(int arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.getShort, io.netty.buffer.CompositeByteBuf.order, io.netty.buffer.CompositeByteBuf._getByte и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected short _getShortLE(int arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.getShortLE, io.netty.buffer.CompositeByteBuf.order, io.netty.buffer.CompositeByteBuf._getByte и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMedium(int arg0) {
        // Байткод инструкций: 56
        // Числовые константы: 65535, 65535
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.getUnsignedMedium, io.netty.buffer.CompositeByteBuf.order, io.netty.buffer.CompositeByteBuf._getShort, io.netty.buffer.CompositeByteBuf._getByte и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getUnsignedMediumLE(int arg0) {
        // Байткод инструкций: 56
        // Числовые константы: 65535, 65535
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.getUnsignedMediumLE, io.netty.buffer.CompositeByteBuf.order, io.netty.buffer.CompositeByteBuf._getShortLE, io.netty.buffer.CompositeByteBuf._getByte и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getInt(int arg0) {
        // Байткод инструкций: 56
        // Числовые константы: 65535, 65535, 65535, 65535
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.getInt, io.netty.buffer.CompositeByteBuf.order, io.netty.buffer.CompositeByteBuf._getShort и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getIntLE(int arg0) {
        // Байткод инструкций: 56
        // Числовые константы: 65535, 65535, 65535, 65535
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.getIntLE, io.netty.buffer.CompositeByteBuf.order, io.netty.buffer.CompositeByteBuf._getShortLE и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected long _getLong(int arg0) {
        // Байткод инструкций: 60
        // Числовые константы: 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.getLong, io.netty.buffer.CompositeByteBuf.order, io.netty.buffer.CompositeByteBuf._getInt и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected long _getLongLE(int arg0) {
        // Байткод инструкций: 60
        // Числовые константы: 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.getLongLE, io.netty.buffer.CompositeByteBuf.order, io.netty.buffer.CompositeByteBuf._getIntLE и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.buffer.CompositeByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 66
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkDstIndex, io.netty.buffer.CompositeByteBuf.toComponentIndex, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.ByteBuf.capacity, java.lang.Math.min и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 85
        // Вызовы методов: java.nio.ByteBuffer.limit, java.nio.ByteBuffer.remaining, io.netty.buffer.CompositeByteBuf.checkIndex, io.netty.buffer.CompositeByteBuf.toComponentIndex, io.netty.buffer.CompositeByteBuf$ComponentList.get и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 66
        // Вызовы методов: io.netty.buffer.ByteBuf.capacity, io.netty.buffer.CompositeByteBuf.checkDstIndex, io.netty.buffer.CompositeByteBuf.toComponentIndex, io.netty.buffer.CompositeByteBuf$ComponentList.get, java.lang.Math.min и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 31
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.nioBufferCount, io.netty.buffer.CompositeByteBuf.internalNioBuffer, java.nio.channels.GatheringByteChannel.write, io.netty.buffer.CompositeByteBuf.nioBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 58
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.nioBufferCount, io.netty.buffer.CompositeByteBuf.internalNioBuffer, java.nio.channels.FileChannel.write, io.netty.buffer.CompositeByteBuf.nioBuffers и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.CompositeByteBuf getBytes(int arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkIndex, io.netty.buffer.CompositeByteBuf.toComponentIndex, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.ByteBuf.capacity, java.lang.Math.min и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setByte(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.setByte
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setByte(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.CompositeByteBuf setShort(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setShort(int arg0, int arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.setShort, io.netty.buffer.CompositeByteBuf.order, io.netty.buffer.CompositeByteBuf._setByte и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setShortLE(int arg0, int arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.setShortLE, io.netty.buffer.CompositeByteBuf.order, io.netty.buffer.CompositeByteBuf._setByte и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.CompositeByteBuf setMedium(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.setMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setMedium(int arg0, int arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.setMedium, io.netty.buffer.CompositeByteBuf.order, io.netty.buffer.CompositeByteBuf._setShort, io.netty.buffer.CompositeByteBuf._setByte и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setMediumLE(int arg0, int arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.setMediumLE, io.netty.buffer.CompositeByteBuf.order, io.netty.buffer.CompositeByteBuf._setShortLE, io.netty.buffer.CompositeByteBuf._setByte и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.CompositeByteBuf setInt(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setInt(int arg0, int arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.setInt, io.netty.buffer.CompositeByteBuf.order, io.netty.buffer.CompositeByteBuf._setShort и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setIntLE(int arg0, int arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.setIntLE, io.netty.buffer.CompositeByteBuf.order, io.netty.buffer.CompositeByteBuf._setShortLE и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.CompositeByteBuf setLong(int arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void _setLong(int arg0, long arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.setLong, io.netty.buffer.CompositeByteBuf.order, io.netty.buffer.CompositeByteBuf._setInt и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _setLongLE(int arg0, long arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent, io.netty.buffer.ByteBuf.setLongLE, io.netty.buffer.CompositeByteBuf.order, io.netty.buffer.CompositeByteBuf._setIntLE и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.CompositeByteBuf setBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 66
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkSrcIndex, io.netty.buffer.CompositeByteBuf.toComponentIndex, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.ByteBuf.capacity, java.lang.Math.min и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 85
        // Вызовы методов: java.nio.ByteBuffer.limit, java.nio.ByteBuffer.remaining, io.netty.buffer.CompositeByteBuf.checkIndex, io.netty.buffer.CompositeByteBuf.toComponentIndex, io.netty.buffer.CompositeByteBuf$ComponentList.get и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 66
        // Вызовы методов: io.netty.buffer.ByteBuf.capacity, io.netty.buffer.CompositeByteBuf.checkSrcIndex, io.netty.buffer.CompositeByteBuf.toComponentIndex, io.netty.buffer.CompositeByteBuf$ComponentList.get, java.lang.Math.min и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int setBytes(int arg0, java.io.InputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 95
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkIndex, java.io.InputStream.read, io.netty.buffer.CompositeByteBuf.toComponentIndex, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.ByteBuf.capacity и другие...
        // Доступ к полям: io.netty.util.internal.EmptyArrays.EMPTY_BYTES, io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.ScatteringByteChannel arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 99
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkIndex, java.nio.channels.ScatteringByteChannel.read, io.netty.buffer.CompositeByteBuf.toComponentIndex, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.ByteBuf.capacity и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.EMPTY_NIO_BUFFER, io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 104
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkIndex, java.nio.channels.FileChannel.read, io.netty.buffer.CompositeByteBuf.toComponentIndex, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.ByteBuf.capacity и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.EMPTY_NIO_BUFFER, io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf copy(int arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkIndex, io.netty.buffer.CompositeByteBuf.allocBuffer, io.netty.buffer.CompositeByteBuf.toComponentIndex, io.netty.buffer.CompositeByteBuf.copyTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void copyTo(int arg0, int arg1, int arg2, io.netty.buffer.ByteBuf arg3) {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.ByteBuf.capacity, java.lang.Math.min, io.netty.buffer.ByteBuf.getBytes, io.netty.buffer.ByteBuf.writerIndex и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf component(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.internalComponent, io.netty.buffer.ByteBuf.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf componentAtOffset(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.internalComponentAtOffset, io.netty.buffer.ByteBuf.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf internalComponent(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkComponentIndex, io.netty.buffer.CompositeByteBuf$ComponentList.get
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf internalComponentAtOffset(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.findComponent
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$Component.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.buffer.CompositeByteBuf$Component findComponent(int arg0) {
        // Байткод инструкций: 65
        // Строковые константы: "should not reach here"
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkIndex, io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.CompositeByteBuf$ComponentList.get, java.lang.AssertionError.<init>, java.lang.Error.<init> и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.offset, io.netty.buffer.CompositeByteBuf.$assertionsDisabled, io.netty.buffer.CompositeByteBuf$Component.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nioBufferCount() {
        // Байткод инструкций: 46
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.ByteBuf.nioBufferCount
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.nio.ByteBuffer internalNioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.ByteBuf.internalNioBuffer, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf.EMPTY_NIO_BUFFER, io.netty.buffer.CompositeByteBuf$Component.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer nioBuffer(int arg0, int arg1) {
        // Байткод инструкций: 72
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkIndex, io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.ByteBuf.nioBufferCount, io.netty.buffer.ByteBuf.nioBuffer и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf.EMPTY_NIO_BUFFER, io.netty.buffer.CompositeByteBuf$Component.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer[] nioBuffers(int arg0, int arg1) {
        // Байткод инструкций: 97
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkIndex, io.netty.buffer.CompositeByteBuf$ComponentList.size, java.util.ArrayList.<init>, io.netty.buffer.CompositeByteBuf.toComponentIndex, io.netty.buffer.CompositeByteBuf$ComponentList.get и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.EMPTY_NIO_BUFFER, io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.buf, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf consolidate() {
        // Байткод инструкций: 66
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.ensureAccessible, io.netty.buffer.CompositeByteBuf.numComponents, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.CompositeByteBuf.allocBuffer, io.netty.buffer.ByteBuf.writeBytes и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf consolidate(int arg0, int arg1) {
        // Байткод инструкций: 81
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.checkComponentIndex, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.CompositeByteBuf.allocBuffer, io.netty.buffer.ByteBuf.writeBytes, io.netty.buffer.CompositeByteBuf$Component.freeIfNecessary и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.endOffset, io.netty.buffer.CompositeByteBuf$Component.offset, io.netty.buffer.CompositeByteBuf$Component.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf discardReadComponents() {
        // Байткод инструкций: 103
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.ensureAccessible, io.netty.buffer.CompositeByteBuf.readerIndex, io.netty.buffer.CompositeByteBuf.writerIndex, io.netty.buffer.CompositeByteBuf.capacity, io.netty.buffer.CompositeByteBuf$ComponentList.size и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf discardReadBytes() {
        // Байткод инструкций: 129
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.ensureAccessible, io.netty.buffer.CompositeByteBuf.readerIndex, io.netty.buffer.CompositeByteBuf.writerIndex, io.netty.buffer.CompositeByteBuf.capacity, io.netty.buffer.CompositeByteBuf$ComponentList.size и другие...
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components, io.netty.buffer.CompositeByteBuf$Component.offset, io.netty.buffer.CompositeByteBuf$Component.length, io.netty.buffer.CompositeByteBuf$Component.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.buffer.ByteBuf allocBuffer(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.alloc, io.netty.buffer.ByteBufAllocator.directBuffer, io.netty.buffer.ByteBufAllocator.heapBuffer
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.direct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 26
        // Строковые константы: ", components="
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.toString, java.lang.String.length, java.lang.String.substring, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf readerIndex(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writerIndex(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setIndex(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.setIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf clear() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf markReaderIndex() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.markReaderIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf resetReaderIndex() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.resetReaderIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf markWriterIndex() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.markWriterIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf resetWriterIndex() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.resetWriterIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf ensureWritable(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.ensureWritable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf getBytes(int arg0, byte[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setBoolean(int arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.setBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setChar(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.setChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setFloat(int arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.setFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setDouble(int arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.setDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setBytes(int arg0, byte[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf setZero(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.setZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf readBytes(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf readBytes(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf readBytes(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf readBytes(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf readBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf readBytes(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf readBytes(java.io.OutputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf skipBytes(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.skipBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeBoolean(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.writeBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeByte(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.writeByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeShort(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeMedium(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.writeMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeInt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.writeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeLong(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.writeLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeChar(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.writeChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeFloat(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.writeFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeDouble(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.writeDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeBytes(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeBytes(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeBytes(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeBytes(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeBytes(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf writeZero(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.writeZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf retain(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf retain() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.AbstractReferenceCountedByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf touch() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf touch(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer[] nioBuffers() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readerIndex, io.netty.buffer.CompositeByteBuf.readableBytes, io.netty.buffer.CompositeByteBuf.nioBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf discardSomeReadBytes() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.discardReadComponents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void deallocate() {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$ComponentList.size, io.netty.buffer.CompositeByteBuf$ComponentList.get, io.netty.buffer.CompositeByteBuf$Component.freeIfNecessary
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.freed, io.netty.buffer.CompositeByteBuf.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf unwrap() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeZero(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeDouble(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeFloat(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeChar(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeLong(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeInt(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeMedium(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeShort(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeByte(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writeBoolean(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writeBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf skipBytes(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.skipBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(java.io.OutputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readBytes(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setZero(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setDouble(int arg0, double arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setLong(int arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setFloat(int arg0, float arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setInt(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setMedium(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setMedium
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setChar(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setShort(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBoolean(int arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setByte(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf ensureWritable(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.ensureWritable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf discardSomeReadBytes() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.discardSomeReadBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf discardReadBytes() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.discardReadBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf resetWriterIndex() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.resetWriterIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf markWriterIndex() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.markWriterIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf resetReaderIndex() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.resetReaderIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf markReaderIndex() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.markReaderIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf clear() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setIndex(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf writerIndex(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.writerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readerIndex(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.setBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf capacity(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.buffer.CompositeByteBuf$ComponentList access$100(io.netty.buffer.CompositeByteBuf arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.CompositeByteBuf.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
