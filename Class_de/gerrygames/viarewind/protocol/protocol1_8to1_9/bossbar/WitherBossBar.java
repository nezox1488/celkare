package de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_8to1_9/bossbar/WitherBossBar.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class WitherBossBar implements com.viaversion.viaversion.api.legacy.bossbar.BossBar {

    // ========== ПОЛЯ ==========
    private static int highestId;
    private final java.util.UUID uuid;
    private java.lang.String title;
    private float health;
    private boolean visible;
    private com.viaversion.viaversion.api.connection.UserConnection connection;
    private final int entityId;
    private double locX;
    private double locY;
    private double locZ;

    // ========== МЕТОДЫ ==========

    public WitherBossBar(com.viaversion.viaversion.api.connection.UserConnection arg0, java.util.UUID arg1, java.lang.String arg2, float arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.visible, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.highestId, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.entityId, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.connection, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.uuid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getTitle() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar setTitle(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.updateMetadata
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.title, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.visible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getHealth() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.health
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar setHealth(float arg0) {
        // Байткод инструкций: 20
        // Числовые константы: 1.0E-4
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.updateMetadata
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.health, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.visible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossColor getColor() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar setColor(com.viaversion.viaversion.api.legacy.bossbar.BossColor arg0) {
        // Байткод инструкций: 14
        // Строковые константы: " does not support color"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossStyle getStyle() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar setStyle(com.viaversion.viaversion.api.legacy.bossbar.BossStyle arg0) {
        // Байткод инструкций: 14
        // Строковые константы: " does not support styles"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar addPlayer(java.util.UUID arg0) {
        // Байткод инструкций: 14
        // Строковые константы: " is only for one UserConnectio..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar addConnection(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 14
        // Строковые константы: " is only for one UserConnectio..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar removePlayer(java.util.UUID arg0) {
        // Байткод инструкций: 14
        // Строковые константы: " is only for one UserConnectio..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar removeConnection(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 14
        // Строковые константы: " is only for one UserConnectio..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar addFlag(com.viaversion.viaversion.api.legacy.bossbar.BossFlag arg0) {
        // Байткод инструкций: 14
        // Строковые константы: " does not support flags"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar removeFlag(com.viaversion.viaversion.api.legacy.bossbar.BossFlag arg0) {
        // Байткод инструкций: 14
        // Строковые константы: " does not support flags"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasFlag(com.viaversion.viaversion.api.legacy.bossbar.BossFlag arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set getPlayers() {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getUuid, java.util.Collections.singleton
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getConnections() {
        // Байткод инструкций: 14
        // Строковые константы: " is only for one UserConnectio..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar show() {
        // Байткод инструкций: 11
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.spawnWither
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.visible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar hide() {
        // Байткод инструкций: 11
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.despawnWither
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.visible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isVisible() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.visible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.UUID getId() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.uuid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLocation(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.updateLocation
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.locX, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.locY, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.locZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void spawnWither() {
        // Байткод инструкций: 132
        // Числовые константы: 32.0, 32.0, 32.0, 300.0
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.lang.Short.valueOf, java.lang.Byte.valueOf и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.connection, com.viaversion.viaversion.api.type.Type.VAR_INT, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.entityId, com.viaversion.viaversion.api.type.Type.UNSIGNED_BYTE, com.viaversion.viaversion.api.type.Type.INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateLocation() {
        // Байткод инструкций: 61
        // Числовые константы: 32.0, 32.0, 32.0
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.lang.Byte.valueOf, java.lang.Boolean.valueOf и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.connection, com.viaversion.viaversion.api.type.Type.VAR_INT, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.entityId, com.viaversion.viaversion.api.type.Type.INT, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.locX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateMetadata() {
        // Байткод инструкций: 50
        // Числовые константы: 300.0
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.util.ArrayList.<init>, com.viaversion.viaversion.api.minecraft.metadata.Metadata.<init>
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.connection, com.viaversion.viaversion.api.type.Type.VAR_INT, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.entityId, com.viaversion.viaversion.api.minecraft.metadata.types.MetaType1_8.String, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void despawnWither() {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, de.gerrygames.viarewind.utils.PacketUtil.sendPacket
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.connection, com.viaversion.viaversion.api.type.Type.VAR_INT_ARRAY_PRIMITIVE, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.entityId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPlayerLocation(double arg0, double arg1, double arg2, float arg3, float arg4) {
        // Байткод инструкций: 41
        // Числовые константы: 48.0, 48.0, 48.0
        // Вызовы методов: java.lang.Math.toRadians, java.lang.Math.cos, java.lang.Math.sin, de.gerrygames.viarewind.protocol.protocol1_8to1_9.bossbar.WitherBossBar.setLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
