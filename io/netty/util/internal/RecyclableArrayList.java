package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/RecyclableArrayList.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class RecyclableArrayList extends java.util.ArrayList {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -8605125654176467947;
    private static final int DEFAULT_INITIAL_CAPACITY = 8;
    private static final io.netty.util.Recycler RECYCLER;
    private boolean insertSinceRecycled;
    private final io.netty.util.Recycler$Handle handle;

    // ========== МЕТОДЫ ==========

    public static io.netty.util.internal.RecyclableArrayList newInstance() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.RecyclableArrayList.newInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.util.internal.RecyclableArrayList newInstance(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.Recycler.get, io.netty.util.internal.RecyclableArrayList.ensureCapacity
        // Доступ к полям: io.netty.util.internal.RecyclableArrayList.RECYCLER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private RecyclableArrayList(io.netty.util.Recycler$Handle arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.RecyclableArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private RecyclableArrayList(io.netty.util.Recycler$Handle arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.ArrayList.<init>
        // Доступ к полям: io.netty.util.internal.RecyclableArrayList.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.util.internal.RecyclableArrayList.checkNullElements, java.util.ArrayList.addAll
        // Доступ к полям: io.netty.util.internal.RecyclableArrayList.insertSinceRecycled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(int arg0, java.util.Collection arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.RecyclableArrayList.checkNullElements, java.util.ArrayList.addAll
        // Доступ к полям: io.netty.util.internal.RecyclableArrayList.insertSinceRecycled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void checkNullElements(java.util.Collection arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "c contains null values", "c contains null values"
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.IllegalArgumentException.<init>, java.util.Collection.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "element"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.ArrayList.add
        // Доступ к полям: io.netty.util.internal.RecyclableArrayList.insertSinceRecycled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void add(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "element"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.ArrayList.add
        // Доступ к полям: io.netty.util.internal.RecyclableArrayList.insertSinceRecycled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object set(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "element"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.ArrayList.set
        // Доступ к полям: io.netty.util.internal.RecyclableArrayList.insertSinceRecycled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean insertSinceRecycled() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.RecyclableArrayList.insertSinceRecycled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean recycle() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.internal.RecyclableArrayList.clear, io.netty.util.Recycler$Handle.recycle
        // Доступ к полям: io.netty.util.internal.RecyclableArrayList.insertSinceRecycled, io.netty.util.internal.RecyclableArrayList.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    RecyclableArrayList(io.netty.util.Recycler$Handle arg0, io.netty.util.internal.RecyclableArrayList$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.RecyclableArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
