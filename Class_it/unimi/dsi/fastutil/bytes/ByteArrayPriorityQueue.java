package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/ByteArrayPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ByteArrayPriorityQueue implements it.unimi.dsi.fastutil.bytes.BytePriorityQueue, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    protected transient byte[] array;
    protected int size;
    protected it.unimi.dsi.fastutil.bytes.ByteComparator field10;
    protected transient int firstIndex;
    protected transient boolean firstIndexValid;

    // ========== МЕТОДЫ ==========

    public ByteArrayPriorityQueue(int arg0, it.unimi.dsi.fastutil.bytes.ByteComparator arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.array, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteArrayPriorityQueue(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteArrayPriorityQueue(it.unimi.dsi.fastutil.bytes.ByteComparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteArrayPriorityQueue() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteArrayPriorityQueue(byte[] arg0, int arg1, it.unimi.dsi.fastutil.bytes.ByteComparator arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.array, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteArrayPriorityQueue(byte[] arg0, it.unimi.dsi.fastutil.bytes.ByteComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteArrayPriorityQueue(byte[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteArrayPriorityQueue(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findFirst() {
        // Байткод инструкций: 69
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteComparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.firstIndexValid, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.firstIndex, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.size, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.array, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureNonEmpty() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(byte arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrays.grow, it.unimi.dsi.fastutil.bytes.ByteComparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.size, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.array, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.firstIndexValid, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.c, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.firstIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte dequeueByte() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.findFirst, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.array, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.size, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte firstByte() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.findFirst
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void changed() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.ensureNonEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 7
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.size, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrays.trim
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.array, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.ByteComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeByte
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.array, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readByte
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.array, it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrayPriorityQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
