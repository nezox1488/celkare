package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharArrayPriorityQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CharArrayPriorityQueue implements it.unimi.dsi.fastutil.chars.CharPriorityQueue, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    protected transient char[] array;
    protected int size;
    protected it.unimi.dsi.fastutil.chars.CharComparator field10;
    protected transient int firstIndex;
    protected transient boolean firstIndexValid;

    // ========== МЕТОДЫ ==========

    public CharArrayPriorityQueue(int arg0, it.unimi.dsi.fastutil.chars.CharComparator arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.array, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharArrayPriorityQueue(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharArrayPriorityQueue(it.unimi.dsi.fastutil.chars.CharComparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharArrayPriorityQueue() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharArrayPriorityQueue(char[] arg0, int arg1, it.unimi.dsi.fastutil.chars.CharComparator arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.array, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharArrayPriorityQueue(char[] arg0, it.unimi.dsi.fastutil.chars.CharComparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharArrayPriorityQueue(char[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharArrayPriorityQueue(char[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findFirst() {
        // Байткод инструкций: 69
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharComparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.firstIndexValid, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.firstIndex, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.size, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.array, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureNonEmpty() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enqueue(char arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.grow, it.unimi.dsi.fastutil.chars.CharComparator.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.size, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.array, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.firstIndexValid, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.c, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.firstIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char dequeueChar() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.findFirst, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.array, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.size, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char firstChar() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.ensureNonEmpty, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.findFirst
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void changed() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.ensureNonEmpty
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 7
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.size, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.firstIndexValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.trim
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.array, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.chars.CharComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeChar
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.array, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readChar
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.array, it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrayPriorityQueue.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
