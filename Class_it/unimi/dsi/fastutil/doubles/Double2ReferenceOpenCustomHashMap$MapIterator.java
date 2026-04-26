package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2ReferenceOpenCustomHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Double2ReferenceOpenCustomHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.doubles.DoubleArrayList wrapped;
    final it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Double2ReferenceOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap$MapIterator.pos, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 101
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrayList.getDouble, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap$MapIterator.c, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 113
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.DoubleArrayList.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.doubles.DoubleArrayList.getDouble, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Double2ReferenceOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap arg0, it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceOpenCustomHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
