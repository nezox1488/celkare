package com.viaversion.viaversion.protocols.protocol1_8;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_8/ClientboundPackets1_8.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ClientboundPackets1_8 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 JOIN_GAME;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 TIME_UPDATE;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 ENTITY_EQUIPMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 SPAWN_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 UPDATE_HEALTH;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 RESPAWN;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 USE_BED;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 ENTITY_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 SPAWN_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 COLLECT_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 SPAWN_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 SPAWN_MOB;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 SPAWN_PAINTING;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 SPAWN_EXPERIENCE_ORB;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 ENTITY_VELOCITY;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 DESTROY_ENTITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 ENTITY_MOVEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 ENTITY_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 ENTITY_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 ENTITY_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 ENTITY_TELEPORT;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 ENTITY_HEAD_LOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 ENTITY_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 ATTACH_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 ENTITY_METADATA;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 REMOVE_ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 SET_EXPERIENCE;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 ENTITY_PROPERTIES;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 CHUNK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 MULTI_BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 BLOCK_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 BLOCK_BREAK_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 MAP_BULK_CHUNK;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 EXPLOSION;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 NAMED_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 SPAWN_PARTICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 GAME_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 SPAWN_GLOBAL_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 OPEN_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 SET_SLOT;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 WINDOW_ITEMS;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 WINDOW_PROPERTY;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 WINDOW_CONFIRMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 UPDATE_SIGN;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 MAP_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 BLOCK_ENTITY_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 OPEN_SIGN_EDITOR;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 STATISTICS;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 PLAYER_INFO;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 SCOREBOARD_OBJECTIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 UPDATE_SCORE;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 DISPLAY_SCOREBOARD;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 TEAMS;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 DISCONNECT;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 SERVER_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 COMBAT_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 CAMERA;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 WORLD_BORDER;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 TITLE;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 SET_COMPRESSION;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 TAB_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 RESOURCE_PACK;
    public static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 UPDATE_ENTITY_NBT;
    private static final com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ClientboundPackets1_8(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_8.ClientboundPackets1_8.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
