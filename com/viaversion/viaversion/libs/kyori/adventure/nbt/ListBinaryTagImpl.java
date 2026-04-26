package com.viaversion.viaversion.libs.kyori.adventure.nbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/nbt/ListBinaryTagImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ListBinaryTagImpl extends com.viaversion.viaversion.libs.kyori.adventure.nbt.AbstractBinaryTag implements com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag {

    // ========== ПОЛЯ ==========
    static final com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag EMPTY;
    private final java.util.List tags;
    private final com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType elementType;
    private final int hashCode;

    // ========== МЕТОДЫ ==========

    ListBinaryTagImpl(com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType arg0, java.util.List arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.AbstractBinaryTag.<init>, java.util.Collections.unmodifiableList, java.util.List.hashCode
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.tags, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.elementType, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType elementType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.elementType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.size
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag get(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.get
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag set(int arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag arg1, java.util.function.Consumer arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.edit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag remove(int arg0, java.util.function.Consumer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.edit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag add(com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.noAddEnd, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.mustBeSameType, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.edit
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.elementType, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.END
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag add(java.lang.Iterable arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Collection.isEmpty, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.mustBeSameType, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.edit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void noAddEnd(com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Cannot add a %s to a %s"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.END, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.LIST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType mustBeSameType(java.lang.Iterable arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.mustBeSameType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void mustBeSameType(com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "Trying to add tag of type %s t..."
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag edit(java.util.function.Consumer arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.ArrayList.<init>, java.util.function.Consumer.accept, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.tags, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.elementType, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.END
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream stream() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.stream
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.iterator, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl$1.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.List.forEach
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Spliterators.spliterator
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.equals
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.stream.Stream examinableProperties() {
        // Байткод инструкций: 18
        // Строковые константы: "tags", "type"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.of, java.util.stream.Stream.of
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.tags, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.elementType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object add(java.lang.Iterable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object add(com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$add$3(java.lang.Iterable arg0, java.util.List arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$add$2(com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag arg0, java.util.List arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$remove$1(int arg0, java.util.function.Consumer arg1, java.util.List arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.List.remove, java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$set$0(int arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag arg1, java.util.function.Consumer arg2, java.util.List arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.List.set, java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
