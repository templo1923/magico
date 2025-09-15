package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import w.g0;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.o implements RecyclerView.z.b {
    public f[] b;
    public m c;
    public m d;
    public int e;
    public int f;
    public final i g;
    public BitSet j;
    public boolean o;
    public boolean p;
    public e q;
    public int r;
    public int[] w;
    public int a = -1;
    public boolean h = false;
    public boolean i = false;
    public int k = -1;
    public int l = Integer.MIN_VALUE;
    public d m = new d();
    public int n = 2;

    /* renamed from: s, reason: collision with root package name */
    public final Rect f25s = new Rect();
    public final b t = new b();
    public boolean u = false;
    public boolean v = true;
    public final Runnable x = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m();
        }
    }

    public class b {
        public int a;
        public int b;
        public boolean c;
        public boolean d;
        public boolean e;
        public int[] f;

        public b() {
            c();
        }

        public void a() {
            this.b = this.c ? StaggeredGridLayoutManager.this.c.i() : StaggeredGridLayoutManager.this.c.m();
        }

        public void b(int i) {
            if (this.c) {
                this.b = StaggeredGridLayoutManager.this.c.i() - i;
            } else {
                this.b = StaggeredGridLayoutManager.this.c.m() + i;
            }
        }

        public void c() {
            this.a = -1;
            this.b = Integer.MIN_VALUE;
            this.c = false;
            this.d = false;
            this.e = false;
            int[] iArr = this.f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        public void d(f[] fVarArr) {
            int length = fVarArr.length;
            int[] iArr = this.f;
            if (iArr == null || iArr.length < length) {
                this.f = new int[StaggeredGridLayoutManager.this.b.length];
            }
            for (int i = 0; i < length; i++) {
                this.f[i] = fVarArr[i].r(Integer.MIN_VALUE);
            }
        }
    }

    public static class c extends RecyclerView.p {
        public f e;
        public boolean f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public final int e() {
            f fVar = this.e;
            if (fVar == null) {
                return -1;
            }
            return fVar.e;
        }

        public boolean f() {
            return this.f;
        }

        public void g(boolean z) {
            this.f = z;
        }

        public c(int i, int i2) {
            super(i, i2);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();
        public int a;
        public int b;
        public int c;
        public int[] d;
        public int e;
        public int[] f;
        public List g;
        public boolean h;
        public boolean i;
        public boolean j;

        public static class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i) {
                return new e[i];
            }
        }

        public e() {
        }

        public void a() {
            this.d = null;
            this.c = 0;
            this.a = -1;
            this.b = -1;
        }

        public void b() {
            this.d = null;
            this.c = 0;
            this.e = 0;
            this.f = null;
            this.g = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            if (this.c > 0) {
                parcel.writeIntArray(this.d);
            }
            parcel.writeInt(this.e);
            if (this.e > 0) {
                parcel.writeIntArray(this.f);
            }
            parcel.writeInt(this.h ? 1 : 0);
            parcel.writeInt(this.i ? 1 : 0);
            parcel.writeInt(this.j ? 1 : 0);
            parcel.writeList(this.g);
        }

        public e(Parcel parcel) {
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            int i = parcel.readInt();
            this.c = i;
            if (i > 0) {
                int[] iArr = new int[i];
                this.d = iArr;
                parcel.readIntArray(iArr);
            }
            int i2 = parcel.readInt();
            this.e = i2;
            if (i2 > 0) {
                int[] iArr2 = new int[i2];
                this.f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.h = parcel.readInt() == 1;
            this.i = parcel.readInt() == 1;
            this.j = parcel.readInt() == 1;
            this.g = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.c = eVar.c;
            this.a = eVar.a;
            this.b = eVar.b;
            this.d = eVar.d;
            this.e = eVar.e;
            this.f = eVar.f;
            this.h = eVar.h;
            this.i = eVar.i;
            this.j = eVar.j;
            this.g = eVar.g;
        }
    }

    public class f {
        public ArrayList a = new ArrayList();
        public int b = Integer.MIN_VALUE;
        public int c = Integer.MIN_VALUE;
        public int d = 0;
        public final int e;

        public f(int i) {
            this.e = i;
        }

        public void a(View view) {
            c cVarP = p(view);
            cVarP.e = this;
            this.a.add(view);
            this.c = Integer.MIN_VALUE;
            if (this.a.size() == 1) {
                this.b = Integer.MIN_VALUE;
            }
            if (cVarP.c() || cVarP.b()) {
                this.d += StaggeredGridLayoutManager.this.c.e(view);
            }
        }

        public void b(boolean z, int i) {
            int iN = z ? n(Integer.MIN_VALUE) : r(Integer.MIN_VALUE);
            e();
            if (iN == Integer.MIN_VALUE) {
                return;
            }
            if (!z || iN >= StaggeredGridLayoutManager.this.c.i()) {
                if (z || iN <= StaggeredGridLayoutManager.this.c.m()) {
                    if (i != Integer.MIN_VALUE) {
                        iN += i;
                    }
                    this.c = iN;
                    this.b = iN;
                }
            }
        }

        public void c() {
            d.a aVarF;
            ArrayList arrayList = this.a;
            View view = (View) arrayList.get(arrayList.size() - 1);
            c cVarP = p(view);
            this.c = StaggeredGridLayoutManager.this.c.d(view);
            if (cVarP.f && (aVarF = StaggeredGridLayoutManager.this.m.f(cVarP.a())) != null && aVarF.b == 1) {
                this.c += aVarF.a(this.e);
            }
        }

        public void d() {
            d.a aVarF;
            View view = (View) this.a.get(0);
            c cVarP = p(view);
            this.b = StaggeredGridLayoutManager.this.c.g(view);
            if (cVarP.f && (aVarF = StaggeredGridLayoutManager.this.m.f(cVarP.a())) != null && aVarF.b == -1) {
                this.b -= aVarF.a(this.e);
            }
        }

        public void e() {
            this.a.clear();
            s();
            this.d = 0;
        }

        public int f() {
            return StaggeredGridLayoutManager.this.h ? j(this.a.size() - 1, -1, true) : j(0, this.a.size(), true);
        }

        public int g() {
            return StaggeredGridLayoutManager.this.h ? k(0, this.a.size(), true) : k(this.a.size() - 1, -1, true);
        }

        public int h() {
            return StaggeredGridLayoutManager.this.h ? j(0, this.a.size(), true) : j(this.a.size() - 1, -1, true);
        }

        public int i(int i, int i2, boolean z, boolean z2, boolean z3) {
            int iM = StaggeredGridLayoutManager.this.c.m();
            int i3 = StaggeredGridLayoutManager.this.c.i();
            int i4 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = (View) this.a.get(i);
                int iG = StaggeredGridLayoutManager.this.c.g(view);
                int iD = StaggeredGridLayoutManager.this.c.d(view);
                boolean z4 = false;
                boolean z5 = !z3 ? iG >= i3 : iG > i3;
                if (!z3 ? iD > iM : iD >= iM) {
                    z4 = true;
                }
                if (z5 && z4) {
                    if (z && z2) {
                        if (iG >= iM && iD <= i3) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    } else {
                        if (z2) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                        if (iG < iM || iD > i3) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    }
                }
                i += i4;
            }
            return -1;
        }

        public int j(int i, int i2, boolean z) {
            return i(i, i2, false, false, z);
        }

        public int k(int i, int i2, boolean z) {
            return i(i, i2, z, true, false);
        }

        public int l() {
            return this.d;
        }

        public int m() {
            int i = this.c;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            c();
            return this.c;
        }

        public int n(int i) {
            int i2 = this.c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.a.size() == 0) {
                return i;
            }
            c();
            return this.c;
        }

        public View o(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.a.size() - 1;
                while (size >= 0) {
                    View view2 = (View) this.a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.h && staggeredGridLayoutManager.getPosition(view2) >= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.h && staggeredGridLayoutManager2.getPosition(view2) <= i) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.a.size();
                int i3 = 0;
                while (i3 < size2) {
                    View view3 = (View) this.a.get(i3);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.h && staggeredGridLayoutManager3.getPosition(view3) <= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.h && staggeredGridLayoutManager4.getPosition(view3) >= i) || !view3.hasFocusable()) {
                        break;
                    }
                    i3++;
                    view = view3;
                }
            }
            return view;
        }

        public c p(View view) {
            return (c) view.getLayoutParams();
        }

        public int q() {
            int i = this.b;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            d();
            return this.b;
        }

        public int r(int i) {
            int i2 = this.b;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.a.size() == 0) {
                return i;
            }
            d();
            return this.b;
        }

        public void s() {
            this.b = Integer.MIN_VALUE;
            this.c = Integer.MIN_VALUE;
        }

        public void t(int i) {
            int i2 = this.b;
            if (i2 != Integer.MIN_VALUE) {
                this.b = i2 + i;
            }
            int i3 = this.c;
            if (i3 != Integer.MIN_VALUE) {
                this.c = i3 + i;
            }
        }

        public void u() {
            int size = this.a.size();
            View view = (View) this.a.remove(size - 1);
            c cVarP = p(view);
            cVarP.e = null;
            if (cVarP.c() || cVarP.b()) {
                this.d -= StaggeredGridLayoutManager.this.c.e(view);
            }
            if (size == 1) {
                this.b = Integer.MIN_VALUE;
            }
            this.c = Integer.MIN_VALUE;
        }

        public void v() {
            View view = (View) this.a.remove(0);
            c cVarP = p(view);
            cVarP.e = null;
            if (this.a.size() == 0) {
                this.c = Integer.MIN_VALUE;
            }
            if (cVarP.c() || cVarP.b()) {
                this.d -= StaggeredGridLayoutManager.this.c.e(view);
            }
            this.b = Integer.MIN_VALUE;
        }

        public void w(View view) {
            c cVarP = p(view);
            cVarP.e = this;
            this.a.add(0, view);
            this.b = Integer.MIN_VALUE;
            if (this.a.size() == 1) {
                this.c = Integer.MIN_VALUE;
            }
            if (cVarP.c() || cVarP.b()) {
                this.d += StaggeredGridLayoutManager.this.c.e(view);
            }
        }

        public void x(int i) {
            this.b = i;
            this.c = i;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.o.d properties = RecyclerView.o.getProperties(context, attributeSet, i, i2);
        setOrientation(properties.a);
        setSpanCount(properties.b);
        setReverseLayout(properties.c);
        this.g = new i();
        t();
    }

    public final int A(int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i) {
                return position;
            }
        }
        return 0;
    }

    public final void B(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        int i;
        int iF = F(Integer.MIN_VALUE);
        if (iF != Integer.MIN_VALUE && (i = this.c.i() - iF) > 0) {
            int i2 = i - (-scrollBy(-i, vVar, a0Var));
            if (!z || i2 <= 0) {
                return;
            }
            this.c.r(i2);
        }
    }

    public final void C(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        int iM;
        int I = I(Integer.MAX_VALUE);
        if (I != Integer.MAX_VALUE && (iM = I - this.c.m()) > 0) {
            int iScrollBy = iM - scrollBy(iM, vVar, a0Var);
            if (!z || iScrollBy <= 0) {
                return;
            }
            this.c.r(-iScrollBy);
        }
    }

    public int D() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    public int E() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    public final int F(int i) {
        int iN = this.b[0].n(i);
        for (int i2 = 1; i2 < this.a; i2++) {
            int iN2 = this.b[i2].n(i);
            if (iN2 > iN) {
                iN = iN2;
            }
        }
        return iN;
    }

    public final int G(int i) {
        int iR = this.b[0].r(i);
        for (int i2 = 1; i2 < this.a; i2++) {
            int iR2 = this.b[i2].r(i);
            if (iR2 > iR) {
                iR = iR2;
            }
        }
        return iR;
    }

    public final int H(int i) {
        int iN = this.b[0].n(i);
        for (int i2 = 1; i2 < this.a; i2++) {
            int iN2 = this.b[i2].n(i);
            if (iN2 < iN) {
                iN = iN2;
            }
        }
        return iN;
    }

    public final int I(int i) {
        int iR = this.b[0].r(i);
        for (int i2 = 1; i2 < this.a; i2++) {
            int iR2 = this.b[i2].r(i);
            if (iR2 < iR) {
                iR = iR2;
            }
        }
        return iR;
    }

    public final f J(i iVar) {
        int i;
        int i2;
        int i3;
        if (Q(iVar.e)) {
            i2 = this.a - 1;
            i = -1;
            i3 = -1;
        } else {
            i = this.a;
            i2 = 0;
            i3 = 1;
        }
        f fVar = null;
        if (iVar.e == 1) {
            int iM = this.c.m();
            int i4 = Integer.MAX_VALUE;
            while (i2 != i) {
                f fVar2 = this.b[i2];
                int iN = fVar2.n(iM);
                if (iN < i4) {
                    fVar = fVar2;
                    i4 = iN;
                }
                i2 += i3;
            }
            return fVar;
        }
        int i5 = this.c.i();
        int i6 = Integer.MIN_VALUE;
        while (i2 != i) {
            f fVar3 = this.b[i2];
            int iR = fVar3.r(i5);
            if (iR > i6) {
                fVar = fVar3;
                i6 = iR;
            }
            i2 += i3;
        }
        return fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.i
            if (r0 == 0) goto L9
            int r0 = r6.E()
            goto Ld
        L9:
            int r0 = r6.D()
        Ld:
            r1 = 8
            if (r9 != r1) goto L1a
            if (r7 >= r8) goto L16
            int r2 = r8 + 1
            goto L1c
        L16:
            int r2 = r7 + 1
            r3 = r8
            goto L1d
        L1a:
            int r2 = r7 + r8
        L1c:
            r3 = r7
        L1d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r4 = r6.m
            r4.h(r3)
            r4 = 1
            if (r9 == r4) goto L3c
            r5 = 2
            if (r9 == r5) goto L36
            if (r9 == r1) goto L2b
            goto L41
        L2b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.m
            r9.k(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r7 = r6.m
            r7.j(r8, r4)
            goto L41
        L36:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.m
            r9.k(r7, r8)
            goto L41
        L3c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.m
            r9.j(r7, r8)
        L41:
            if (r2 > r0) goto L44
            return
        L44:
            boolean r7 = r6.i
            if (r7 == 0) goto L4d
            int r7 = r6.D()
            goto L51
        L4d:
            int r7 = r6.E()
        L51:
            if (r3 > r7) goto L56
            r6.requestLayout()
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.K(int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View L() {
        /*
            r12 = this;
            int r0 = r12.getChildCount()
            r1 = 1
            int r0 = r0 - r1
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.a
            r2.<init>(r3)
            int r3 = r12.a
            r4 = 0
            r2.set(r4, r3, r1)
            int r3 = r12.e
            r5 = -1
            if (r3 != r1) goto L20
            boolean r3 = r12.isLayoutRTL()
            if (r3 == 0) goto L20
            r3 = 1
            goto L21
        L20:
            r3 = -1
        L21:
            boolean r6 = r12.i
            if (r6 == 0) goto L27
            r6 = -1
            goto L2b
        L27:
            int r0 = r0 + 1
            r6 = r0
            r0 = 0
        L2b:
            if (r0 >= r6) goto L2e
            r5 = 1
        L2e:
            if (r0 == r6) goto Lab
            android.view.View r7 = r12.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r8.e
            int r9 = r9.e
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L54
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r8.e
            boolean r9 = r12.n(r9)
            if (r9 == 0) goto L4d
            return r7
        L4d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r8.e
            int r9 = r9.e
            r2.clear(r9)
        L54:
            boolean r9 = r8.f
            if (r9 == 0) goto L59
            goto La9
        L59:
            int r9 = r0 + r5
            if (r9 == r6) goto La9
            android.view.View r9 = r12.getChildAt(r9)
            boolean r10 = r12.i
            if (r10 == 0) goto L77
            androidx.recyclerview.widget.m r10 = r12.c
            int r10 = r10.d(r7)
            androidx.recyclerview.widget.m r11 = r12.c
            int r11 = r11.d(r9)
            if (r10 >= r11) goto L74
            return r7
        L74:
            if (r10 != r11) goto L8a
            goto L88
        L77:
            androidx.recyclerview.widget.m r10 = r12.c
            int r10 = r10.g(r7)
            androidx.recyclerview.widget.m r11 = r12.c
            int r11 = r11.g(r9)
            if (r10 <= r11) goto L86
            return r7
        L86:
            if (r10 != r11) goto L8a
        L88:
            r10 = 1
            goto L8b
        L8a:
            r10 = 0
        L8b:
            if (r10 == 0) goto La9
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r8 = r8.e
            int r8 = r8.e
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r9.e
            int r9 = r9.e
            int r8 = r8 - r9
            if (r8 >= 0) goto La0
            r8 = 1
            goto La1
        La0:
            r8 = 0
        La1:
            if (r3 >= 0) goto La5
            r9 = 1
            goto La6
        La5:
            r9 = 0
        La6:
            if (r8 == r9) goto La9
            return r7
        La9:
            int r0 = r0 + r5
            goto L2e
        Lab:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.L():android.view.View");
    }

    public void M() {
        this.m.b();
        requestLayout();
    }

    public final void N(View view, int i, int i2, boolean z) {
        calculateItemDecorationsForChild(view, this.f25s);
        c cVar = (c) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.f25s;
        int iG0 = g0(i, i3 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i4 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.f25s;
        int iG02 = g0(i2, i4 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z ? shouldReMeasureChild(view, iG0, iG02, cVar) : shouldMeasureChild(view, iG0, iG02, cVar)) {
            view.measure(iG0, iG02);
        }
    }

    public final void O(View view, c cVar, boolean z) {
        if (cVar.f) {
            if (this.e == 1) {
                N(view, this.r, RecyclerView.o.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z);
                return;
            } else {
                N(view, RecyclerView.o.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.r, z);
                return;
            }
        }
        if (this.e == 1) {
            N(view, RecyclerView.o.getChildMeasureSpec(this.f, getWidthMode(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false), RecyclerView.o.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z);
        } else {
            N(view, RecyclerView.o.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true), RecyclerView.o.getChildMeasureSpec(this.f, getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false), z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P(androidx.recyclerview.widget.RecyclerView.v r9, androidx.recyclerview.widget.RecyclerView.a0 r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.P(androidx.recyclerview.widget.RecyclerView$v, androidx.recyclerview.widget.RecyclerView$a0, boolean):void");
    }

    public final boolean Q(int i) {
        if (this.e == 0) {
            return (i == -1) != this.i;
        }
        return ((i == -1) == this.i) == isLayoutRTL();
    }

    public void R(int i, RecyclerView.a0 a0Var) {
        int iD;
        int i2;
        if (i > 0) {
            iD = E();
            i2 = 1;
        } else {
            iD = D();
            i2 = -1;
        }
        this.g.a = true;
        d0(iD, a0Var);
        Y(i2);
        i iVar = this.g;
        iVar.c = iD + iVar.d;
        iVar.b = Math.abs(i);
    }

    public final void S(View view) {
        for (int i = this.a - 1; i >= 0; i--) {
            this.b[i].w(view);
        }
    }

    public final void T(RecyclerView.v vVar, i iVar) {
        if (!iVar.a || iVar.i) {
            return;
        }
        if (iVar.b == 0) {
            if (iVar.e == -1) {
                U(vVar, iVar.g);
                return;
            } else {
                V(vVar, iVar.f);
                return;
            }
        }
        if (iVar.e != -1) {
            int iH = H(iVar.g) - iVar.g;
            V(vVar, iH < 0 ? iVar.f : Math.min(iH, iVar.b) + iVar.f);
        } else {
            int i = iVar.f;
            int iG = i - G(i);
            U(vVar, iG < 0 ? iVar.g : iVar.g - Math.min(iG, iVar.b));
        }
    }

    public final void U(RecyclerView.v vVar, int i) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.c.g(childAt) < i || this.c.q(childAt) < i) {
                return;
            }
            c cVar = (c) childAt.getLayoutParams();
            if (cVar.f) {
                for (int i2 = 0; i2 < this.a; i2++) {
                    if (this.b[i2].a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.a; i3++) {
                    this.b[i3].u();
                }
            } else if (cVar.e.a.size() == 1) {
                return;
            } else {
                cVar.e.u();
            }
            removeAndRecycleView(childAt, vVar);
        }
    }

    public final void V(RecyclerView.v vVar, int i) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.c.d(childAt) > i || this.c.p(childAt) > i) {
                return;
            }
            c cVar = (c) childAt.getLayoutParams();
            if (cVar.f) {
                for (int i2 = 0; i2 < this.a; i2++) {
                    if (this.b[i2].a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.a; i3++) {
                    this.b[i3].v();
                }
            } else if (cVar.e.a.size() == 1) {
                return;
            } else {
                cVar.e.v();
            }
            removeAndRecycleView(childAt, vVar);
        }
    }

    public final void W() {
        if (this.d.k() == 1073741824) {
            return;
        }
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            float fE = this.d.e(childAt);
            if (fE >= fMax) {
                if (((c) childAt.getLayoutParams()).f()) {
                    fE = (fE * 1.0f) / this.a;
                }
                fMax = Math.max(fMax, fE);
            }
        }
        int i2 = this.f;
        int iRound = Math.round(fMax * this.a);
        if (this.d.k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.d.n());
        }
        e0(iRound);
        if (this.f == i2) {
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = getChildAt(i3);
            c cVar = (c) childAt2.getLayoutParams();
            if (!cVar.f) {
                if (isLayoutRTL() && this.e == 1) {
                    int i4 = this.a;
                    int i5 = cVar.e.e;
                    childAt2.offsetLeftAndRight(((-((i4 - 1) - i5)) * this.f) - ((-((i4 - 1) - i5)) * i2));
                } else {
                    int i6 = cVar.e.e;
                    int i7 = this.f * i6;
                    int i8 = i6 * i2;
                    if (this.e == 1) {
                        childAt2.offsetLeftAndRight(i7 - i8);
                    } else {
                        childAt2.offsetTopAndBottom(i7 - i8);
                    }
                }
            }
        }
    }

    public final void X() {
        if (this.e == 1 || !isLayoutRTL()) {
            this.i = this.h;
        } else {
            this.i = !this.h;
        }
    }

    public final void Y(int i) {
        i iVar = this.g;
        iVar.e = i;
        iVar.d = this.i != (i == -1) ? -1 : 1;
    }

    public final void Z(int i, int i2) {
        for (int i3 = 0; i3 < this.a; i3++) {
            if (!this.b[i3].a.isEmpty()) {
                f0(this.b[i3], i, i2);
            }
        }
    }

    public final boolean a0(RecyclerView.a0 a0Var, b bVar) {
        bVar.a = this.o ? A(a0Var.b()) : v(a0Var.b());
        bVar.b = Integer.MIN_VALUE;
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void assertNotInLayoutOrScroll(String str) {
        if (this.q == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public boolean b0(RecyclerView.a0 a0Var, b bVar) {
        int i;
        if (!a0Var.e() && (i = this.k) != -1) {
            if (i >= 0 && i < a0Var.b()) {
                e eVar = this.q;
                if (eVar == null || eVar.a == -1 || eVar.c < 1) {
                    View viewFindViewByPosition = findViewByPosition(this.k);
                    if (viewFindViewByPosition != null) {
                        bVar.a = this.i ? E() : D();
                        if (this.l != Integer.MIN_VALUE) {
                            if (bVar.c) {
                                bVar.b = (this.c.i() - this.l) - this.c.d(viewFindViewByPosition);
                            } else {
                                bVar.b = (this.c.m() + this.l) - this.c.g(viewFindViewByPosition);
                            }
                            return true;
                        }
                        if (this.c.e(viewFindViewByPosition) > this.c.n()) {
                            bVar.b = bVar.c ? this.c.i() : this.c.m();
                            return true;
                        }
                        int iG = this.c.g(viewFindViewByPosition) - this.c.m();
                        if (iG < 0) {
                            bVar.b = -iG;
                            return true;
                        }
                        int i2 = this.c.i() - this.c.d(viewFindViewByPosition);
                        if (i2 < 0) {
                            bVar.b = i2;
                            return true;
                        }
                        bVar.b = Integer.MIN_VALUE;
                    } else {
                        int i3 = this.k;
                        bVar.a = i3;
                        int i4 = this.l;
                        if (i4 == Integer.MIN_VALUE) {
                            bVar.c = l(i3) == 1;
                            bVar.a();
                        } else {
                            bVar.b(i4);
                        }
                        bVar.d = true;
                    }
                } else {
                    bVar.b = Integer.MIN_VALUE;
                    bVar.a = this.k;
                }
                return true;
            }
            this.k = -1;
            this.l = Integer.MIN_VALUE;
        }
        return false;
    }

    public void c0(RecyclerView.a0 a0Var, b bVar) {
        if (b0(a0Var, bVar) || a0(a0Var, bVar)) {
            return;
        }
        bVar.a();
        bVar.a = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean canScrollHorizontally() {
        return this.e == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean canScrollVertically() {
        return this.e == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean checkLayoutParams(RecyclerView.p pVar) {
        return pVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.a0 a0Var, RecyclerView.o.c cVar) {
        int iN;
        int iR;
        if (this.e != 0) {
            i = i2;
        }
        if (getChildCount() == 0 || i == 0) {
            return;
        }
        R(i, a0Var);
        int[] iArr = this.w;
        if (iArr == null || iArr.length < this.a) {
            this.w = new int[this.a];
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.a; i4++) {
            i iVar = this.g;
            if (iVar.d == -1) {
                iN = iVar.f;
                iR = this.b[i4].r(iN);
            } else {
                iN = this.b[i4].n(iVar.g);
                iR = this.g.g;
            }
            int i5 = iN - iR;
            if (i5 >= 0) {
                this.w[i3] = i5;
                i3++;
            }
        }
        Arrays.sort(this.w, 0, i3);
        for (int i6 = 0; i6 < i3 && this.g.a(a0Var); i6++) {
            cVar.a(this.g.c, this.w[i6]);
            i iVar2 = this.g;
            iVar2.c += iVar2.d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollExtent(RecyclerView.a0 a0Var) {
        return o(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollOffset(RecyclerView.a0 a0Var) {
        return p(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeHorizontalScrollRange(RecyclerView.a0 a0Var) {
        return q(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF computeScrollVectorForPosition(int i) {
        int iL = l(i);
        PointF pointF = new PointF();
        if (iL == 0) {
            return null;
        }
        if (this.e == 0) {
            pointF.x = iL;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iL;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollExtent(RecyclerView.a0 a0Var) {
        return o(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollOffset(RecyclerView.a0 a0Var) {
        return p(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int computeVerticalScrollRange(RecyclerView.a0 a0Var) {
        return q(a0Var);
    }

    public final int convertFocusDirectionToLayoutDirection(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.e == 1) ? 1 : Integer.MIN_VALUE : this.e == 0 ? 1 : Integer.MIN_VALUE : this.e == 1 ? -1 : Integer.MIN_VALUE : this.e == 0 ? -1 : Integer.MIN_VALUE : (this.e != 1 && isLayoutRTL()) ? -1 : 1 : (this.e != 1 && isLayoutRTL()) ? 1 : -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d0(int r5, androidx.recyclerview.widget.RecyclerView.a0 r6) {
        /*
            r4 = this;
            androidx.recyclerview.widget.i r0 = r4.g
            r1 = 0
            r0.b = r1
            r0.c = r5
            boolean r0 = r4.isSmoothScrolling()
            r2 = 1
            if (r0 == 0) goto L2e
            int r6 = r6.c()
            r0 = -1
            if (r6 == r0) goto L2e
            boolean r0 = r4.i
            if (r6 >= r5) goto L1b
            r5 = 1
            goto L1c
        L1b:
            r5 = 0
        L1c:
            if (r0 != r5) goto L25
            androidx.recyclerview.widget.m r5 = r4.c
            int r5 = r5.n()
            goto L2f
        L25:
            androidx.recyclerview.widget.m r5 = r4.c
            int r5 = r5.n()
            r6 = r5
            r5 = 0
            goto L30
        L2e:
            r5 = 0
        L2f:
            r6 = 0
        L30:
            boolean r0 = r4.getClipToPadding()
            if (r0 == 0) goto L4d
            androidx.recyclerview.widget.i r0 = r4.g
            androidx.recyclerview.widget.m r3 = r4.c
            int r3 = r3.m()
            int r3 = r3 - r6
            r0.f = r3
            androidx.recyclerview.widget.i r6 = r4.g
            androidx.recyclerview.widget.m r0 = r4.c
            int r0 = r0.i()
            int r0 = r0 + r5
            r6.g = r0
            goto L5d
        L4d:
            androidx.recyclerview.widget.i r0 = r4.g
            androidx.recyclerview.widget.m r3 = r4.c
            int r3 = r3.h()
            int r3 = r3 + r5
            r0.g = r3
            androidx.recyclerview.widget.i r5 = r4.g
            int r6 = -r6
            r5.f = r6
        L5d:
            androidx.recyclerview.widget.i r5 = r4.g
            r5.h = r1
            r5.a = r2
            androidx.recyclerview.widget.m r6 = r4.c
            int r6 = r6.k()
            if (r6 != 0) goto L74
            androidx.recyclerview.widget.m r6 = r4.c
            int r6 = r6.h()
            if (r6 != 0) goto L74
            r1 = 1
        L74:
            r5.i = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.d0(int, androidx.recyclerview.widget.RecyclerView$a0):void");
    }

    public void e0(int i) {
        this.f = i / this.a;
        this.r = View.MeasureSpec.makeMeasureSpec(i, this.d.k());
    }

    public final void f0(f fVar, int i, int i2) {
        int iL = fVar.l();
        if (i == -1) {
            if (fVar.q() + iL <= i2) {
                this.j.set(fVar.e, false);
            }
        } else if (fVar.m() - iL >= i2) {
            this.j.set(fVar.e, false);
        }
    }

    public final void g(View view) {
        for (int i = this.a - 1; i >= 0; i--) {
            this.b[i].a(view);
        }
    }

    public final int g0(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p generateDefaultLayoutParams() {
        return this.e == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int getColumnCountForAccessibility(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return this.e == 1 ? this.a : super.getColumnCountForAccessibility(vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int getRowCountForAccessibility(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return this.e == 0 ? this.a : super.getRowCountForAccessibility(vVar, a0Var);
    }

    public int getSpanCount() {
        return this.a;
    }

    public final void h(b bVar) {
        e eVar = this.q;
        int i = eVar.c;
        if (i > 0) {
            if (i == this.a) {
                for (int i2 = 0; i2 < this.a; i2++) {
                    this.b[i2].e();
                    e eVar2 = this.q;
                    int i3 = eVar2.d[i2];
                    if (i3 != Integer.MIN_VALUE) {
                        i3 += eVar2.i ? this.c.i() : this.c.m();
                    }
                    this.b[i2].x(i3);
                }
            } else {
                eVar.b();
                e eVar3 = this.q;
                eVar3.a = eVar3.b;
            }
        }
        e eVar4 = this.q;
        this.p = eVar4.j;
        setReverseLayout(eVar4.h);
        X();
        e eVar5 = this.q;
        int i4 = eVar5.a;
        if (i4 != -1) {
            this.k = i4;
            bVar.c = eVar5.i;
        } else {
            bVar.c = this.i;
        }
        if (eVar5.e > 1) {
            d dVar = this.m;
            dVar.a = eVar5.f;
            dVar.b = eVar5.g;
        }
    }

    public boolean i() {
        int iN = this.b[0].n(Integer.MIN_VALUE);
        for (int i = 1; i < this.a; i++) {
            if (this.b[i].n(Integer.MIN_VALUE) != iN) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean isAutoMeasureEnabled() {
        return this.n != 0;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public boolean j() {
        int iR = this.b[0].r(Integer.MIN_VALUE);
        for (int i = 1; i < this.a; i++) {
            if (this.b[i].r(Integer.MIN_VALUE) != iR) {
                return false;
            }
        }
        return true;
    }

    public final void k(View view, c cVar, i iVar) {
        if (iVar.e == 1) {
            if (cVar.f) {
                g(view);
                return;
            } else {
                cVar.e.a(view);
                return;
            }
        }
        if (cVar.f) {
            S(view);
        } else {
            cVar.e.w(view);
        }
    }

    public final int l(int i) {
        if (getChildCount() == 0) {
            return this.i ? 1 : -1;
        }
        return (i < D()) != this.i ? -1 : 1;
    }

    public boolean m() {
        int iD;
        int iE;
        if (getChildCount() == 0 || this.n == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.i) {
            iD = E();
            iE = D();
        } else {
            iD = D();
            iE = E();
        }
        if (iD == 0 && L() != null) {
            this.m.b();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
        if (!this.u) {
            return false;
        }
        int i = this.i ? -1 : 1;
        int i2 = iE + 1;
        d.a aVarE = this.m.e(iD, i2, i, true);
        if (aVarE == null) {
            this.u = false;
            this.m.d(i2);
            return false;
        }
        d.a aVarE2 = this.m.e(iD, aVarE.a, i * (-1), true);
        if (aVarE2 == null) {
            this.m.d(aVarE.a);
        } else {
            this.m.d(aVarE2.a + 1);
        }
        requestSimpleAnimationsInNextLayout();
        requestLayout();
        return true;
    }

    public final boolean n(f fVar) {
        if (this.i) {
            if (fVar.m() < this.c.i()) {
                ArrayList arrayList = fVar.a;
                return !fVar.p((View) arrayList.get(arrayList.size() - 1)).f;
            }
        } else if (fVar.q() > this.c.m()) {
            return !fVar.p((View) fVar.a.get(0)).f;
        }
        return false;
    }

    public final int o(RecyclerView.a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return p.a(a0Var, this.c, x(!this.v), w(!this.v), this, this.v);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void offsetChildrenHorizontal(int i) {
        super.offsetChildrenHorizontal(i);
        for (int i2 = 0; i2 < this.a; i2++) {
            this.b[i2].t(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void offsetChildrenVertical(int i) {
        super.offsetChildrenVertical(i);
        for (int i2 = 0; i2 < this.a; i2++) {
            this.b[i2].t(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.onDetachedFromWindow(recyclerView, vVar);
        removeCallbacks(this.x);
        for (int i = 0; i < this.a; i++) {
            this.b[i].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View onFocusSearchFailed(View view, int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        View viewFindContainingItemView;
        View viewO;
        if (getChildCount() == 0 || (viewFindContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        X();
        int iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i);
        if (iConvertFocusDirectionToLayoutDirection == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewFindContainingItemView.getLayoutParams();
        boolean z = cVar.f;
        f fVar = cVar.e;
        int iE = iConvertFocusDirectionToLayoutDirection == 1 ? E() : D();
        d0(iE, a0Var);
        Y(iConvertFocusDirectionToLayoutDirection);
        i iVar = this.g;
        iVar.c = iVar.d + iE;
        iVar.b = (int) (this.c.n() * 0.33333334f);
        i iVar2 = this.g;
        iVar2.h = true;
        iVar2.a = false;
        u(vVar, iVar2, a0Var);
        this.o = this.i;
        if (!z && (viewO = fVar.o(iE, iConvertFocusDirectionToLayoutDirection)) != null && viewO != viewFindContainingItemView) {
            return viewO;
        }
        if (Q(iConvertFocusDirectionToLayoutDirection)) {
            for (int i2 = this.a - 1; i2 >= 0; i2--) {
                View viewO2 = this.b[i2].o(iE, iConvertFocusDirectionToLayoutDirection);
                if (viewO2 != null && viewO2 != viewFindContainingItemView) {
                    return viewO2;
                }
            }
        } else {
            for (int i3 = 0; i3 < this.a; i3++) {
                View viewO3 = this.b[i3].o(iE, iConvertFocusDirectionToLayoutDirection);
                if (viewO3 != null && viewO3 != viewFindContainingItemView) {
                    return viewO3;
                }
            }
        }
        boolean z2 = (this.h ^ true) == (iConvertFocusDirectionToLayoutDirection == -1);
        if (!z) {
            View viewFindViewByPosition = findViewByPosition(z2 ? fVar.f() : fVar.h());
            if (viewFindViewByPosition != null && viewFindViewByPosition != viewFindContainingItemView) {
                return viewFindViewByPosition;
            }
        }
        if (Q(iConvertFocusDirectionToLayoutDirection)) {
            for (int i4 = this.a - 1; i4 >= 0; i4--) {
                if (i4 != fVar.e) {
                    View viewFindViewByPosition2 = findViewByPosition(z2 ? this.b[i4].f() : this.b[i4].h());
                    if (viewFindViewByPosition2 != null && viewFindViewByPosition2 != viewFindContainingItemView) {
                        return viewFindViewByPosition2;
                    }
                }
            }
        } else {
            for (int i5 = 0; i5 < this.a; i5++) {
                View viewFindViewByPosition3 = findViewByPosition(z2 ? this.b[i5].f() : this.b[i5].h());
                if (viewFindViewByPosition3 != null && viewFindViewByPosition3 != viewFindContainingItemView) {
                    return viewFindViewByPosition3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewX = x(false);
            View viewW = w(false);
            if (viewX == null || viewW == null) {
                return;
            }
            int position = getPosition(viewX);
            int position2 = getPosition(viewW);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.v vVar, RecyclerView.a0 a0Var, View view, g0 g0Var) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, g0Var);
            return;
        }
        c cVar = (c) layoutParams;
        if (this.e == 0) {
            g0Var.Z(g0.c.a(cVar.e(), cVar.f ? this.a : 1, -1, -1, false, false));
        } else {
            g0Var.Z(g0.c.a(-1, -1, cVar.e(), cVar.f ? this.a : 1, false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        K(i, i2, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsChanged(RecyclerView recyclerView) {
        this.m.b();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        K(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        K(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        K(i, i2, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onLayoutChildren(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        P(vVar, a0Var, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onLayoutCompleted(RecyclerView.a0 a0Var) {
        super.onLayoutCompleted(a0Var);
        this.k = -1;
        this.l = Integer.MIN_VALUE;
        this.q = null;
        this.t.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.q = (e) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable onSaveInstanceState() {
        int iR;
        int iM;
        int[] iArr;
        if (this.q != null) {
            return new e(this.q);
        }
        e eVar = new e();
        eVar.h = this.h;
        eVar.i = this.o;
        eVar.j = this.p;
        d dVar = this.m;
        if (dVar == null || (iArr = dVar.a) == null) {
            eVar.e = 0;
        } else {
            eVar.f = iArr;
            eVar.e = iArr.length;
            eVar.g = dVar.b;
        }
        if (getChildCount() > 0) {
            eVar.a = this.o ? E() : D();
            eVar.b = y();
            int i = this.a;
            eVar.c = i;
            eVar.d = new int[i];
            for (int i2 = 0; i2 < this.a; i2++) {
                if (this.o) {
                    iR = this.b[i2].n(Integer.MIN_VALUE);
                    if (iR != Integer.MIN_VALUE) {
                        iM = this.c.i();
                        iR -= iM;
                    }
                } else {
                    iR = this.b[i2].r(Integer.MIN_VALUE);
                    if (iR != Integer.MIN_VALUE) {
                        iM = this.c.m();
                        iR -= iM;
                    }
                }
                eVar.d[i2] = iR;
            }
        } else {
            eVar.a = -1;
            eVar.b = -1;
            eVar.c = 0;
        }
        return eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onScrollStateChanged(int i) {
        if (i == 0) {
            m();
        }
    }

    public final int p(RecyclerView.a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return p.b(a0Var, this.c, x(!this.v), w(!this.v), this, this.v, this.i);
    }

    public final int q(RecyclerView.a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return p.c(a0Var, this.c, x(!this.v), w(!this.v), this, this.v);
    }

    public final d.a r(int i) {
        d.a aVar = new d.a();
        aVar.c = new int[this.a];
        for (int i2 = 0; i2 < this.a; i2++) {
            aVar.c[i2] = i - this.b[i2].n(i);
        }
        return aVar;
    }

    public final d.a s(int i) {
        d.a aVar = new d.a();
        aVar.c = new int[this.a];
        for (int i2 = 0; i2 < this.a; i2++) {
            aVar.c[i2] = this.b[i2].r(i) - i;
        }
        return aVar;
    }

    public int scrollBy(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        R(i, a0Var);
        int iU = u(vVar, this.g, a0Var);
        if (this.g.b >= iU) {
            i = i < 0 ? -iU : iU;
        }
        this.c.r(-i);
        this.o = this.i;
        i iVar = this.g;
        iVar.b = 0;
        T(vVar, iVar);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int scrollHorizontallyBy(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return scrollBy(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void scrollToPosition(int i) {
        e eVar = this.q;
        if (eVar != null && eVar.a != i) {
            eVar.a();
        }
        this.k = i;
        this.l = Integer.MIN_VALUE;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int scrollVerticallyBy(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return scrollBy(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        int iChooseSize;
        int iChooseSize2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.e == 1) {
            iChooseSize2 = RecyclerView.o.chooseSize(i2, rect.height() + paddingTop, getMinimumHeight());
            iChooseSize = RecyclerView.o.chooseSize(i, (this.f * this.a) + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.o.chooseSize(i, rect.width() + paddingLeft, getMinimumWidth());
            iChooseSize2 = RecyclerView.o.chooseSize(i2, (this.f * this.a) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    public void setOrientation(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i == this.e) {
            return;
        }
        this.e = i;
        m mVar = this.c;
        this.c = this.d;
        this.d = mVar;
        requestLayout();
    }

    public void setReverseLayout(boolean z) {
        assertNotInLayoutOrScroll(null);
        e eVar = this.q;
        if (eVar != null && eVar.h != z) {
            eVar.h = z;
        }
        this.h = z;
        requestLayout();
    }

    public void setSpanCount(int i) {
        assertNotInLayoutOrScroll(null);
        if (i != this.a) {
            M();
            this.a = i;
            this.j = new BitSet(this.a);
            this.b = new f[this.a];
            for (int i2 = 0; i2 < this.a; i2++) {
                this.b[i2] = new f(i2);
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i) {
        j jVar = new j(recyclerView.getContext());
        jVar.setTargetPosition(i);
        startSmoothScroll(jVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean supportsPredictiveItemAnimations() {
        return this.q == null;
    }

    public final void t() {
        this.c = m.b(this, this.e);
        this.d = m.b(this, 1 - this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    public final int u(RecyclerView.v vVar, i iVar, RecyclerView.a0 a0Var) {
        int i;
        f fVarJ;
        int iE;
        int i2;
        int iE2;
        int iE3;
        ?? r9 = 0;
        this.j.set(0, this.a, true);
        if (this.g.i) {
            i = iVar.e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i = iVar.e == 1 ? iVar.g + iVar.b : iVar.f - iVar.b;
        }
        Z(iVar.e, i);
        int i3 = this.i ? this.c.i() : this.c.m();
        boolean z = false;
        while (iVar.a(a0Var) && (this.g.i || !this.j.isEmpty())) {
            View viewB = iVar.b(vVar);
            c cVar = (c) viewB.getLayoutParams();
            int iA = cVar.a();
            int iG = this.m.g(iA);
            boolean z2 = iG == -1;
            if (z2) {
                fVarJ = cVar.f ? this.b[r9] : J(iVar);
                this.m.n(iA, fVarJ);
            } else {
                fVarJ = this.b[iG];
            }
            f fVar = fVarJ;
            cVar.e = fVar;
            if (iVar.e == 1) {
                addView(viewB);
            } else {
                addView(viewB, r9);
            }
            O(viewB, cVar, r9);
            if (iVar.e == 1) {
                int iF = cVar.f ? F(i3) : fVar.n(i3);
                int iE4 = this.c.e(viewB) + iF;
                if (z2 && cVar.f) {
                    d.a aVarR = r(iF);
                    aVarR.b = -1;
                    aVarR.a = iA;
                    this.m.a(aVarR);
                }
                i2 = iE4;
                iE = iF;
            } else {
                int I = cVar.f ? I(i3) : fVar.r(i3);
                iE = I - this.c.e(viewB);
                if (z2 && cVar.f) {
                    d.a aVarS = s(I);
                    aVarS.b = 1;
                    aVarS.a = iA;
                    this.m.a(aVarS);
                }
                i2 = I;
            }
            if (cVar.f && iVar.d == -1) {
                if (z2) {
                    this.u = true;
                } else {
                    if (!(iVar.e == 1 ? i() : j())) {
                        d.a aVarF = this.m.f(iA);
                        if (aVarF != null) {
                            aVarF.d = true;
                        }
                        this.u = true;
                    }
                }
            }
            k(viewB, cVar, iVar);
            if (isLayoutRTL() && this.e == 1) {
                int i4 = cVar.f ? this.d.i() : this.d.i() - (((this.a - 1) - fVar.e) * this.f);
                iE3 = i4;
                iE2 = i4 - this.d.e(viewB);
            } else {
                int iM = cVar.f ? this.d.m() : (fVar.e * this.f) + this.d.m();
                iE2 = iM;
                iE3 = this.d.e(viewB) + iM;
            }
            if (this.e == 1) {
                layoutDecoratedWithMargins(viewB, iE2, iE, iE3, i2);
            } else {
                layoutDecoratedWithMargins(viewB, iE, iE2, i2, iE3);
            }
            if (cVar.f) {
                Z(this.g.e, i);
            } else {
                f0(fVar, this.g.e, i);
            }
            T(vVar, this.g);
            if (this.g.h && viewB.hasFocusable()) {
                if (cVar.f) {
                    this.j.clear();
                } else {
                    this.j.set(fVar.e, false);
                }
            }
            z = true;
            r9 = 0;
        }
        if (!z) {
            T(vVar, this.g);
        }
        int iM2 = this.g.e == -1 ? this.c.m() - I(this.c.m()) : F(this.c.i()) - this.c.i();
        if (iM2 > 0) {
            return Math.min(iVar.b, iM2);
        }
        return 0;
    }

    public final int v(int i) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            int position = getPosition(getChildAt(i2));
            if (position >= 0 && position < i) {
                return position;
            }
        }
        return 0;
    }

    public View w(boolean z) {
        int iM = this.c.m();
        int i = this.c.i();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int iG = this.c.g(childAt);
            int iD = this.c.d(childAt);
            if (iD > iM && iG < i) {
                if (iD <= i || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public View x(boolean z) {
        int iM = this.c.m();
        int i = this.c.i();
        int childCount = getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int iG = this.c.g(childAt);
            if (this.c.d(childAt) > iM && iG < i) {
                if (iG >= iM || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public int y() {
        View viewW = this.i ? w(true) : x(true);
        if (viewW == null) {
            return -1;
        }
        return getPosition(viewW);
    }

    public int[] z(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.a];
        } else if (iArr.length < this.a) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.a + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.a; i++) {
            iArr[i] = this.b[i].g();
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    public static class d {
        public int[] a;
        public List b;

        public void a(a aVar) {
            if (this.b == null) {
                this.b = new ArrayList();
            }
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                a aVar2 = (a) this.b.get(i);
                if (aVar2.a == aVar.a) {
                    this.b.remove(i);
                }
                if (aVar2.a >= aVar.a) {
                    this.b.add(i, aVar);
                    return;
                }
            }
            this.b.add(aVar);
        }

        public void b() {
            int[] iArr = this.a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.b = null;
        }

        public void c(int i) {
            int[] iArr = this.a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i >= iArr.length) {
                int[] iArr3 = new int[o(i)];
                this.a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        public int d(int i) {
            List list = this.b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (((a) this.b.get(size)).a >= i) {
                        this.b.remove(size);
                    }
                }
            }
            return h(i);
        }

        public a e(int i, int i2, int i3, boolean z) {
            List list = this.b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                a aVar = (a) this.b.get(i4);
                int i5 = aVar.a;
                if (i5 >= i2) {
                    return null;
                }
                if (i5 >= i && (i3 == 0 || aVar.b == i3 || (z && aVar.d))) {
                    return aVar;
                }
            }
            return null;
        }

        public a f(int i) {
            List list = this.b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.b.get(size);
                if (aVar.a == i) {
                    return aVar;
                }
            }
            return null;
        }

        public int g(int i) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        public int h(int i) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            int i2 = i(i);
            if (i2 == -1) {
                int[] iArr2 = this.a;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.a.length;
            }
            int i3 = i2 + 1;
            Arrays.fill(this.a, i, i3, -1);
            return i3;
        }

        public final int i(int i) {
            if (this.b == null) {
                return -1;
            }
            a aVarF = f(i);
            if (aVarF != null) {
                this.b.remove(aVarF);
            }
            int size = this.b.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                }
                if (((a) this.b.get(i2)).a >= i) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return -1;
            }
            a aVar = (a) this.b.get(i2);
            this.b.remove(i2);
            return aVar.a;
        }

        public void j(int i, int i2) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            c(i3);
            int[] iArr2 = this.a;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.a, i, i3, -1);
            l(i, i2);
        }

        public void k(int i, int i2) {
            int[] iArr = this.a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            c(i3);
            int[] iArr2 = this.a;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.a;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            m(i, i2);
        }

        public final void l(int i, int i2) {
            List list = this.b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.b.get(size);
                int i3 = aVar.a;
                if (i3 >= i) {
                    aVar.a = i3 + i2;
                }
            }
        }

        public final void m(int i, int i2) {
            List list = this.b;
            if (list == null) {
                return;
            }
            int i3 = i + i2;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.b.get(size);
                int i4 = aVar.a;
                if (i4 >= i) {
                    if (i4 < i3) {
                        this.b.remove(size);
                    } else {
                        aVar.a = i4 - i2;
                    }
                }
            }
        }

        public void n(int i, f fVar) {
            c(i);
            this.a[i] = fVar.e;
        }

        public int o(int i) {
            int length = this.a.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }

        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0026a();
            public int a;
            public int b;
            public int[] c;
            public boolean d;

            /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            public static class C0026a implements Parcelable.Creator {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public a[] newArray(int i) {
                    return new a[i];
                }
            }

            public a(Parcel parcel) {
                this.a = parcel.readInt();
                this.b = parcel.readInt();
                this.d = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    this.c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            public int a(int i) {
                int[] iArr = this.c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.a + ", mGapDir=" + this.b + ", mHasUnwantedGapAfter=" + this.d + ", mGapPerSpan=" + Arrays.toString(this.c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.a);
                parcel.writeInt(this.b);
                parcel.writeInt(this.d ? 1 : 0);
                int[] iArr = this.c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.c);
                }
            }

            public a() {
            }
        }
    }
}
