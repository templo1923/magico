package androidx.lifecycle;

/* loaded from: classes.dex */
public class r {
    public final a a;
    public final s b;

    public interface a {
        q a(Class cls);
    }

    public r(s sVar, a aVar) {
        this.a = aVar;
        this.b = sVar;
    }

    public q a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
    }

    public q b(String str, Class cls) {
        q qVarB = this.b.b(str);
        if (cls.isInstance(qVarB)) {
            return qVarB;
        }
        q qVarA = this.a.a(cls);
        this.b.c(str, qVarA);
        return qVarA;
    }
}
