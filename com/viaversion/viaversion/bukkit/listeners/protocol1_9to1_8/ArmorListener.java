package com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/listeners/protocol1_9to1_8/ArmorListener.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ArmorListener extends com.viaversion.viaversion.bukkit.listeners.ViaBukkitListener {

    // ========== ПОЛЯ ==========
    private static final java.util.UUID ARMOR_ATTRIBUTE;

    // ========== МЕТОДЫ ==========

    public ArmorListener(org.bukkit.plugin.Plugin arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.bukkit.listeners.ViaBukkitListener.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendArmorUpdate(org.bukkit.entity.Player arg0) {
        // Байткод инструкций: 94
        // Строковые константы: "generic.armor"
        // Вызовы методов: com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8.ArmorListener.isOnPipe, org.bukkit.entity.Player.getInventory, org.bukkit.inventory.PlayerInventory.getArmorContents, org.bukkit.inventory.ItemStack.getTypeId, com.viaversion.viaversion.protocols.protocol1_9to1_8.ArmorType.findById и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9.ENTITY_PROPERTIES, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.INT, com.viaversion.viaversion.api.type.Type.STRING, com.viaversion.viaversion.api.type.Type.DOUBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onInventoryClick(org.bukkit.event.inventory.InventoryClickEvent arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: org.bukkit.event.inventory.InventoryClickEvent.getWhoClicked, org.bukkit.event.inventory.InventoryClickEvent.getInventory, org.bukkit.event.inventory.InventoryClickEvent.getCurrentItem, org.bukkit.inventory.ItemStack.getTypeId, com.viaversion.viaversion.protocols.protocol1_9to1_8.ArmorType.isArmor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onInteract(org.bukkit.event.player.PlayerInteractEvent arg0) {
        // Байткод инструкций: 26
        // Числовые константы: 3
        // Вызовы методов: org.bukkit.event.player.PlayerInteractEvent.getItem, org.bukkit.event.player.PlayerInteractEvent.getAction, org.bukkit.event.player.PlayerInteractEvent.getPlayer, org.bukkit.Bukkit.getScheduler, com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8.ArmorListener.getPlugin
        // Доступ к полям: org.bukkit.event.block.Action.RIGHT_CLICK_AIR, org.bukkit.event.block.Action.RIGHT_CLICK_BLOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onItemBreak(org.bukkit.event.player.PlayerItemBreakEvent arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.bukkit.event.player.PlayerItemBreakEvent.getPlayer, com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8.ArmorListener.sendDelayedArmorUpdate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onJoin(org.bukkit.event.player.PlayerJoinEvent arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.bukkit.event.player.PlayerJoinEvent.getPlayer, com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8.ArmorListener.sendDelayedArmorUpdate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onRespawn(org.bukkit.event.player.PlayerRespawnEvent arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.bukkit.event.player.PlayerRespawnEvent.getPlayer, com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8.ArmorListener.sendDelayedArmorUpdate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onWorldChange(org.bukkit.event.player.PlayerChangedWorldEvent arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.bukkit.event.player.PlayerChangedWorldEvent.getPlayer, com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8.ArmorListener.sendArmorUpdate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendDelayedArmorUpdate(org.bukkit.entity.Player arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8.ArmorListener.isOnPipe, com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.runSync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$sendDelayedArmorUpdate$1(org.bukkit.entity.Player arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8.ArmorListener.sendArmorUpdate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$onInteract$0(org.bukkit.entity.Player arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.bukkit.listeners.protocol1_9to1_8.ArmorListener.sendArmorUpdate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
