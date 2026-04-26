package de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_7_6_10to1_8/ClientboundPackets1_7.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ClientboundPackets1_7 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType {

    // ========== ПОЛЯ ==========
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 KEEP_ALIVE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 JOIN_GAME;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 CHAT_MESSAGE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 TIME_UPDATE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 ENTITY_EQUIPMENT;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 SPAWN_POSITION;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 UPDATE_HEALTH;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 RESPAWN;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 PLAYER_POSITION;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 HELD_ITEM_CHANGE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 USE_BED;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 ENTITY_ANIMATION;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 SPAWN_PLAYER;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 COLLECT_ITEM;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 SPAWN_ENTITY;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 SPAWN_MOB;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 SPAWN_PAINTING;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 SPAWN_EXPERIENCE_ORB;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 ENTITY_VELOCITY;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 DESTROY_ENTITIES;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 ENTITY_MOVEMENT;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 ENTITY_POSITION;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 ENTITY_ROTATION;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 ENTITY_POSITION_AND_ROTATION;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 ENTITY_TELEPORT;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 ENTITY_HEAD_LOOK;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 ENTITY_STATUS;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 ATTACH_ENTITY;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 ENTITY_METADATA;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 ENTITY_EFFECT;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 REMOVE_ENTITY_EFFECT;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 SET_EXPERIENCE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 ENTITY_PROPERTIES;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 CHUNK_DATA;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 MULTI_BLOCK_CHANGE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 BLOCK_CHANGE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 BLOCK_ACTION;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 BLOCK_BREAK_ANIMATION;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 MAP_BULK_CHUNK;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 EXPLOSION;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 EFFECT;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 NAMED_SOUND;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 SPAWN_PARTICLE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 GAME_EVENT;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 SPAWN_GLOBAL_ENTITY;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 OPEN_WINDOW;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 CLOSE_WINDOW;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 SET_SLOT;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 WINDOW_ITEMS;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 WINDOW_PROPERTY;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 WINDOW_CONFIRMATION;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 UPDATE_SIGN;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 MAP_DATA;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 BLOCK_ENTITY_DATA;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 OPEN_SIGN_EDITOR;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 STATISTICS;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 PLAYER_INFO;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 PLAYER_ABILITIES;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 TAB_COMPLETE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 SCOREBOARD_OBJECTIVE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 UPDATE_SCORE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 DISPLAY_SCOREBOARD;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 TEAMS;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 PLUGIN_MESSAGE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 DISCONNECT;
    private static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lde.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7;.clone
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ClientboundPackets1_7(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7[] $values() {
        // Байткод инструкций: 263
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7.KEEP_ALIVE, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7.JOIN_GAME, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7.CHAT_MESSAGE, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7.TIME_UPDATE, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.ClientboundPackets1_7.ENTITY_EQUIPMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
