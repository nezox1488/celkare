package de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_7_6_10to1_8/storage/GameProfileStorage$GameProfile.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GameProfileStorage$GameProfile {

    // ========== ПОЛЯ ==========
    public java.lang.String name;
    public java.lang.String displayName;
    public int ping;
    public java.util.UUID uuid;
    public java.util.List properties;
    public int gamemode;

    // ========== МЕТОДЫ ==========

    public GameProfileStorage$GameProfile(java.util.UUID arg0, java.lang.String arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.GameProfileStorage$GameProfile.properties, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.GameProfileStorage$GameProfile.gamemode, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.GameProfileStorage$GameProfile.name, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.GameProfileStorage$GameProfile.uuid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item getSkull() {
        // Байткод инструкций: 100
        // Строковые константы: "SkullOwner", "Id", "Properties" и еще 4
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.put, java.util.UUID.toString, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.<init> и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.GameProfileStorage$GameProfile.uuid, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.GameProfileStorage$GameProfile.properties, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.GameProfileStorage$Property.name, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.GameProfileStorage$Property.value, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.GameProfileStorage$Property.signature
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayName() {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.String.length, de.gerrygames.viarewind.utils.ChatUtil.removeUnusedColor, com.viaversion.viaversion.util.ChatColorUtil.stripColor, java.lang.String.substring
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.GameProfileStorage$GameProfile.displayName, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.GameProfileStorage$GameProfile.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDisplayName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.GameProfileStorage$GameProfile.displayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
