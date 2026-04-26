package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/Object2ObjectMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Object2ObjectMap implements com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectFunction, java.util.Map {

    // ========== МЕТОДЫ ==========

    public abstract int size();

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void defaultReturnValue(java.lang.Object arg0);

    public abstract java.lang.Object defaultReturnValue();

    public abstract com.viaversion.viaversion.libs.fastutil.objects.ObjectSet object2ObjectEntrySet();

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.object2ObjectEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectFunction.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectFunction.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.fastutil.objects.ObjectSet keySet();

    public abstract com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection values();

    public abstract boolean containsKey(java.lang.Object arg0);

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.object2ObjectEntrySet, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap$FastEntrySet.fastForEach, com.viaversion.viaversion.libs.fastutil.objects.ObjectSet.forEach
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.get, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.defaultReturnValue, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.get, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.defaultReturnValue, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.containsKey, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.get, java.util.Objects.equals, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.defaultReturnValue, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.containsKey, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.get, java.util.Objects.equals, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.defaultReturnValue, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.containsKey, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.containsKey, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.put, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.defaultReturnValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.get, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.defaultReturnValue, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.containsKey, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectFunction.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeObjectIfAbsentPartial(java.lang.Object arg0, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectFunction arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.computeIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.get, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.defaultReturnValue, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.containsKey, java.util.function.BiFunction.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.get, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.defaultReturnValue, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.containsKey, java.util.function.BiFunction.apply и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 49
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.get, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.defaultReturnValue, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.containsKey, java.util.function.BiFunction.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$forEach$0(java.util.function.BiConsumer arg0, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap$Entry arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap$Entry.getKey, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap$Entry.getValue, java.util.function.BiConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
