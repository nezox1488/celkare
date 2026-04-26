package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/InputMethodRequests.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface InputMethodRequests {

    // ========== МЕТОДЫ ==========

    public abstract javafx.geometry.Point2D getTextLocation(int arg0);

    public abstract int getLocationOffset(int arg0, int arg1);

    public abstract void cancelLatestCommittedText();

    public abstract java.lang.String getSelectedText();

}
