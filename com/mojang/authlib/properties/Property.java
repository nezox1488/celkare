package com.mojang.authlib.properties;

// Декомпилировано с демаппингом из: com/mojang/authlib/properties/Property.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Property {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private final java.lang.String value;
    private final java.lang.String signature;

    // ========== МЕТОДЫ ==========

    public Property(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.authlib.properties.Property.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Property(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.authlib.properties.Property.name, com.mojang.authlib.properties.Property.value, com.mojang.authlib.properties.Property.signature
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.properties.Property.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.properties.Property.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSignature() {
        // Байткод инструкций: 10
        // Строковые константы: ""
        // Доступ к полям: com.mojang.authlib.properties.Property.signature
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasSignature() {
        // Байткод инструкций: 9
        // Доступ к полям: com.mojang.authlib.properties.Property.signature
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSignatureValid(java.security.PublicKey arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "SHA1withRSA"
        // Вызовы методов: java.security.Signature.getInstance, java.security.Signature.initVerify, java.lang.String.getBytes, java.security.Signature.update, java.util.Base64.getDecoder
        // Доступ к полям: com.mojang.authlib.properties.Property.value, java.nio.charset.StandardCharsets.US_ASCII, com.mojang.authlib.properties.Property.signature
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.builder.ToStringBuilder.reflectionToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
