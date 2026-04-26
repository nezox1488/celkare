package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectArrayFIFOQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ObjectArrayFIFOQueue implements it.unimi.dsi.fastutil.PriorityQueue, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    public static final int INITIAL_CAPACITY = 4;
    protected transient java.lang.Object[] array;
    protected transient int length;
    protected transient int start;
    protected transient int end;

    // ========== МЕТОДЫ ==========

    public ObjectArrayFIFOQueue(int arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "Initial capacity (", ") is negative"
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.array, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectArrayFIFOQueue() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object dequeue() {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.reduce
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.start, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.end, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.array, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object dequeueLast() {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.reduce
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.start, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.end, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.length, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void resize(int arg0, int arg1) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.start, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.end, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.array, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void expand() {
        // Байткод инструкций: 13
        // Числовые константы: 2147483639, 2
        // Вызовы методов: java.lang.Math.min, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.resize
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void reduce() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.size, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.resize
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.expand
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.array, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.end, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.length, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueueFirst(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.expand
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.start, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.length, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.array, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object first() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.start, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.end, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object last() {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.start, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.end, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.array, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.start, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.end, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.array, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.size, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.start, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.end, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.array, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 17
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.end, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.start, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.size, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.start, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.array, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 34
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.io.ObjectInputStream.readObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.end, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.length, it.unimi.dsi.fastutil.objects.ObjectArrayFIFOQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
