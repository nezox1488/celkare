package com.viaversion.viaversion.legacy.bossbar;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/legacy/bossbar/CommonBoss.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CommonBoss implements com.viaversion.viaversion.api.legacy.bossbar.BossBar {

    // ========== ПОЛЯ ==========
    private final java.util.UUID uuid;
    private final java.util.Map connections;
    private final java.util.Set flags;
    private java.lang.String title;
    private float health;
    private com.viaversion.viaversion.api.legacy.bossbar.BossColor color;
    private com.viaversion.viaversion.api.legacy.bossbar.BossStyle style;
    private boolean visible;

    // ========== МЕТОДЫ ==========

    public CommonBoss(java.lang.String arg0, float arg1, com.viaversion.viaversion.api.legacy.bossbar.BossColor arg2, com.viaversion.viaversion.api.legacy.bossbar.BossStyle arg3) {
        // Байткод инструкций: 71
        // Строковые константы: "Title cannot be null", "Health must be between 0 and 1..."
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.uuid, com.viaversion.viaversion.legacy.bossbar.CommonBoss.title, com.viaversion.viaversion.legacy.bossbar.CommonBoss.health, com.viaversion.viaversion.api.legacy.bossbar.BossColor.PURPLE, com.viaversion.viaversion.legacy.bossbar.CommonBoss.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar setTitle(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.viaversion.viaversion.legacy.bossbar.CommonBoss.sendPacket
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.title, com.viaversion.viaversion.legacy.bossbar.CommonBoss$UpdateAction.UPDATE_TITLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar setHealth(float arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Health must be between 0 and 1..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.google.common.base.Preconditions.checkArgument, com.viaversion.viaversion.legacy.bossbar.CommonBoss.sendPacket
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.health, com.viaversion.viaversion.legacy.bossbar.CommonBoss$UpdateAction.UPDATE_HEALTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossColor getColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar setColor(com.viaversion.viaversion.api.legacy.bossbar.BossColor arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.viaversion.viaversion.legacy.bossbar.CommonBoss.sendPacket
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.color, com.viaversion.viaversion.legacy.bossbar.CommonBoss$UpdateAction.UPDATE_STYLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar setStyle(com.viaversion.viaversion.api.legacy.bossbar.BossStyle arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.viaversion.viaversion.legacy.bossbar.CommonBoss.sendPacket
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.style, com.viaversion.viaversion.legacy.bossbar.CommonBoss$UpdateAction.UPDATE_STYLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar addPlayer(java.util.UUID arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getConnectionManager, com.viaversion.viaversion.api.connection.ConnectionManager.getConnectedClient, com.viaversion.viaversion.legacy.bossbar.CommonBoss.addConnection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar addConnection(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getUuid, java.util.Map.put, com.viaversion.viaversion.legacy.bossbar.CommonBoss.getPacket, com.viaversion.viaversion.legacy.bossbar.CommonBoss.sendPacketConnection
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.connections, com.viaversion.viaversion.legacy.bossbar.CommonBoss.visible, com.viaversion.viaversion.legacy.bossbar.CommonBoss$UpdateAction.ADD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar removePlayer(java.util.UUID arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Map.remove, com.viaversion.viaversion.legacy.bossbar.CommonBoss.getPacket, com.viaversion.viaversion.legacy.bossbar.CommonBoss.sendPacketConnection
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.connections, com.viaversion.viaversion.legacy.bossbar.CommonBoss$UpdateAction.REMOVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar removeConnection(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getUuid, com.viaversion.viaversion.legacy.bossbar.CommonBoss.removePlayer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar addFlag(com.viaversion.viaversion.api.legacy.bossbar.BossFlag arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.viaversion.viaversion.legacy.bossbar.CommonBoss.hasFlag, java.util.Set.add, com.viaversion.viaversion.legacy.bossbar.CommonBoss.sendPacket
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.flags, com.viaversion.viaversion.legacy.bossbar.CommonBoss$UpdateAction.UPDATE_FLAGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar removeFlag(com.viaversion.viaversion.api.legacy.bossbar.BossFlag arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.viaversion.viaversion.legacy.bossbar.CommonBoss.hasFlag, java.util.Set.remove, com.viaversion.viaversion.legacy.bossbar.CommonBoss.sendPacket
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.flags, com.viaversion.viaversion.legacy.bossbar.CommonBoss$UpdateAction.UPDATE_FLAGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasFlag(com.viaversion.viaversion.api.legacy.bossbar.BossFlag arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Set.contains
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set getPlayers() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.keySet, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.connections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getConnections() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.values, java.util.HashSet.<init>, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.connections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar show() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.legacy.bossbar.CommonBoss.setVisible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossBar hide() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.legacy.bossbar.CommonBoss.setVisible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isVisible() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.visible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void setVisible(boolean arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.legacy.bossbar.CommonBoss.sendPacket
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.visible, com.viaversion.viaversion.legacy.bossbar.CommonBoss$UpdateAction.ADD, com.viaversion.viaversion.legacy.bossbar.CommonBoss$UpdateAction.REMOVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.UUID getId() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.uuid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.UUID getUuid() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.uuid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getTitle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getHealth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.health
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public com.viaversion.viaversion.api.legacy.bossbar.BossStyle getStyle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getFlags() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void sendPacket(com.viaversion.viaversion.legacy.bossbar.CommonBoss$UpdateAction arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Map.values, java.util.ArrayList.<init>, java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.connections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendPacketConnection(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getPipeline, com.viaversion.viaversion.api.protocol.ProtocolPipeline.contains, com.viaversion.viaversion.api.connection.ProtocolInfo.getUuid, java.util.Map.remove
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.connections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.viaversion.viaversion.api.protocol.packet.PacketWrapper getPacket(com.viaversion.viaversion.legacy.bossbar.CommonBoss$UpdateAction arg0, com.viaversion.viaversion.api.connection.UserConnection arg1) {
        // Байткод инструкций: 107
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, com.viaversion.viaversion.legacy.bossbar.CommonBoss$UpdateAction.getId, java.lang.Integer.valueOf, com.viaversion.viaversion.legacy.bossbar.CommonBoss$UpdateAction.ordinal и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9.BOSSBAR, com.viaversion.viaversion.api.type.Type.UUID, com.viaversion.viaversion.legacy.bossbar.CommonBoss.uuid, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.legacy.bossbar.CommonBoss$1.$SwitchMap$com$viaversion$viaversion$legacy$bossbar$CommonBoss$UpdateAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int flagToBytes() {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.api.legacy.bossbar.BossFlag.getId
        // Доступ к полям: com.viaversion.viaversion.legacy.bossbar.CommonBoss.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
