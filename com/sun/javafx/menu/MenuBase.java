package com.sun.javafx.menu;

// Декомпилировано с демаппингом из: com/sun/javafx/menu/MenuBase.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface MenuBase implements com.sun.javafx.menu.MenuItemBase {

    // ========== МЕТОДЫ ==========

    public abstract boolean isShowing();

    public abstract javafx.beans.property.ReadOnlyBooleanProperty showingProperty();

    public abstract javafx.beans.property.ObjectProperty onShowingProperty();

    public abstract void setOnShowing(javafx.event.EventHandler arg0);

    public abstract javafx.event.EventHandler getOnShowing();

    public abstract javafx.beans.property.ObjectProperty onShownProperty();

    public abstract void setOnShown(javafx.event.EventHandler arg0);

    public abstract javafx.event.EventHandler getOnShown();

    public abstract javafx.beans.property.ObjectProperty onHidingProperty();

    public abstract void setOnHiding(javafx.event.EventHandler arg0);

    public abstract javafx.event.EventHandler getOnHiding();

    public abstract javafx.beans.property.ObjectProperty onHiddenProperty();

    public abstract void setOnHidden(javafx.event.EventHandler arg0);

    public abstract javafx.event.EventHandler getOnHidden();

    public abstract javafx.collections.ObservableList getItemsBase();

    public abstract void show();

    public abstract void hide();

}
