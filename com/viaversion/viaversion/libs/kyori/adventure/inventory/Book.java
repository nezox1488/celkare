package com.viaversion.viaversion.libs.kyori.adventure.inventory;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/inventory/Book.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Book implements com.viaversion.viaversion.libs.kyori.adventure.util.Buildable, com.viaversion.viaversion.libs.kyori.examination.Examinable {

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.inventory.Book book(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1, java.util.Collection arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.ArrayList.<init>, com.viaversion.viaversion.libs.kyori.adventure.inventory.BookImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.inventory.Book book(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1, com.viaversion.viaversion.libs.kyori.adventure.text.Component[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Arrays.asList, com.viaversion.viaversion.libs.kyori.adventure.inventory.Book.book
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.inventory.Book$Builder builder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.inventory.BookImpl$BuilderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component title();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.inventory.Book title(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component author();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.inventory.Book author(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0);

    public abstract java.util.List pages();

    public com.viaversion.viaversion.libs.kyori.adventure.inventory.Book pages(com.viaversion.viaversion.libs.kyori.adventure.text.Component[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Arrays.asList, com.viaversion.viaversion.libs.kyori.adventure.inventory.Book.pages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.inventory.Book pages(java.util.List arg0);

    public com.viaversion.viaversion.libs.kyori.adventure.inventory.Book$Builder toBuilder() {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.inventory.Book.builder, com.viaversion.viaversion.libs.kyori.adventure.inventory.Book.title, com.viaversion.viaversion.libs.kyori.adventure.inventory.Book$Builder.title, com.viaversion.viaversion.libs.kyori.adventure.inventory.Book.author, com.viaversion.viaversion.libs.kyori.adventure.inventory.Book$Builder.author
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.util.Buildable$Builder toBuilder() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.inventory.Book.toBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
