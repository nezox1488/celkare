package com.mojang.authlib;

// Декомпилировано с демаппингом из: com/mojang/authlib/GameProfile.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GameProfile {

    // ========== ПОЛЯ ==========
    private final java.util.UUID field4;
    private final java.lang.String name;
    private final com.mojang.authlib.properties.PropertyMap properties;
    private boolean legacy;
    private boolean ely;

    // ========== МЕТОДЫ ==========

    public GameProfile(java.util.UUID arg0, java.lang.String arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "Name and ID cannot both be bla..."
        // Вызовы методов: java.lang.Object.<init>, com.mojang.authlib.properties.PropertyMap.<init>, org.apache.commons.lang3.StringUtils.isBlank, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.mojang.authlib.GameProfile.properties, com.mojang.authlib.GameProfile.id, com.mojang.authlib.GameProfile.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.UUID getId() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.GameProfile.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.GameProfile.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.properties.PropertyMap getProperties() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.GameProfile.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isComplete() {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.authlib.GameProfile.getName, org.apache.commons.lang3.StringUtils.isNotBlank
        // Доступ к полям: com.mojang.authlib.GameProfile.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEly() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.GameProfile.ely
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: java.lang.Object.getClass, java.util.UUID.equals, java.lang.String.equals и другие...
        // Доступ к полям: com.mojang.authlib.GameProfile.id, com.mojang.authlib.GameProfile.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.UUID.hashCode, java.lang.String.hashCode
        // Доступ к полям: com.mojang.authlib.GameProfile.id, com.mojang.authlib.GameProfile.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Строковые константы: "id", "name", "properties" и еще 1
        // Вызовы методов: org.apache.commons.lang3.builder.ToStringBuilder.<init>, org.apache.commons.lang3.builder.ToStringBuilder.append, org.apache.commons.lang3.builder.ToStringBuilder.toString
        // Доступ к полям: com.mojang.authlib.GameProfile.id, com.mojang.authlib.GameProfile.name, com.mojang.authlib.GameProfile.properties, com.mojang.authlib.GameProfile.legacy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isLegacy() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.GameProfile.legacy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
