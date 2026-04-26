package com.viaversion.viaversion.protocols.protocol1_12to1_11_1;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_12to1_11_1/ClientboundPackets1_12.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ClientboundPackets1_12 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 SPAWN_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 SPAWN_EXPERIENCE_ORB;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 SPAWN_GLOBAL_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 SPAWN_MOB;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 SPAWN_PAINTING;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 SPAWN_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 ENTITY_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 STATISTICS;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 BLOCK_BREAK_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 BLOCK_ENTITY_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 BLOCK_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 BOSSBAR;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 SERVER_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 MULTI_BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 WINDOW_CONFIRMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 OPEN_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 WINDOW_ITEMS;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 WINDOW_PROPERTY;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 SET_SLOT;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 COOLDOWN;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 NAMED_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 DISCONNECT;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 ENTITY_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 EXPLOSION;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 UNLOAD_CHUNK;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 GAME_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 CHUNK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 SPAWN_PARTICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 JOIN_GAME;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 MAP_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 ENTITY_MOVEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 ENTITY_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 ENTITY_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 ENTITY_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 OPEN_SIGN_EDITOR;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 COMBAT_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 PLAYER_INFO;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 USE_BED;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 UNLOCK_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 DESTROY_ENTITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 REMOVE_ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 RESOURCE_PACK;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 RESPAWN;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 ENTITY_HEAD_LOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 SELECT_ADVANCEMENTS_TAB;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 WORLD_BORDER;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 CAMERA;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 DISPLAY_SCOREBOARD;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 ENTITY_METADATA;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 ATTACH_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 ENTITY_VELOCITY;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 ENTITY_EQUIPMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 SET_EXPERIENCE;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 UPDATE_HEALTH;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 SCOREBOARD_OBJECTIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 SET_PASSENGERS;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 TEAMS;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 UPDATE_SCORE;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 SPAWN_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 TIME_UPDATE;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 TITLE;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 TAB_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 COLLECT_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 ENTITY_TELEPORT;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 ADVANCEMENTS;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 ENTITY_PROPERTIES;
    public static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 ENTITY_EFFECT;
    private static final com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ClientboundPackets1_12(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_12to1_11_1.ClientboundPackets1_12.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
