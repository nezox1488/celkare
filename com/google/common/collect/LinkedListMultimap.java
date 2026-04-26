package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/LinkedListMultimap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LinkedListMultimap extends com.google.common.collect.AbstractMultimap implements com.google.common.collect.ListMultimap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private transient com.google.common.collect.LinkedListMultimap$Node head;
    private transient com.google.common.collect.LinkedListMultimap$Node tail;
    private transient java.util.Map keyToKeyList;
    private transient int size;
    private transient int modCount;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.LinkedListMultimap create() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.LinkedListMultimap create(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.LinkedListMultimap create(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    LinkedListMultimap() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.AbstractMultimap.<init>, com.google.common.collect.Maps.newHashMap
        // Доступ к полям: com.google.common.collect.LinkedListMultimap.keyToKeyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private LinkedListMultimap(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.AbstractMultimap.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.google.common.collect.LinkedListMultimap.keyToKeyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private LinkedListMultimap(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.Multimap.keySet, java.util.Set.size, com.google.common.collect.LinkedListMultimap.<init>, com.google.common.collect.LinkedListMultimap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.google.common.collect.LinkedListMultimap$Node addNode(java.lang.Object arg0, java.lang.Object arg1, com.google.common.collect.LinkedListMultimap$Node arg2) {
        // Байткод инструкций: 164
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$Node.<init>, com.google.common.collect.LinkedListMultimap$KeyList.<init>, java.util.Map.put, java.util.Map.get и другие...
        // Доступ к полям: com.google.common.collect.LinkedListMultimap.head, com.google.common.collect.LinkedListMultimap.tail, com.google.common.collect.LinkedListMultimap.keyToKeyList, com.google.common.collect.LinkedListMultimap.modCount, com.google.common.collect.LinkedListMultimap$Node.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void removeNode(com.google.common.collect.LinkedListMultimap$Node arg0) {
        // Байткод инструкций: 104
        // Вызовы методов: java.util.Map.remove, java.util.Map.get и другие...
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$Node.previous, com.google.common.collect.LinkedListMultimap$Node.next, com.google.common.collect.LinkedListMultimap.head, com.google.common.collect.LinkedListMultimap.tail, com.google.common.collect.LinkedListMultimap$Node.previousSibling
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void removeAllNodes(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.<init>, com.google.common.collect.Iterators.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void checkElement(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedListMultimap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.google.common.collect.LinkedListMultimap.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: com.google.common.collect.LinkedListMultimap.keyToKeyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.values, java.util.List.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.addNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List replaceValues(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.getCopy, com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.<init>, java.lang.Iterable.iterator, java.util.ListIterator.hasNext, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List getCopy(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$ValueForKeyIterator.<init>, com.google.common.collect.Lists.newArrayList, java.util.Collections.unmodifiableList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List removeAll(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.getCopy, com.google.common.collect.LinkedListMultimap.removeAllNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: com.google.common.collect.LinkedListMultimap.head, com.google.common.collect.LinkedListMultimap.tail, com.google.common.collect.LinkedListMultimap.keyToKeyList, com.google.common.collect.LinkedListMultimap.size, com.google.common.collect.LinkedListMultimap.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List get(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Set createKeySet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$1KeySetImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List values() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMultimap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.List createValues() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$1ValuesImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List entries() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMultimap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.List createEntries() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$1EntriesImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 5
        // Строковые константы: "should never be called"
        // Вызовы методов: java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Map createAsMap() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Multimaps$AsMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, com.google.common.collect.LinkedListMultimap.size, java.io.ObjectOutputStream.writeInt, com.google.common.collect.LinkedListMultimap.entries, java.util.List.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 29
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.google.common.collect.Maps.newLinkedHashMap, java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readObject, com.google.common.collect.LinkedListMultimap.put
        // Доступ к полям: com.google.common.collect.LinkedListMultimap.keyToKeyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMultimap.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMultimap.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMultimap.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map asMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMultimap.asMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection createValues() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.createValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset keys() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMultimap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMultimap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection createEntries() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.createEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection entries() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection replaceValues(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.replaceValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean putAll(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMultimap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAll(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractMultimap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractMultimap.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsEntry(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractMultimap.containsEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Collection get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection removeAll(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.removeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(com.google.common.collect.LinkedListMultimap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedListMultimap.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.google.common.collect.LinkedListMultimap$Node access$100(com.google.common.collect.LinkedListMultimap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedListMultimap.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.LinkedListMultimap$Node access$200(com.google.common.collect.LinkedListMultimap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedListMultimap.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$300(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.checkElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$400(com.google.common.collect.LinkedListMultimap arg0, com.google.common.collect.LinkedListMultimap$Node arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.removeNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$500(com.google.common.collect.LinkedListMultimap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.removeAllNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Map access$600(com.google.common.collect.LinkedListMultimap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedListMultimap.keyToKeyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.LinkedListMultimap$Node access$700(com.google.common.collect.LinkedListMultimap arg0, java.lang.Object arg1, java.lang.Object arg2, com.google.common.collect.LinkedListMultimap$Node arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.addNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$900(com.google.common.collect.LinkedListMultimap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedListMultimap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
