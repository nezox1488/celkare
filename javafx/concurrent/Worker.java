package javafx.concurrent;

// Декомпилировано с демаппингом из: javafx/concurrent/Worker.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface Worker {

    // ========== МЕТОДЫ ==========

    public abstract javafx.concurrent.Worker$State getState();

    public abstract javafx.beans.property.ReadOnlyObjectProperty stateProperty();

    public abstract java.lang.Object getValue();

    public abstract javafx.beans.property.ReadOnlyObjectProperty valueProperty();

    public abstract java.lang.Throwable getException();

    public abstract javafx.beans.property.ReadOnlyObjectProperty exceptionProperty();

    public abstract double getWorkDone();

    public abstract javafx.beans.property.ReadOnlyDoubleProperty workDoneProperty();

    public abstract double getTotalWork();

    public abstract javafx.beans.property.ReadOnlyDoubleProperty totalWorkProperty();

    public abstract double getProgress();

    public abstract javafx.beans.property.ReadOnlyDoubleProperty progressProperty();

    public abstract boolean isRunning();

    public abstract javafx.beans.property.ReadOnlyBooleanProperty runningProperty();

    public abstract java.lang.String getMessage();

    public abstract javafx.beans.property.ReadOnlyStringProperty messageProperty();

    public abstract java.lang.String getTitle();

    public abstract javafx.beans.property.ReadOnlyStringProperty titleProperty();

    public abstract boolean cancel();

}
