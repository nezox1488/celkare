package de.gerrygames.viarewind.replacement;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/replacement/ReplacementRegistry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ReplacementRegistry {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap itemReplacements;
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap blockReplacements;

    // ========== МЕТОДЫ ==========

    public ReplacementRegistry() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>
        // Доступ к полям: de.gerrygames.viarewind.replacement.ReplacementRegistry.itemReplacements, de.gerrygames.viarewind.replacement.ReplacementRegistry.blockReplacements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerItem(int arg0, de.gerrygames.viarewind.replacement.Replacement arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: de.gerrygames.viarewind.replacement.ReplacementRegistry.registerItem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerBlock(int arg0, de.gerrygames.viarewind.replacement.Replacement arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: de.gerrygames.viarewind.replacement.ReplacementRegistry.registerBlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerItemBlock(int arg0, de.gerrygames.viarewind.replacement.Replacement arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: de.gerrygames.viarewind.replacement.ReplacementRegistry.registerItemBlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerItem(int arg0, int arg1, de.gerrygames.viarewind.replacement.Replacement arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: de.gerrygames.viarewind.replacement.ReplacementRegistry.combine, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.put
        // Доступ к полям: de.gerrygames.viarewind.replacement.ReplacementRegistry.itemReplacements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerBlock(int arg0, int arg1, de.gerrygames.viarewind.replacement.Replacement arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: de.gerrygames.viarewind.replacement.ReplacementRegistry.combine, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.put
        // Доступ к полям: de.gerrygames.viarewind.replacement.ReplacementRegistry.blockReplacements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerItemBlock(int arg0, int arg1, de.gerrygames.viarewind.replacement.Replacement arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: de.gerrygames.viarewind.replacement.ReplacementRegistry.registerItem, de.gerrygames.viarewind.replacement.ReplacementRegistry.registerBlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item replace(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.api.minecraft.item.Item.data, de.gerrygames.viarewind.replacement.ReplacementRegistry.combine, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, de.gerrygames.viarewind.replacement.Replacement.replace
        // Доступ к полям: de.gerrygames.viarewind.replacement.ReplacementRegistry.itemReplacements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public de.gerrygames.viarewind.replacement.Replacement replace(int arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: de.gerrygames.viarewind.replacement.ReplacementRegistry.combine, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get
        // Доступ к полям: de.gerrygames.viarewind.replacement.ReplacementRegistry.blockReplacements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int combine(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Числовые константы: 65535
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
