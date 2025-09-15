package androidx.mediarouter.app;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.mediarouter.R$dimen;
import androidx.mediarouter.R$id;
import androidx.mediarouter.R$integer;
import androidx.mediarouter.R$layout;
import androidx.mediarouter.R$string;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import h0.p0;
import h0.s0;
import h0.t0;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class h extends androidx.appcompat.app.j {
    public static final boolean O = Log.isLoggable("MediaRouteCtrlDialog", 3);
    public View A;
    public ImageView B;
    public TextView C;
    public TextView D;
    public String E;
    public MediaControllerCompat F;
    public e G;
    public MediaDescriptionCompat H;
    public d I;
    public Bitmap J;
    public Uri K;
    public boolean L;
    public Bitmap M;
    public int N;
    public final t0 a;
    public final g b;
    public s0 c;
    public t0.i d;
    public final List e;
    public final List f;
    public final List g;
    public final List h;
    public Context i;
    public boolean j;
    public boolean k;
    public long l;
    public final Handler m;
    public RecyclerView n;
    public C0025h o;
    public j p;
    public Map q;
    public t0.i r;

    /* renamed from: s, reason: collision with root package name */
    public Map f24s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public ImageButton x;
    public Button y;
    public ImageView z;

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                h.this.o();
                return;
            }
            if (i != 2) {
                return;
            }
            h hVar = h.this;
            if (hVar.r != null) {
                hVar.r = null;
                hVar.p();
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.dismiss();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (h.this.d.C()) {
                h.this.a.x(2);
            }
            h.this.dismiss();
        }
    }

    public class d extends AsyncTask {
        public final Bitmap a;
        public final Uri b;
        public int c;

        public d() {
            MediaDescriptionCompat mediaDescriptionCompat = h.this.H;
            Bitmap bitmapB = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.b();
            this.a = h.d(bitmapB) ? null : bitmapB;
            MediaDescriptionCompat mediaDescriptionCompat2 = h.this.H;
            this.b = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.c() : null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00ba  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00c8  */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v3, types: [java.io.InputStream] */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public android.graphics.Bitmap doInBackground(java.lang.Void... r8) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 253
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.mediarouter.app.h.d.doInBackground(java.lang.Void[]):android.graphics.Bitmap");
        }

        public Bitmap b() {
            return this.a;
        }

        public Uri c() {
            return this.b;
        }

        @Override // android.os.AsyncTask
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            h hVar = h.this;
            hVar.I = null;
            if (u.d.a(hVar.J, this.a) && u.d.a(h.this.K, this.b)) {
                return;
            }
            h hVar2 = h.this;
            hVar2.J = this.a;
            hVar2.M = bitmap;
            hVar2.K = this.b;
            hVar2.N = this.c;
            hVar2.L = true;
            hVar2.m();
        }

        public final InputStream e(Uri uri) throws IOException {
            InputStream inputStreamOpenInputStream;
            String lowerCase = uri.getScheme().toLowerCase();
            if ("android.resource".equals(lowerCase) || "content".equals(lowerCase) || "file".equals(lowerCase)) {
                inputStreamOpenInputStream = h.this.i.getContentResolver().openInputStream(uri);
            } else {
                URLConnection uRLConnectionOpenConnection = new URL(uri.toString()).openConnection();
                uRLConnectionOpenConnection.setConnectTimeout(30000);
                uRLConnectionOpenConnection.setReadTimeout(30000);
                inputStreamOpenInputStream = uRLConnectionOpenConnection.getInputStream();
            }
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            return new BufferedInputStream(inputStreamOpenInputStream);
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            h.this.b();
        }
    }

    public final class e extends MediaControllerCompat.a {
        public e() {
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public void d(MediaMetadataCompat mediaMetadataCompat) {
            h.this.H = mediaMetadataCompat == null ? null : mediaMetadataCompat.e();
            h.this.g();
            h.this.m();
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public void i() {
            h hVar = h.this;
            MediaControllerCompat mediaControllerCompat = hVar.F;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.g(hVar.G);
                h.this.F = null;
            }
        }
    }

    public abstract class f extends RecyclerView.d0 {
        public t0.i a;
        public final ImageButton b;
        public final MediaRouteVolumeSlider c;

        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                h hVar = h.this;
                if (hVar.r != null) {
                    hVar.m.removeMessages(2);
                }
                f fVar = f.this;
                h.this.r = fVar.a;
                boolean z = !view.isActivated();
                int iC = z ? 0 : f.this.c();
                f.this.d(z);
                f.this.c.setProgress(iC);
                f.this.a.G(iC);
                h.this.m.sendEmptyMessageDelayed(2, 500L);
            }
        }

        public f(View view, ImageButton imageButton, MediaRouteVolumeSlider mediaRouteVolumeSlider) {
            super(view);
            this.b = imageButton;
            this.c = mediaRouteVolumeSlider;
            imageButton.setImageDrawable(androidx.mediarouter.app.i.k(h.this.i));
            androidx.mediarouter.app.i.v(h.this.i, mediaRouteVolumeSlider);
        }

        public void b(t0.i iVar) {
            this.a = iVar;
            int iS = iVar.s();
            this.b.setActivated(iS == 0);
            this.b.setOnClickListener(new a());
            this.c.setTag(this.a);
            this.c.setMax(iVar.u());
            this.c.setProgress(iS);
            this.c.setOnSeekBarChangeListener(h.this.p);
        }

        public int c() {
            Integer num = (Integer) h.this.f24s.get(this.a.k());
            if (num == null) {
                return 1;
            }
            return Math.max(1, num.intValue());
        }

        public void d(boolean z) {
            if (this.b.isActivated() == z) {
                return;
            }
            this.b.setActivated(z);
            if (z) {
                h.this.f24s.put(this.a.k(), Integer.valueOf(this.c.getProgress()));
            } else {
                h.this.f24s.remove(this.a.k());
            }
        }

        public void e() {
            int iS = this.a.s();
            d(iS == 0);
            this.c.setProgress(iS);
        }
    }

    public final class g extends t0.b {
        public g() {
        }

        public void onRouteAdded(t0 t0Var, t0.i iVar) {
            h.this.o();
        }

        public void onRouteChanged(t0 t0Var, t0.i iVar) {
            boolean z;
            t0.i.a aVarH;
            if (iVar != h.this.d || iVar.g() == null) {
                z = false;
            } else {
                for (t0.i iVar2 : iVar.q().f()) {
                    if (!h.this.d.l().contains(iVar2) && (aVarH = h.this.d.h(iVar2)) != null && aVarH.b() && !h.this.f.contains(iVar2)) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            if (!z) {
                h.this.o();
            } else {
                h.this.p();
                h.this.n();
            }
        }

        public void onRouteRemoved(t0 t0Var, t0.i iVar) {
            h.this.o();
        }

        public void onRouteSelected(t0 t0Var, t0.i iVar) {
            h hVar = h.this;
            hVar.d = iVar;
            hVar.t = false;
            hVar.p();
            h.this.n();
        }

        public void onRouteUnselected(t0 t0Var, t0.i iVar) {
            h.this.o();
        }

        public void onRouteVolumeChanged(t0 t0Var, t0.i iVar) {
            f fVar;
            int iS = iVar.s();
            if (h.O) {
                StringBuilder sb = new StringBuilder();
                sb.append("onRouteVolumeChanged(), route.getVolume:");
                sb.append(iS);
            }
            h hVar = h.this;
            if (hVar.r == iVar || (fVar = (f) hVar.q.get(iVar.k())) == null) {
                return;
            }
            fVar.e();
        }
    }

    /* renamed from: androidx.mediarouter.app.h$h, reason: collision with other inner class name */
    public final class C0025h extends RecyclerView.g {
        public final LayoutInflater b;
        public final Drawable c;
        public final Drawable d;
        public final Drawable e;
        public final Drawable f;
        public f g;
        public final int h;
        public final ArrayList a = new ArrayList();
        public final Interpolator i = new AccelerateDecelerateInterpolator();

        /* renamed from: androidx.mediarouter.app.h$h$a */
        public class a extends Animation {
            public final /* synthetic */ int a;
            public final /* synthetic */ int b;
            public final /* synthetic */ View c;

            public a(int i, int i2, View view) {
                this.a = i;
                this.b = i2;
                this.c = view;
            }

            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                int i = this.a;
                h.h(this.c, this.b + ((int) ((i - r0) * f)));
            }
        }

        /* renamed from: androidx.mediarouter.app.h$h$b */
        public class b implements Animation.AnimationListener {
            public b() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                h hVar = h.this;
                hVar.u = false;
                hVar.p();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                h.this.u = true;
            }
        }

        /* renamed from: androidx.mediarouter.app.h$h$c */
        public class c extends RecyclerView.d0 {
            public final View a;
            public final ImageView b;
            public final ProgressBar c;
            public final TextView d;
            public final float e;
            public t0.i f;

            /* renamed from: androidx.mediarouter.app.h$h$c$a */
            public class a implements View.OnClickListener {
                public a() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    c cVar = c.this;
                    h.this.a.w(cVar.f);
                    c.this.b.setVisibility(4);
                    c.this.c.setVisibility(0);
                }
            }

            public c(View view) {
                super(view);
                this.a = view;
                this.b = (ImageView) view.findViewById(R$id.mr_cast_group_icon);
                ProgressBar progressBar = (ProgressBar) view.findViewById(R$id.mr_cast_group_progress_bar);
                this.c = progressBar;
                this.d = (TextView) view.findViewById(R$id.mr_cast_group_name);
                this.e = androidx.mediarouter.app.i.h(h.this.i);
                androidx.mediarouter.app.i.t(h.this.i, progressBar);
            }

            public void b(f fVar) {
                t0.i iVar = (t0.i) fVar.a();
                this.f = iVar;
                this.b.setVisibility(0);
                this.c.setVisibility(4);
                this.a.setAlpha(c(iVar) ? 1.0f : this.e);
                this.a.setOnClickListener(new a());
                this.b.setImageDrawable(C0025h.this.c(iVar));
                this.d.setText(iVar.m());
            }

            public final boolean c(t0.i iVar) {
                List listL = h.this.d.l();
                return (listL.size() == 1 && listL.get(0) == iVar) ? false : true;
            }
        }

        /* renamed from: androidx.mediarouter.app.h$h$d */
        public class d extends f {
            public final TextView e;
            public final int f;

            public d(View view) throws Resources.NotFoundException {
                super(view, (ImageButton) view.findViewById(R$id.mr_cast_mute_button), (MediaRouteVolumeSlider) view.findViewById(R$id.mr_cast_volume_slider));
                this.e = (TextView) view.findViewById(R$id.mr_group_volume_route_name);
                Resources resources = h.this.i.getResources();
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                TypedValue typedValue = new TypedValue();
                resources.getValue(R$dimen.mr_dynamic_volume_group_list_item_height, typedValue, true);
                this.f = (int) typedValue.getDimension(displayMetrics);
            }

            public void f(f fVar) {
                h.h(this.itemView, C0025h.this.e() ? this.f : 0);
                t0.i iVar = (t0.i) fVar.a();
                super.b(iVar);
                this.e.setText(iVar.m());
            }

            public int g() {
                return this.f;
            }
        }

        /* renamed from: androidx.mediarouter.app.h$h$e */
        public class e extends RecyclerView.d0 {
            public final TextView a;

            public e(View view) {
                super(view);
                this.a = (TextView) view.findViewById(R$id.mr_cast_header_name);
            }

            public void b(f fVar) {
                this.a.setText(fVar.a().toString());
            }
        }

        /* renamed from: androidx.mediarouter.app.h$h$f */
        public class f {
            public final Object a;
            public final int b;

            public f(Object obj, int i) {
                this.a = obj;
                this.b = i;
            }

            public Object a() {
                return this.a;
            }

            public int b() {
                return this.b;
            }
        }

        /* renamed from: androidx.mediarouter.app.h$h$g */
        public class g extends f {
            public final View e;
            public final ImageView f;
            public final ProgressBar g;
            public final TextView h;
            public final RelativeLayout i;
            public final CheckBox j;
            public final float k;
            public final int l;
            public final int m;
            public final View.OnClickListener n;

            /* renamed from: androidx.mediarouter.app.h$h$g$a */
            public class a implements View.OnClickListener {
                public a() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    g gVar = g.this;
                    boolean z = !gVar.h(gVar.a);
                    boolean zY = g.this.a.y();
                    if (z) {
                        g gVar2 = g.this;
                        h.this.a.c(gVar2.a);
                    } else {
                        g gVar3 = g.this;
                        h.this.a.r(gVar3.a);
                    }
                    g.this.i(z, !zY);
                    if (zY) {
                        List listL = h.this.d.l();
                        for (t0.i iVar : g.this.a.l()) {
                            if (listL.contains(iVar) != z) {
                                f fVar = (f) h.this.q.get(iVar.k());
                                if (fVar instanceof g) {
                                    ((g) fVar).i(z, true);
                                }
                            }
                        }
                    }
                    g gVar4 = g.this;
                    C0025h.this.f(gVar4.a, z);
                }
            }

            public g(View view) throws Resources.NotFoundException {
                super(view, (ImageButton) view.findViewById(R$id.mr_cast_mute_button), (MediaRouteVolumeSlider) view.findViewById(R$id.mr_cast_volume_slider));
                this.n = new a();
                this.e = view;
                this.f = (ImageView) view.findViewById(R$id.mr_cast_route_icon);
                ProgressBar progressBar = (ProgressBar) view.findViewById(R$id.mr_cast_route_progress_bar);
                this.g = progressBar;
                this.h = (TextView) view.findViewById(R$id.mr_cast_route_name);
                this.i = (RelativeLayout) view.findViewById(R$id.mr_cast_volume_layout);
                CheckBox checkBox = (CheckBox) view.findViewById(R$id.mr_cast_checkbox);
                this.j = checkBox;
                checkBox.setButtonDrawable(androidx.mediarouter.app.i.e(h.this.i));
                androidx.mediarouter.app.i.t(h.this.i, progressBar);
                this.k = androidx.mediarouter.app.i.h(h.this.i);
                Resources resources = h.this.i.getResources();
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                TypedValue typedValue = new TypedValue();
                resources.getValue(R$dimen.mr_dynamic_dialog_row_height, typedValue, true);
                this.l = (int) typedValue.getDimension(displayMetrics);
                this.m = 0;
            }

            public void f(f fVar) {
                t0.i iVar = (t0.i) fVar.a();
                if (iVar == h.this.d && iVar.l().size() > 0) {
                    Iterator it = iVar.l().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        t0.i iVar2 = (t0.i) it.next();
                        if (!h.this.f.contains(iVar2)) {
                            iVar = iVar2;
                            break;
                        }
                    }
                }
                b(iVar);
                this.f.setImageDrawable(C0025h.this.c(iVar));
                this.h.setText(iVar.m());
                this.j.setVisibility(0);
                boolean zH = h(iVar);
                boolean zG = g(iVar);
                this.j.setChecked(zH);
                this.g.setVisibility(4);
                this.f.setVisibility(0);
                this.e.setEnabled(zG);
                this.j.setEnabled(zG);
                this.b.setEnabled(zG || zH);
                this.c.setEnabled(zG || zH);
                this.e.setOnClickListener(this.n);
                this.j.setOnClickListener(this.n);
                h.h(this.i, (!zH || this.a.y()) ? this.m : this.l);
                float f = 1.0f;
                this.e.setAlpha((zG || zH) ? 1.0f : this.k);
                CheckBox checkBox = this.j;
                if (!zG && zH) {
                    f = this.k;
                }
                checkBox.setAlpha(f);
            }

            public final boolean g(t0.i iVar) {
                if (h.this.h.contains(iVar)) {
                    return false;
                }
                if (h(iVar) && h.this.d.l().size() < 2) {
                    return false;
                }
                if (!h(iVar)) {
                    return true;
                }
                t0.i.a aVarH = h.this.d.h(iVar);
                return aVarH != null && aVarH.d();
            }

            public boolean h(t0.i iVar) {
                if (iVar.C()) {
                    return true;
                }
                t0.i.a aVarH = h.this.d.h(iVar);
                return aVarH != null && aVarH.a() == 3;
            }

            public void i(boolean z, boolean z2) {
                this.j.setEnabled(false);
                this.e.setEnabled(false);
                this.j.setChecked(z);
                if (z) {
                    this.f.setVisibility(4);
                    this.g.setVisibility(0);
                }
                if (z2) {
                    C0025h.this.a(this.i, z ? this.l : this.m);
                }
            }
        }

        public C0025h() {
            this.b = LayoutInflater.from(h.this.i);
            this.c = androidx.mediarouter.app.i.g(h.this.i);
            this.d = androidx.mediarouter.app.i.q(h.this.i);
            this.e = androidx.mediarouter.app.i.m(h.this.i);
            this.f = androidx.mediarouter.app.i.n(h.this.i);
            this.h = h.this.i.getResources().getInteger(R$integer.mr_cast_volume_slider_layout_animation_duration_ms);
            h();
        }

        public void a(View view, int i) {
            a aVar = new a(i, view.getLayoutParams().height, view);
            aVar.setAnimationListener(new b());
            aVar.setDuration(this.h);
            aVar.setInterpolator(this.i);
            view.startAnimation(aVar);
        }

        public final Drawable b(t0.i iVar) {
            int iF = iVar.f();
            return iF != 1 ? iF != 2 ? iVar.y() ? this.f : this.c : this.e : this.d;
        }

        public Drawable c(t0.i iVar) {
            Uri uriJ = iVar.j();
            if (uriJ != null) {
                try {
                    Drawable drawableCreateFromStream = Drawable.createFromStream(h.this.i.getContentResolver().openInputStream(uriJ), null);
                    if (drawableCreateFromStream != null) {
                        return drawableCreateFromStream;
                    }
                } catch (IOException unused) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Failed to load ");
                    sb.append(uriJ);
                }
            }
            return b(iVar);
        }

        public f d(int i) {
            return i == 0 ? this.g : (f) this.a.get(i - 1);
        }

        public boolean e() {
            return h.this.d.l().size() > 1;
        }

        public void f(t0.i iVar, boolean z) {
            List listL = h.this.d.l();
            int iMax = Math.max(1, listL.size());
            if (iVar.y()) {
                Iterator it = iVar.l().iterator();
                while (it.hasNext()) {
                    if (listL.contains((t0.i) it.next()) != z) {
                        iMax += z ? 1 : -1;
                    }
                }
            } else {
                iMax += z ? 1 : -1;
            }
            boolean zE = e();
            boolean z2 = iMax >= 2;
            if (zE != z2) {
                RecyclerView.d0 d0VarFindViewHolderForAdapterPosition = h.this.n.findViewHolderForAdapterPosition(0);
                if (d0VarFindViewHolderForAdapterPosition instanceof d) {
                    d dVar = (d) d0VarFindViewHolderForAdapterPosition;
                    a(dVar.itemView, z2 ? dVar.g() : 0);
                }
            }
        }

        public void g() {
            h.this.h.clear();
            h hVar = h.this;
            hVar.h.addAll(androidx.mediarouter.app.f.g(hVar.f, hVar.c()));
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public int getItemCount() {
            return this.a.size() + 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public int getItemViewType(int i) {
            return d(i).b();
        }

        public void h() {
            this.a.clear();
            this.g = new f(h.this.d, 1);
            if (h.this.e.isEmpty()) {
                this.a.add(new f(h.this.d, 3));
            } else {
                Iterator it = h.this.e.iterator();
                while (it.hasNext()) {
                    this.a.add(new f((t0.i) it.next(), 3));
                }
            }
            boolean z = false;
            if (!h.this.f.isEmpty()) {
                boolean z2 = false;
                for (t0.i iVar : h.this.f) {
                    if (!h.this.e.contains(iVar)) {
                        if (!z2) {
                            p0.b bVarG = h.this.d.g();
                            String strJ = bVarG != null ? bVarG.j() : null;
                            if (TextUtils.isEmpty(strJ)) {
                                strJ = h.this.i.getString(R$string.mr_dialog_groupable_header);
                            }
                            this.a.add(new f(strJ, 2));
                            z2 = true;
                        }
                        this.a.add(new f(iVar, 3));
                    }
                }
            }
            if (!h.this.g.isEmpty()) {
                for (t0.i iVar2 : h.this.g) {
                    t0.i iVar3 = h.this.d;
                    if (iVar3 != iVar2) {
                        if (!z) {
                            p0.b bVarG2 = iVar3.g();
                            String strK = bVarG2 != null ? bVarG2.k() : null;
                            if (TextUtils.isEmpty(strK)) {
                                strK = h.this.i.getString(R$string.mr_dialog_transferable_header);
                            }
                            this.a.add(new f(strK, 2));
                            z = true;
                        }
                        this.a.add(new f(iVar2, 4));
                    }
                }
            }
            g();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void onBindViewHolder(RecyclerView.d0 d0Var, int i) {
            int itemViewType = getItemViewType(i);
            f fVarD = d(i);
            if (itemViewType == 1) {
                h.this.q.put(((t0.i) fVarD.a()).k(), (f) d0Var);
                ((d) d0Var).f(fVarD);
            } else {
                if (itemViewType == 2) {
                    ((e) d0Var).b(fVarD);
                    return;
                }
                if (itemViewType != 3) {
                    if (itemViewType != 4) {
                        return;
                    }
                    ((c) d0Var).b(fVarD);
                } else {
                    h.this.q.put(((t0.i) fVarD.a()).k(), (f) d0Var);
                    ((g) d0Var).f(fVarD);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i) {
            if (i == 1) {
                return new d(this.b.inflate(R$layout.mr_cast_group_volume_item, viewGroup, false));
            }
            if (i == 2) {
                return new e(this.b.inflate(R$layout.mr_cast_header_item, viewGroup, false));
            }
            if (i == 3) {
                return new g(this.b.inflate(R$layout.mr_cast_route_item, viewGroup, false));
            }
            if (i != 4) {
                return null;
            }
            return new c(this.b.inflate(R$layout.mr_cast_group_item, viewGroup, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.g
        public void onViewRecycled(RecyclerView.d0 d0Var) {
            super.onViewRecycled(d0Var);
            h.this.q.values().remove(d0Var);
        }
    }

    public static final class i implements Comparator {
        public static final i a = new i();

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(t0.i iVar, t0.i iVar2) {
            return iVar.m().compareToIgnoreCase(iVar2.m());
        }
    }

    public class j implements SeekBar.OnSeekBarChangeListener {
        public j() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                t0.i iVar = (t0.i) seekBar.getTag();
                f fVar = (f) h.this.q.get(iVar.k());
                if (fVar != null) {
                    fVar.d(i == 0);
                }
                iVar.G(i);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            h hVar = h.this;
            if (hVar.r != null) {
                hVar.m.removeMessages(2);
            }
            h.this.r = (t0.i) seekBar.getTag();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            h.this.m.sendEmptyMessageDelayed(2, 500L);
        }
    }

    public h(Context context) {
        this(context, 0);
    }

    public static Bitmap a(Bitmap bitmap, float f2, Context context) {
        RenderScript renderScriptCreate = RenderScript.create(context);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
        Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        scriptIntrinsicBlurCreate.setRadius(f2);
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
        Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), true);
        allocationCreateTyped.copyTo(bitmapCopy);
        allocationCreateFromBitmap.destroy();
        allocationCreateTyped.destroy();
        scriptIntrinsicBlurCreate.destroy();
        renderScriptCreate.destroy();
        return bitmapCopy;
    }

    public static boolean d(Bitmap bitmap) {
        return bitmap != null && bitmap.isRecycled();
    }

    public static void h(View view, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i2;
        view.setLayoutParams(layoutParams);
    }

    public void b() {
        this.L = false;
        this.M = null;
        this.N = 0;
    }

    public List c() {
        ArrayList arrayList = new ArrayList();
        for (t0.i iVar : this.d.q().f()) {
            t0.i.a aVarH = this.d.h(iVar);
            if (aVarH != null && aVarH.b()) {
                arrayList.add(iVar);
            }
        }
        return arrayList;
    }

    public boolean e(t0.i iVar) {
        return !iVar.w() && iVar.x() && iVar.E(this.c) && this.d != iVar;
    }

    public void f(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (!e((t0.i) list.get(size))) {
                list.remove(size);
            }
        }
    }

    public void g() {
        MediaDescriptionCompat mediaDescriptionCompat = this.H;
        Bitmap bitmapB = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.b();
        MediaDescriptionCompat mediaDescriptionCompat2 = this.H;
        Uri uriC = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.c() : null;
        d dVar = this.I;
        Bitmap bitmapB2 = dVar == null ? this.J : dVar.b();
        d dVar2 = this.I;
        Uri uriC2 = dVar2 == null ? this.K : dVar2.c();
        if (bitmapB2 != bitmapB || (bitmapB2 == null && !u.d.a(uriC2, uriC))) {
            d dVar3 = this.I;
            if (dVar3 != null) {
                dVar3.cancel(true);
            }
            d dVar4 = new d();
            this.I = dVar4;
            dVar4.execute(new Void[0]);
        }
    }

    public final void i(MediaSessionCompat.Token token) {
        MediaControllerCompat mediaControllerCompat = this.F;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.g(this.G);
            this.F = null;
        }
        if (token != null && this.k) {
            MediaControllerCompat mediaControllerCompat2 = new MediaControllerCompat(this.i, token);
            this.F = mediaControllerCompat2;
            mediaControllerCompat2.e(this.G);
            MediaMetadataCompat mediaMetadataCompatA = this.F.a();
            this.H = mediaMetadataCompatA != null ? mediaMetadataCompatA.e() : null;
            g();
            m();
        }
    }

    public void j(s0 s0Var) {
        if (s0Var == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.c.equals(s0Var)) {
            return;
        }
        this.c = s0Var;
        if (this.k) {
            this.a.q(this.b);
            this.a.b(s0Var, this.b, 1);
            n();
        }
    }

    public final boolean k() {
        if (this.r != null || this.t || this.u) {
            return true;
        }
        return !this.j;
    }

    public void l() {
        getWindow().setLayout(androidx.mediarouter.app.f.c(this.i), androidx.mediarouter.app.f.a(this.i));
        this.J = null;
        this.K = null;
        g();
        m();
        o();
    }

    public void m() {
        if (k()) {
            this.w = true;
            return;
        }
        this.w = false;
        if (!this.d.C() || this.d.w()) {
            dismiss();
        }
        if (!this.L || d(this.M) || this.M == null) {
            if (d(this.M)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Can't set artwork image with recycled bitmap: ");
                sb.append(this.M);
            }
            this.B.setVisibility(8);
            this.A.setVisibility(8);
            this.z.setImageBitmap(null);
        } else {
            this.B.setVisibility(0);
            this.B.setImageBitmap(this.M);
            this.B.setBackgroundColor(this.N);
            this.A.setVisibility(0);
            this.z.setImageBitmap(a(this.M, 10.0f, this.i));
        }
        b();
        MediaDescriptionCompat mediaDescriptionCompat = this.H;
        CharSequence charSequenceF = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f();
        boolean z = !TextUtils.isEmpty(charSequenceF);
        MediaDescriptionCompat mediaDescriptionCompat2 = this.H;
        CharSequence charSequenceE = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.e() : null;
        boolean zIsEmpty = true ^ TextUtils.isEmpty(charSequenceE);
        if (z) {
            this.C.setText(charSequenceF);
        } else {
            this.C.setText(this.E);
        }
        if (!zIsEmpty) {
            this.D.setVisibility(8);
        } else {
            this.D.setText(charSequenceE);
            this.D.setVisibility(0);
        }
    }

    public void n() {
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.e.addAll(this.d.l());
        for (t0.i iVar : this.d.q().f()) {
            t0.i.a aVarH = this.d.h(iVar);
            if (aVarH != null) {
                if (aVarH.b()) {
                    this.f.add(iVar);
                }
                if (aVarH.c()) {
                    this.g.add(iVar);
                }
            }
        }
        f(this.f);
        f(this.g);
        List list = this.e;
        i iVar2 = i.a;
        Collections.sort(list, iVar2);
        Collections.sort(this.f, iVar2);
        Collections.sort(this.g, iVar2);
        this.o.h();
    }

    public void o() {
        if (this.k) {
            if (SystemClock.uptimeMillis() - this.l < 300) {
                this.m.removeMessages(1);
                this.m.sendEmptyMessageAtTime(1, this.l + 300);
            } else {
                if (k()) {
                    this.v = true;
                    return;
                }
                this.v = false;
                if (!this.d.C() || this.d.w()) {
                    dismiss();
                }
                this.l = SystemClock.uptimeMillis();
                this.o.g();
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.k = true;
        this.a.b(this.c, this.b, 1);
        n();
        i(this.a.j());
    }

    @Override // androidx.appcompat.app.j, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.mr_cast_dialog);
        androidx.mediarouter.app.i.s(this.i, this);
        ImageButton imageButton = (ImageButton) findViewById(R$id.mr_cast_close_button);
        this.x = imageButton;
        imageButton.setColorFilter(-1);
        this.x.setOnClickListener(new b());
        Button button = (Button) findViewById(R$id.mr_cast_stop_button);
        this.y = button;
        button.setTextColor(-1);
        this.y.setOnClickListener(new c());
        this.o = new C0025h();
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.mr_cast_list);
        this.n = recyclerView;
        recyclerView.setAdapter(this.o);
        this.n.setLayoutManager(new LinearLayoutManager(this.i));
        this.p = new j();
        this.q = new HashMap();
        this.f24s = new HashMap();
        this.z = (ImageView) findViewById(R$id.mr_cast_meta_background);
        this.A = findViewById(R$id.mr_cast_meta_black_scrim);
        this.B = (ImageView) findViewById(R$id.mr_cast_meta_art);
        TextView textView = (TextView) findViewById(R$id.mr_cast_meta_title);
        this.C = textView;
        textView.setTextColor(-1);
        TextView textView2 = (TextView) findViewById(R$id.mr_cast_meta_subtitle);
        this.D = textView2;
        textView2.setTextColor(-1);
        this.E = this.i.getResources().getString(R$string.mr_cast_dialog_title_view_placeholder);
        this.j = true;
        l();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k = false;
        this.a.q(this.b);
        this.m.removeCallbacksAndMessages(null);
        i(null);
    }

    public void p() {
        if (this.v) {
            o();
        }
        if (this.w) {
            m();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(Context context, int i2) {
        Context contextB = androidx.mediarouter.app.i.b(context, i2, false);
        super(contextB, androidx.mediarouter.app.i.c(contextB));
        this.c = s0.c;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.m = new a();
        Context context2 = getContext();
        this.i = context2;
        t0 t0VarI = t0.i(context2);
        this.a = t0VarI;
        this.b = new g();
        this.d = t0VarI.m();
        this.G = new e();
        i(t0VarI.j());
    }
}
