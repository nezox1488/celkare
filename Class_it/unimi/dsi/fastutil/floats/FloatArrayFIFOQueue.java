package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatArrayFIFOQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FloatArrayFIFOQueue implements it.unimi.dsi.fastutil.floats.FloatPriorityQueue, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    public static final int INITIAL_CAPACITY = 4;
    protected transient float[] array;
    protected transient int length;
    protected transient int start;
    protected transient int end;

    // ========== МЕТОДЫ ==========

    public FloatArrayFIFOQueue(int arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArrayFIFOQueue() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatComparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float dequeueFloat() {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.reduce
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.start, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.end, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float dequeueLastFloat() {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.reduce
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.start, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.end, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.length, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private final void resize(int arg0, int arg1) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.start, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.end, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void expand() {
        // Байткод инструкций: 13
        // Числовые константы: 2147483639, 2
        // Вызовы методов: java.lang.Math.min, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.resize
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void reduce() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.size, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.resize
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(float arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.expand
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.end, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.length, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueueFirst(float arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.expand
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.start, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.length, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float firstFloat() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.start, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.end, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float lastFloat() {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.start, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.end, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void clear() {
        // Байткод инструкций: 7
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.end, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.size, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.start, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.end, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 17
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.end, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.start, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.size, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.start, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 34
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.io.ObjectInputStream.readFloat
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.end, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.length, it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayFIFOQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
