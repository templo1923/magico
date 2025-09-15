package androidx.lifecycle;

import androidx.lifecycle.c;
import g.b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class g extends c {
    public final WeakReference d;
    public g.a b = new g.a();
    public int e = 0;
    public boolean f = false;
    public boolean g = false;
    public ArrayList h = new ArrayList();
    public c.b c = c.b.INITIALIZED;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[c.b.values().length];
            b = iArr;
            try {
                iArr[c.b.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[c.b.CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[c.b.STARTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[c.b.RESUMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[c.b.DESTROYED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[c.a.values().length];
            a = iArr2;
            try {
                iArr2[c.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[c.a.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[c.a.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[c.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[c.a.ON_RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[c.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[c.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public static class b {
        public c.b a;
        public d b;

        public b(e eVar, c.b bVar) {
            this.b = i.f(eVar);
            this.a = bVar;
        }

        public void a(f fVar, c.a aVar) {
            c.b bVarH = g.h(aVar);
            this.a = g.l(this.a, bVarH);
            this.b.a(fVar, aVar);
            this.a = bVarH;
        }
    }

    public g(f fVar) {
        this.d = new WeakReference(fVar);
    }

    public static c.a f(c.b bVar) {
        int i = a.b[bVar.ordinal()];
        if (i == 1) {
            throw new IllegalArgumentException();
        }
        if (i == 2) {
            return c.a.ON_DESTROY;
        }
        if (i == 3) {
            return c.a.ON_STOP;
        }
        if (i == 4) {
            return c.a.ON_PAUSE;
        }
        if (i == 5) {
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException("Unexpected state value " + bVar);
    }

    public static c.b h(c.a aVar) {
        switch (a.a[aVar.ordinal()]) {
            case 1:
            case 2:
                return c.b.CREATED;
            case 3:
            case 4:
                return c.b.STARTED;
            case 5:
                return c.b.RESUMED;
            case 6:
                return c.b.DESTROYED;
            default:
                throw new IllegalArgumentException("Unexpected event value " + aVar);
        }
    }

    public static c.b l(c.b bVar, c.b bVar2) {
        return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
    }

    public static c.a r(c.b bVar) {
        int i = a.b[bVar.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return c.a.ON_START;
            }
            if (i == 3) {
                return c.a.ON_RESUME;
            }
            if (i == 4) {
                throw new IllegalArgumentException();
            }
            if (i != 5) {
                throw new IllegalArgumentException("Unexpected state value " + bVar);
            }
        }
        return c.a.ON_CREATE;
    }

    @Override // androidx.lifecycle.c
    public void a(e eVar) {
        f fVar;
        c.b bVar = this.c;
        c.b bVar2 = c.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = c.b.INITIALIZED;
        }
        b bVar3 = new b(eVar, bVar2);
        if (((b) this.b.f(eVar, bVar3)) == null && (fVar = (f) this.d.get()) != null) {
            boolean z = this.e != 0 || this.f;
            c.b bVarE = e(eVar);
            this.e++;
            while (bVar3.a.compareTo(bVarE) < 0 && this.b.contains(eVar)) {
                o(bVar3.a);
                bVar3.a(fVar, r(bVar3.a));
                n();
                bVarE = e(eVar);
            }
            if (!z) {
                q();
            }
            this.e--;
        }
    }

    @Override // androidx.lifecycle.c
    public c.b b() {
        return this.c;
    }

    @Override // androidx.lifecycle.c
    public void c(e eVar) {
        this.b.g(eVar);
    }

    public final void d(f fVar) {
        Iterator itDescendingIterator = this.b.descendingIterator();
        while (itDescendingIterator.hasNext() && !this.g) {
            Map.Entry entry = (Map.Entry) itDescendingIterator.next();
            b bVar = (b) entry.getValue();
            while (bVar.a.compareTo(this.c) > 0 && !this.g && this.b.contains(entry.getKey())) {
                c.a aVarF = f(bVar.a);
                o(h(aVarF));
                bVar.a(fVar, aVarF);
                n();
            }
        }
    }

    public final c.b e(e eVar) {
        Map.Entry entryH = this.b.h(eVar);
        c.b bVar = null;
        c.b bVar2 = entryH != null ? ((b) entryH.getValue()).a : null;
        if (!this.h.isEmpty()) {
            bVar = (c.b) this.h.get(r0.size() - 1);
        }
        return l(l(this.c, bVar2), bVar);
    }

    public final void g(f fVar) {
        b.d dVarC = this.b.c();
        while (dVarC.hasNext() && !this.g) {
            Map.Entry entry = (Map.Entry) dVarC.next();
            b bVar = (b) entry.getValue();
            while (bVar.a.compareTo(this.c) < 0 && !this.g && this.b.contains(entry.getKey())) {
                o(bVar.a);
                bVar.a(fVar, r(bVar.a));
                n();
            }
        }
    }

    public void i(c.a aVar) {
        m(h(aVar));
    }

    public final boolean j() {
        if (this.b.size() == 0) {
            return true;
        }
        c.b bVar = ((b) this.b.a().getValue()).a;
        c.b bVar2 = ((b) this.b.d().getValue()).a;
        return bVar == bVar2 && this.c == bVar2;
    }

    public void k(c.b bVar) {
        p(bVar);
    }

    public final void m(c.b bVar) {
        if (this.c == bVar) {
            return;
        }
        this.c = bVar;
        if (this.f || this.e != 0) {
            this.g = true;
            return;
        }
        this.f = true;
        q();
        this.f = false;
    }

    public final void n() {
        this.h.remove(r0.size() - 1);
    }

    public final void o(c.b bVar) {
        this.h.add(bVar);
    }

    public void p(c.b bVar) {
        m(bVar);
    }

    public final void q() {
        f fVar = (f) this.d.get();
        if (fVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (!j()) {
            this.g = false;
            if (this.c.compareTo(((b) this.b.a().getValue()).a) < 0) {
                d(fVar);
            }
            Map.Entry entryD = this.b.d();
            if (!this.g && entryD != null && this.c.compareTo(((b) entryD.getValue()).a) > 0) {
                g(fVar);
            }
        }
        this.g = false;
    }
}
