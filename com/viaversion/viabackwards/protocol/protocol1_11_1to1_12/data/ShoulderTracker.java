package com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.data;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_11_1to1_12/data/ShoulderTracker.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ShoulderTracker extends com.viaversion.viaversion.api.connection.StoredObject {

    // ========== ПОЛЯ ==========
    private int entityId;
    private java.lang.String leftShoulder;
    private java.lang.String rightShoulder;

    // ========== МЕТОДЫ ==========

    public ShoulderTracker(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.connection.StoredObject.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update() {
        // Байткод инструкций: 33
        // Строковые константы: "Failed to send the shoulder in..."
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.data.ShoulderTracker.getUser, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.data.ShoulderTracker.generateString, com.viaversion.viaversion.protocols.protocol1_9to1_8.Protocol1_9To1_8.fixJson, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12.CHAT_MESSAGE, com.viaversion.viaversion.api.type.Type.COMPONENT, com.viaversion.viaversion.api.type.Type.BYTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String generateString() {
        // Байткод инструкций: 53
        // Строковые константы: "  ", "§4§lNothing", "§2§l" и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.data.ShoulderTracker.getName, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.data.ShoulderTracker.leftShoulder, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.data.ShoulderTracker.rightShoulder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getName(java.lang.String arg0) {
        // Байткод инструкций: 52
        // Строковые константы: "minecraft:", "_", " "
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.substring, java.lang.String.split, java.lang.StringBuilder.<init>, java.lang.String.toUpperCase и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getEntityId() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.data.ShoulderTracker.entityId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setEntityId(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.data.ShoulderTracker.entityId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getLeftShoulder() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.data.ShoulderTracker.leftShoulder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLeftShoulder(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.data.ShoulderTracker.leftShoulder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getRightShoulder() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.data.ShoulderTracker.rightShoulder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setRightShoulder(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.data.ShoulderTracker.rightShoulder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 26
        // Строковые константы: "ShoulderTracker{entityId=", ", leftShoulder='", ", rightShoulder='"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.data.ShoulderTracker.entityId, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.data.ShoulderTracker.leftShoulder, com.viaversion.viabackwards.protocol.protocol1_11_1to1_12.data.ShoulderTracker.rightShoulder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
