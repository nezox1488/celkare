package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2CharMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Reference2CharMap implements it.unimi.dsi.fastutil.objects.Reference2CharFunction, java.util.Map {

    // ========== МЕТОДЫ ==========

    public abstract int size();

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void defaultReturnValue(char arg0);

    public abstract char defaultReturnValue();

    public abstract it.unimi.dsi.fastutil.objects.ObjectSet reference2CharEntrySet();

    public it.unimi.dsi.fastutil.objects.ObjectSet entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.reference2CharEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Character put(java.lang.Object arg0, java.lang.Character arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharFunction.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Character get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharFunction.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Character remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharFunction.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract it.unimi.dsi.fastutil.objects.ReferenceSet keySet();

    public abstract it.unimi.dsi.fastutil.chars.CharCollection values();

    public abstract boolean containsKey(java.lang.Object arg0);

    public abstract boolean containsValue(char arg0);

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Character.charValue, it.unimi.dsi.fastutil.objects.Reference2CharMap.containsValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char getOrDefault(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.getChar, it.unimi.dsi.fastutil.objects.Reference2CharMap.defaultReturnValue, it.unimi.dsi.fastutil.objects.Reference2CharMap.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char putIfAbsent(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.getChar, it.unimi.dsi.fastutil.objects.Reference2CharMap.defaultReturnValue, it.unimi.dsi.fastutil.objects.Reference2CharMap.containsKey, it.unimi.dsi.fastutil.objects.Reference2CharMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean remove(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.getChar, it.unimi.dsi.fastutil.objects.Reference2CharMap.defaultReturnValue, it.unimi.dsi.fastutil.objects.Reference2CharMap.containsKey, it.unimi.dsi.fastutil.objects.Reference2CharMap.removeChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, char arg1, char arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.getChar, it.unimi.dsi.fastutil.objects.Reference2CharMap.defaultReturnValue, it.unimi.dsi.fastutil.objects.Reference2CharMap.containsKey, it.unimi.dsi.fastutil.objects.Reference2CharMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char replace(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.containsKey, it.unimi.dsi.fastutil.objects.Reference2CharMap.put, it.unimi.dsi.fastutil.objects.Reference2CharMap.defaultReturnValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeCharIfAbsent(java.lang.Object arg0, java.util.function.ToIntFunction arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2CharMap.getChar, it.unimi.dsi.fastutil.objects.Reference2CharMap.defaultReturnValue, it.unimi.dsi.fastutil.objects.Reference2CharMap.containsKey, java.util.function.ToIntFunction.applyAsInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeCharIfAbsentPartial(java.lang.Object arg0, it.unimi.dsi.fastutil.objects.Reference2CharFunction arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2CharMap.getChar, it.unimi.dsi.fastutil.objects.Reference2CharMap.defaultReturnValue, it.unimi.dsi.fastutil.objects.Reference2CharMap.containsKey, it.unimi.dsi.fastutil.objects.Reference2CharFunction.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeCharIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 46
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2CharMap.getChar, it.unimi.dsi.fastutil.objects.Reference2CharMap.defaultReturnValue, it.unimi.dsi.fastutil.objects.Reference2CharMap.containsKey, java.lang.Character.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeChar(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 59
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2CharMap.getChar, it.unimi.dsi.fastutil.objects.Reference2CharMap.defaultReturnValue, it.unimi.dsi.fastutil.objects.Reference2CharMap.containsKey, java.lang.Character.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char mergeChar(java.lang.Object arg0, char arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2CharMap.getChar, it.unimi.dsi.fastutil.objects.Reference2CharMap.defaultReturnValue, it.unimi.dsi.fastutil.objects.Reference2CharMap.containsKey, java.lang.Character.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.lang.Character getOrDefault(java.lang.Object arg0, java.lang.Character arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Character putIfAbsent(java.lang.Object arg0, java.lang.Character arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Character arg1, java.lang.Character arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Character replace(java.lang.Object arg0, java.lang.Character arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Character merge(java.lang.Object arg0, java.lang.Character arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.putIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
