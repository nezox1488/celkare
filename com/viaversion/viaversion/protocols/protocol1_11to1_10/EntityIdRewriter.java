package com.viaversion.viaversion.protocols.protocol1_11to1_10;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_11to1_10/EntityIdRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EntityIdRewriter {

    // ========== ПОЛЯ ==========
    private static final com.google.common.collect.BiMap oldToNewNames;

    // ========== МЕТОДЫ ==========

    public EntityIdRewriter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void toClient(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_11to1_10.EntityIdRewriter.toClient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void toClient(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, boolean arg1) {
        // Байткод инструкций: 34
        // Строковые константы: "id"
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.google.common.collect.BiMap.inverse, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.getValue, com.google.common.collect.BiMap.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.setValue
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_11to1_10.EntityIdRewriter.oldToNewNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void toClientSpawner(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_11to1_10.EntityIdRewriter.toClientSpawner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void toClientSpawner(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, boolean arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "SpawnData"
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.protocols.protocol1_11to1_10.EntityIdRewriter.toClient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void toClientItem(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_11to1_10.EntityIdRewriter.toClientItem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void toClientItem(com.viaversion.viaversion.api.minecraft.item.Item arg0, boolean arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "EntityTag"
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_11to1_10.EntityIdRewriter.hasEntityTag, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.protocols.protocol1_11to1_10.EntityIdRewriter.toClient, com.viaversion.viaversion.api.minecraft.item.Item.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void toServerItem(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_11to1_10.EntityIdRewriter.toServerItem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void toServerItem(com.viaversion.viaversion.api.minecraft.item.Item arg0, boolean arg1) {
        // Байткод инструкций: 45
        // Строковые константы: "EntityTag", "id"
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_11to1_10.EntityIdRewriter.hasEntityTag, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.getValue, com.google.common.collect.BiMap.get
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_11to1_10.EntityIdRewriter.oldToNewNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean hasEntityTag(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "EntityTag", "id"
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
