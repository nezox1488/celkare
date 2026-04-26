package com.viaversion.viaversion.protocols.protocol1_9to1_8;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_9to1_8/ClientboundPackets1_9.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ClientboundPackets1_9 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 SPAWN_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 SPAWN_EXPERIENCE_ORB;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 SPAWN_GLOBAL_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 SPAWN_MOB;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 SPAWN_PAINTING;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 SPAWN_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 ENTITY_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 STATISTICS;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 BLOCK_BREAK_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 BLOCK_ENTITY_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 BLOCK_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 BOSSBAR;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 SERVER_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 MULTI_BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 WINDOW_CONFIRMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 OPEN_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 WINDOW_ITEMS;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 WINDOW_PROPERTY;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 SET_SLOT;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 COOLDOWN;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 NAMED_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 DISCONNECT;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 ENTITY_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 EXPLOSION;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 UNLOAD_CHUNK;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 GAME_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 CHUNK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 SPAWN_PARTICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 JOIN_GAME;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 MAP_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 ENTITY_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 ENTITY_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 ENTITY_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 ENTITY_MOVEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 OPEN_SIGN_EDITOR;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 COMBAT_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 PLAYER_INFO;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 USE_BED;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 DESTROY_ENTITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 REMOVE_ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 RESOURCE_PACK;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 RESPAWN;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 ENTITY_HEAD_LOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 WORLD_BORDER;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 CAMERA;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 DISPLAY_SCOREBOARD;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 ENTITY_METADATA;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 ATTACH_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 ENTITY_VELOCITY;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 ENTITY_EQUIPMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 SET_EXPERIENCE;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 UPDATE_HEALTH;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 SCOREBOARD_OBJECTIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 SET_PASSENGERS;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 TEAMS;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 UPDATE_SCORE;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 SPAWN_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 TIME_UPDATE;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 TITLE;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 UPDATE_SIGN;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 TAB_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 COLLECT_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 ENTITY_TELEPORT;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 ENTITY_PROPERTIES;
    public static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 ENTITY_EFFECT;
    private static final com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ClientboundPackets1_9(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
