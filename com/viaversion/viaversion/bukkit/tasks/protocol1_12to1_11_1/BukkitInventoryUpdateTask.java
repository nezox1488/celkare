package com.viaversion.viaversion.bukkit.tasks.protocol1_12to1_11_1;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/tasks/protocol1_12to1_11_1/BukkitInventoryUpdateTask.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BukkitInventoryUpdateTask implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider provider;
    private final java.util.UUID uuid;
    private final java.util.List items;

    // ========== МЕТОДЫ ==========

    public BukkitInventoryUpdateTask(com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider arg0, java.util.UUID arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, java.util.Collections.synchronizedList
        // Доступ к полям: com.viaversion.viaversion.bukkit.tasks.protocol1_12to1_11_1.BukkitInventoryUpdateTask.provider, com.viaversion.viaversion.bukkit.tasks.protocol1_12to1_11_1.BukkitInventoryUpdateTask.uuid, com.viaversion.viaversion.bukkit.tasks.protocol1_12to1_11_1.BukkitInventoryUpdateTask.items
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addItem(short arg0, short arg1, short arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_12to1_11_1.storage.ItemTransaction.<init>, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.bukkit.tasks.protocol1_12to1_11_1.BukkitInventoryUpdateTask.items
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 83
        // Вызовы методов: org.bukkit.Bukkit.getServer, org.bukkit.Server.getPlayer, com.viaversion.viaversion.bukkit.providers.BukkitInventoryQuickMoveProvider.onTaskExecuted, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.viaversion.viaversion.bukkit.tasks.protocol1_12to1_11_1.BukkitInventoryUpdateTask.uuid, com.viaversion.viaversion.bukkit.tasks.protocol1_12to1_11_1.BukkitInventoryUpdateTask.provider, com.viaversion.viaversion.bukkit.tasks.protocol1_12to1_11_1.BukkitInventoryUpdateTask.items
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
