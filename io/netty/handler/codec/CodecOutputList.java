package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/CodecOutputList.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class CodecOutputList extends java.util.AbstractList implements java.util.RandomAccess {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.CodecOutputList$CodecOutputListRecycler NOOP_RECYCLER;
    private static final io.netty.util.concurrent.FastThreadLocal CODEC_OUTPUT_LISTS_POOL;
    private final io.netty.handler.codec.CodecOutputList$CodecOutputListRecycler recycler;
    private int size;
    private java.lang.Object[] array;
    private boolean insertSinceRecycled;

    // ========== МЕТОДЫ ==========

    static io.netty.handler.codec.CodecOutputList newInstance() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocal.get, io.netty.handler.codec.CodecOutputList$CodecOutputLists.getOrCreate
        // Доступ к полям: io.netty.handler.codec.CodecOutputList.CODEC_OUTPUT_LISTS_POOL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private CodecOutputList(io.netty.handler.codec.CodecOutputList$CodecOutputListRecycler arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.AbstractList.<init>
        // Доступ к полям: io.netty.handler.codec.CodecOutputList.recycler, io.netty.handler.codec.CodecOutputList.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.CodecOutputList.checkIndex
        // Доступ к полям: io.netty.handler.codec.CodecOutputList.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.CodecOutputList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "element"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.CodecOutputList.insert, io.netty.handler.codec.CodecOutputList.expandArray
        // Доступ к полям: io.netty.handler.codec.CodecOutputList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object set(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "element"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.CodecOutputList.checkIndex, io.netty.handler.codec.CodecOutputList.insert
        // Доступ к полям: io.netty.handler.codec.CodecOutputList.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void add(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 47
        // Строковые константы: "element"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.CodecOutputList.checkIndex, io.netty.handler.codec.CodecOutputList.expandArray, java.lang.System.arraycopy, io.netty.handler.codec.CodecOutputList.insert
        // Доступ к полям: io.netty.handler.codec.CodecOutputList.size, io.netty.handler.codec.CodecOutputList.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(int arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: io.netty.handler.codec.CodecOutputList.checkIndex, java.lang.System.arraycopy
        // Доступ к полям: io.netty.handler.codec.CodecOutputList.array, io.netty.handler.codec.CodecOutputList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.CodecOutputList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean insertSinceRecycled() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.CodecOutputList.insertSinceRecycled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void recycle() {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.codec.CodecOutputList$CodecOutputListRecycler.recycle
        // Доступ к полям: io.netty.handler.codec.CodecOutputList.size, io.netty.handler.codec.CodecOutputList.array, io.netty.handler.codec.CodecOutputList.insertSinceRecycled, io.netty.handler.codec.CodecOutputList.recycler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object getUnsafe(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.CodecOutputList.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkIndex(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: io.netty.handler.codec.CodecOutputList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void insert(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.handler.codec.CodecOutputList.array, io.netty.handler.codec.CodecOutputList.insertSinceRecycled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void expandArray() {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.OutOfMemoryError.<init>, java.lang.System.arraycopy
        // Доступ к полям: io.netty.handler.codec.CodecOutputList.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CodecOutputList(io.netty.handler.codec.CodecOutputList$CodecOutputListRecycler arg0, int arg1, io.netty.handler.codec.CodecOutputList$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.CodecOutputList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.codec.CodecOutputList$CodecOutputListRecycler access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.CodecOutputList.NOOP_RECYCLER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
