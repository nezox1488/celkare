package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongArrayFIFOQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LongArrayFIFOQueue implements it.unimi.dsi.fastutil.longs.LongPriorityQueue, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    public static final int INITIAL_CAPACITY = 4;
    protected transient long[] array;
    protected transient int length;
    protected transient int start;
    protected transient int end;

    // ========== МЕТОДЫ ==========

    public LongArrayFIFOQueue(int arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.array, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongArrayFIFOQueue() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long dequeueLong() {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.reduce
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.start, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.end, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.array, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long dequeueLastLong() {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.reduce
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.start, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.end, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.length, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private final void resize(int arg0, int arg1) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.start, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.end, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.array, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void expand() {
        // Байткод инструкций: 13
        // Числовые константы: 2147483639, 2
        // Вызовы методов: java.lang.Math.min, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.resize
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void reduce() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.size, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.resize
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(long arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.expand
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.array, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.end, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.length, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueueFirst(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.expand
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.start, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.length, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.array, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long firstLong() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.start, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.end, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLong() {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.start, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.end, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.array, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void clear() {
        // Байткод инструкций: 7
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.end, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.size, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.start, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.end, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.array, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 17
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.end, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.start, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.size, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.start, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.array, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 34
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.io.ObjectInputStream.readLong
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.end, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.length, it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
