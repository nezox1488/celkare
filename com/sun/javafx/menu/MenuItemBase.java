package com.sun.javafx.menu;

// Декомпилировано с демаппингом из: com/sun/javafx/menu/MenuItemBase.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface MenuItemBase {

    // ========== МЕТОДЫ ==========

    public abstract void setId(java.lang.String arg0);

    public abstract java.lang.String getId();

    public abstract javafx.beans.property.StringProperty idProperty();

    public abstract void setText(java.lang.String arg0);

    public abstract java.lang.String getText();

    public abstract javafx.beans.property.StringProperty textProperty();

    public abstract void setGraphic(javafx.scene.Node arg0);

    public abstract javafx.scene.Node getGraphic();

    public abstract javafx.beans.property.ObjectProperty graphicProperty();

    public abstract void setOnAction(javafx.event.EventHandler arg0);

    public abstract javafx.event.EventHandler getOnAction();

    public abstract javafx.beans.property.ObjectProperty onActionProperty();

    public abstract void setDisable(boolean arg0);

    public abstract boolean isDisable();

    public abstract javafx.beans.property.BooleanProperty disableProperty();

    public abstract void setVisible(boolean arg0);

    public abstract boolean isVisible();

    public abstract javafx.beans.property.BooleanProperty visibleProperty();

    public abstract void setAccelerator(javafx.scene.input.KeyCombination arg0);

    public abstract javafx.scene.input.KeyCombination getAccelerator();

    public abstract javafx.beans.property.ObjectProperty acceleratorProperty();

    public abstract void setMnemonicParsing(boolean arg0);

    public abstract boolean isMnemonicParsing();

    public abstract javafx.beans.property.BooleanProperty mnemonicParsingProperty();

    public abstract void fire();

    public abstract void fireValidation();

}
