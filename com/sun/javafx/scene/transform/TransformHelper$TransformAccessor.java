package com.sun.javafx.scene.transform;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/transform/TransformHelper$TransformAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface TransformHelper$TransformAccessor {

    // ========== МЕТОДЫ ==========

    public abstract void add(javafx.scene.transform.Transform arg0, javafx.scene.Node arg1);

    public abstract void remove(javafx.scene.transform.Transform arg0, javafx.scene.Node arg1);

    public abstract void apply(javafx.scene.transform.Transform arg0, com.sun.javafx.geom.transform.Affine3D arg1);

    public abstract com.sun.javafx.geom.transform.BaseTransform derive(javafx.scene.transform.Transform arg0, com.sun.javafx.geom.transform.BaseTransform arg1);

    public abstract javafx.scene.transform.Transform createImmutableTransform();

    public abstract javafx.scene.transform.Transform createImmutableTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11);

    public abstract javafx.scene.transform.Transform createImmutableTransform(javafx.scene.transform.Transform arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11, double arg12);

    public abstract javafx.scene.transform.Transform createImmutableTransform(javafx.scene.transform.Transform arg0, javafx.scene.transform.Transform arg1, javafx.scene.transform.Transform arg2);

}
