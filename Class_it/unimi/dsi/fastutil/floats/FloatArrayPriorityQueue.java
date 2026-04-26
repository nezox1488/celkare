package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatArrayPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FloatArrayPriorityQueue implements it.unimi.dsi.fastutil.floats.FloatPriorityQueue, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    protected transient float[] array;
    protected int size;
    protected it.unimi.dsi.fastutil.floats.FloatComparator field10;
    protected transient int firstIndex;
    protected transient boolean firstIndexValid;

    // ========== МЕТОДЫ ==========

    public FloatArrayPriorityQueue(int arg0, it.unimi.dsi.fastutil.floats.FloatComparator arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArrayPriorityQueue(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArrayPriorityQueue(it.unimi.dsi.fastutil.floats.FloatComparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArrayPriorityQueue() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArrayPriorityQueue(float[] arg0, int arg1, it.unimi.dsi.fastutil.floats.FloatComparator arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArrayPriorityQueue(float[] arg0, it.unimi.dsi.fastutil.floats.FloatComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArrayPriorityQueue(float[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArrayPriorityQueue(float[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findFirst() {
        // Байткод инструкций: 70
        // Вызовы методов: java.lang.Float.compare, it.unimi.dsi.fastutil.floats.FloatComparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.firstIndexValid, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.firstIndex, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureNonEmpty() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(float arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrays.grow, java.lang.Float.compare, it.unimi.dsi.fastutil.floats.FloatComparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.firstIndexValid, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.c, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.firstIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float dequeueFloat() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.findFirst, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float firstFloat() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.findFirst
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void changed() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.ensureNonEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 7
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.size, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrays.trim
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readFloat
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.array, it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrayPriorityQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
