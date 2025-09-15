package androidx.lifecycle;

import androidx.lifecycle.a;
import androidx.lifecycle.c;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements d {
    public final Object a;
    public final a.C0018a b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.a = obj;
        this.b = a.c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.d
    public void a(f fVar, c.a aVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.b.a(fVar, aVar, this.a);
    }
}
