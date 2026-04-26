package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntImmutableList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class IntImmutableList extends com.viaversion.viaversion.libs.fastutil.ints.IntLists$ImmutableListBase implements com.viaversion.viaversion.libs.fastutil.ints.IntList, java.util.RandomAccess, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    static final com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList EMPTY;
    private final int[] instance7;

    // ========== МЕТОДЫ ==========

    public IntImmutableList(int[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLists$ImmutableListBase.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntImmutableList(java.util.Collection arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Collection.isEmpty, java.util.Collection.iterator, com.viaversion.viaversion.libs.fastutil.ints.IntIterators.asIntIterator, com.viaversion.viaversion.libs.fastutil.ints.IntIterators.unwrap, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntImmutableList(com.viaversion.viaversion.libs.fastutil.ints.IntCollection arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.isEmpty, com.viaversion.viaversion.libs.fastutil.ints.IntCollection.iterator, com.viaversion.viaversion.libs.fastutil.ints.IntIterators.unwrap, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntImmutableList(com.viaversion.viaversion.libs.fastutil.ints.IntList arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntList.isEmpty, com.viaversion.viaversion.libs.fastutil.ints.IntList.size, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntList.getElements
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.EMPTY_ARRAY, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntImmutableList(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.<init>, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.EMPTY_ARRAY, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntImmutableList(com.viaversion.viaversion.libs.fastutil.ints.IntIterator arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterator.hasNext, com.viaversion.viaversion.libs.fastutil.ints.IntIterators.unwrap, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList method7() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList method7(int[] arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.of, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList convertTrustedToImmutableList(com.viaversion.viaversion.libs.fastutil.ints.IntArrayList arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.isEmpty, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.of, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.elements, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size, java.util.Arrays.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList toList(java.util.stream.IntStream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.toList, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.convertTrustedToImmutableList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList toListWithExpectedSize(java.util.stream.IntStream arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.toListWithExpectedSize, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.convertTrustedToImmutableList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getInt(int arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "Index (", ") is greater than or equal to ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int indexOf(int arg0) {
        // Байткод инструкций: 24
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(int arg0) {
        // Байткод инструкций: 19
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 10
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void getElements(int arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureOffsetLength, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEach(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int[] toIntArray() {
        // Байткод инструкций: 5
        // Вызовы методов: [I.clone
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int[] toArray(int[] arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.size, java.lang.System.arraycopy
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntListIterator listIterator(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.ensureIndex, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator spliterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntList subList(int arg0, int arg1) {
        // Байткод инструкций: 50
        // Строковые константы: "Start index (", ") is greater than end index (", ")"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.size, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.ensureIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList clone() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.size, java.util.Arrays.equals
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.equals, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$ImmutableSubList.equals, com.viaversion.viaversion.libs.fastutil.ints.IntLists$ImmutableListBase.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.size, java.lang.Integer.compare и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(java.util.List arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.compareTo, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$ImmutableSubList.compareTo, com.viaversion.viaversion.libs.fastutil.ints.IntLists$ImmutableListBase.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List subList(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.subList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int[] access$000(com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
