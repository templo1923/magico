package androidx.mediarouter.app;

import android.R;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import android.view.animation.TranslateAnimation;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.mediarouter.R$dimen;
import androidx.mediarouter.R$id;
import androidx.mediarouter.R$integer;
import androidx.mediarouter.R$interpolator;
import androidx.mediarouter.R$layout;
import androidx.mediarouter.R$string;
import androidx.mediarouter.app.OverlayListView;
import h0.s0;
import h0.t0;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class c extends androidx.appcompat.app.c {
    public static final boolean r0 = Log.isLoggable("MediaRouteCtrlDialog", 3);
    public static final int s0 = (int) TimeUnit.SECONDS.toMillis(30);
    public OverlayListView A;
    public r B;
    public List C;
    public Set D;
    public Set E;
    public Set F;
    public SeekBar G;
    public q H;
    public t0.i I;
    public int J;
    public int K;
    public int L;
    public final int M;
    public Map N;
    public MediaControllerCompat O;
    public o Q;
    public PlaybackStateCompat S;
    public MediaDescriptionCompat V;
    public n W;
    public Bitmap X;
    public Uri Y;
    public boolean Z;
    public final t0 a;
    public final p b;
    public Bitmap b0;
    public final t0.i c;
    public int c0;
    public Context d;
    public boolean d0;
    public boolean e;
    public boolean e0;
    public boolean f;
    public boolean f0;
    public int g;
    public boolean g0;
    public View h;
    public boolean h0;
    public Button i;
    public int i0;
    public Button j;
    public int j0;
    public ImageButton k;
    public int k0;
    public ImageButton l;
    public Interpolator l0;
    public MediaRouteExpandCollapseButton m;
    public Interpolator m0;
    public FrameLayout n;
    public Interpolator n0;
    public LinearLayout o;
    public Interpolator o0;
    public FrameLayout p;
    public final AccessibilityManager p0;
    public FrameLayout q;
    public Runnable q0;
    public ImageView r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f23s;
    public TextView t;
    public TextView u;
    public boolean v;
    public LinearLayout w;
    public RelativeLayout x;
    public LinearLayout y;
    public View z;

    public class a implements OverlayListView.a.InterfaceC0022a {
        public final /* synthetic */ t0.i a;

        public a(t0.i iVar) {
            this.a = iVar;
        }

        @Override // androidx.mediarouter.app.OverlayListView.a.InterfaceC0022a
        public void onAnimationEnd() {
            c.this.F.remove(this.a);
            c.this.B.notifyDataSetChanged();
        }
    }

    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            c.this.A.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            c.this.x();
        }
    }

    /* renamed from: androidx.mediarouter.app.c$c, reason: collision with other inner class name */
    public class AnimationAnimationListenerC0024c implements Animation.AnimationListener {
        public AnimationAnimationListenerC0024c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            c.this.h(true);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.w();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c.this.dismiss();
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws PendingIntent.CanceledException {
            PendingIntent pendingIntentC;
            MediaControllerCompat mediaControllerCompat = c.this.O;
            if (mediaControllerCompat == null || (pendingIntentC = mediaControllerCompat.c()) == null) {
                return;
            }
            try {
                pendingIntentC.send();
                c.this.dismiss();
            } catch (PendingIntent.CanceledException unused) {
                Log.e("MediaRouteCtrlDialog", pendingIntentC + " was not sent, it had been canceled.");
            }
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c cVar = c.this;
            boolean z = !cVar.f0;
            cVar.f0 = z;
            if (z) {
                cVar.A.setVisibility(0);
            }
            c.this.r();
            c.this.B(true);
        }
    }

    public class i implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ boolean a;

        public i(boolean z) {
            this.a = z;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            c.this.p.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            c cVar = c.this;
            if (cVar.g0) {
                cVar.h0 = true;
            } else {
                cVar.C(this.a);
            }
        }
    }

    public class j extends Animation {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ View c;

        public j(int i, int i2, View view) {
            this.a = i;
            this.b = i2;
            this.c = view;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            c.u(this.c, this.a - ((int) ((r3 - this.b) * f)));
        }
    }

    public class k implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ Map a;
        public final /* synthetic */ Map b;

        public k(Map map, Map map2) {
            this.a = map;
            this.b = map2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            c.this.A.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            c.this.b(this.a, this.b);
        }
    }

    public class l implements Animation.AnimationListener {
        public l() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            c.this.A.b();
            c cVar = c.this;
            cVar.A.postDelayed(cVar.q0, cVar.i0);
        }
    }

    public final class m implements View.OnClickListener {
        public m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlaybackStateCompat playbackStateCompat;
            int id = view.getId();
            if (id == 16908313 || id == 16908314) {
                if (c.this.c.C()) {
                    c.this.a.x(id == 16908313 ? 2 : 1);
                }
                c.this.dismiss();
                return;
            }
            if (id != R$id.mr_control_playback_ctrl) {
                if (id == R$id.mr_close) {
                    c.this.dismiss();
                    return;
                }
                return;
            }
            c cVar = c.this;
            if (cVar.O == null || (playbackStateCompat = cVar.S) == null) {
                return;
            }
            int i = 0;
            int i2 = playbackStateCompat.g() != 3 ? 0 : 1;
            if (i2 != 0 && c.this.n()) {
                c.this.O.d().a();
                i = R$string.mr_controller_pause;
            } else if (i2 != 0 && c.this.p()) {
                c.this.O.d().c();
                i = R$string.mr_controller_stop;
            } else if (i2 == 0 && c.this.o()) {
                c.this.O.d().b();
                i = R$string.mr_controller_play;
            }
            AccessibilityManager accessibilityManager = c.this.p0;
            if (accessibilityManager == null || !accessibilityManager.isEnabled() || i == 0) {
                return;
            }
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
            accessibilityEventObtain.setPackageName(c.this.d.getPackageName());
            accessibilityEventObtain.setClassName(m.class.getName());
            accessibilityEventObtain.getText().add(c.this.d.getString(i));
            c.this.p0.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    public class n extends AsyncTask {
        public final Bitmap a;
        public final Uri b;
        public int c;
        public long d;

        public n() {
            MediaDescriptionCompat mediaDescriptionCompat = c.this.V;
            Bitmap bitmapB = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.b();
            this.a = c.l(bitmapB) ? null : bitmapB;
            MediaDescriptionCompat mediaDescriptionCompat2 = c.this.V;
            this.b = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.c() : null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00b6  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00c4  */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v3, types: [java.io.InputStream] */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public android.graphics.Bitmap doInBackground(java.lang.Void... r9) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 249
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.mediarouter.app.c.n.doInBackground(java.lang.Void[]):android.graphics.Bitmap");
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
            c cVar = c.this;
            cVar.W = null;
            if (u.d.a(cVar.X, this.a) && u.d.a(c.this.Y, this.b)) {
                return;
            }
            c cVar2 = c.this;
            cVar2.X = this.a;
            cVar2.b0 = bitmap;
            cVar2.Y = this.b;
            cVar2.c0 = this.c;
            cVar2.Z = true;
            c.this.y(SystemClock.uptimeMillis() - this.d > 120);
        }

        public final InputStream e(Uri uri) throws IOException {
            InputStream inputStreamOpenInputStream;
            String lowerCase = uri.getScheme().toLowerCase();
            if ("android.resource".equals(lowerCase) || "content".equals(lowerCase) || "file".equals(lowerCase)) {
                inputStreamOpenInputStream = c.this.d.getContentResolver().openInputStream(uri);
            } else {
                URLConnection uRLConnectionOpenConnection = new URL(uri.toString()).openConnection();
                int i = c.s0;
                uRLConnectionOpenConnection.setConnectTimeout(i);
                uRLConnectionOpenConnection.setReadTimeout(i);
                inputStreamOpenInputStream = uRLConnectionOpenConnection.getInputStream();
            }
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            return new BufferedInputStream(inputStreamOpenInputStream);
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            this.d = SystemClock.uptimeMillis();
            c.this.f();
        }
    }

    public final class o extends MediaControllerCompat.a {
        public o() {
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public void d(MediaMetadataCompat mediaMetadataCompat) {
            c.this.V = mediaMetadataCompat == null ? null : mediaMetadataCompat.e();
            c.this.z();
            c.this.y(false);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public void e(PlaybackStateCompat playbackStateCompat) {
            c cVar = c.this;
            cVar.S = playbackStateCompat;
            cVar.y(false);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public void i() {
            c cVar = c.this;
            MediaControllerCompat mediaControllerCompat = cVar.O;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.g(cVar.Q);
                c.this.O = null;
            }
        }
    }

    public final class p extends t0.b {
        public p() {
        }

        public void onRouteChanged(t0 t0Var, t0.i iVar) {
            c.this.y(true);
        }

        public void onRouteUnselected(t0 t0Var, t0.i iVar) {
            c.this.y(false);
        }

        public void onRouteVolumeChanged(t0 t0Var, t0.i iVar) {
            SeekBar seekBar = (SeekBar) c.this.N.get(iVar);
            int iS = iVar.s();
            if (c.r0) {
                StringBuilder sb = new StringBuilder();
                sb.append("onRouteVolumeChanged(), route.getVolume:");
                sb.append(iS);
            }
            if (seekBar == null || c.this.I == iVar) {
                return;
            }
            seekBar.setProgress(iS);
        }
    }

    public class q implements SeekBar.OnSeekBarChangeListener {
        public final Runnable a = new a();

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c cVar = c.this;
                if (cVar.I != null) {
                    cVar.I = null;
                    if (cVar.d0) {
                        cVar.y(cVar.e0);
                    }
                }
            }
        }

        public q() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                t0.i iVar = (t0.i) seekBar.getTag();
                if (c.r0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("onProgressChanged(): calling MediaRouter.RouteInfo.requestSetVolume(");
                    sb.append(i);
                    sb.append(")");
                }
                iVar.G(i);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            c cVar = c.this;
            if (cVar.I != null) {
                cVar.G.removeCallbacks(this.a);
            }
            c.this.I = (t0.i) seekBar.getTag();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            c.this.G.postDelayed(this.a, 500L);
        }
    }

    public class r extends ArrayAdapter {
        public final float a;

        public r(Context context, List list) {
            super(context, 0, list);
            this.a = androidx.mediarouter.app.i.h(context);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mr_controller_volume_item, viewGroup, false);
            } else {
                c.this.G(view);
            }
            t0.i iVar = (t0.i) getItem(i);
            if (iVar != null) {
                boolean zX = iVar.x();
                TextView textView = (TextView) view.findViewById(R$id.mr_name);
                textView.setEnabled(zX);
                textView.setText(iVar.m());
                MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) view.findViewById(R$id.mr_volume_slider);
                androidx.mediarouter.app.i.w(viewGroup.getContext(), mediaRouteVolumeSlider, c.this.A);
                mediaRouteVolumeSlider.setTag(iVar);
                c.this.N.put(iVar, mediaRouteVolumeSlider);
                mediaRouteVolumeSlider.c(!zX);
                mediaRouteVolumeSlider.setEnabled(zX);
                if (zX) {
                    if (c.this.q(iVar)) {
                        mediaRouteVolumeSlider.setMax(iVar.u());
                        mediaRouteVolumeSlider.setProgress(iVar.s());
                        mediaRouteVolumeSlider.setOnSeekBarChangeListener(c.this.H);
                    } else {
                        mediaRouteVolumeSlider.setMax(100);
                        mediaRouteVolumeSlider.setProgress(100);
                        mediaRouteVolumeSlider.setEnabled(false);
                    }
                }
                ((ImageView) view.findViewById(R$id.mr_volume_item_icon)).setAlpha(zX ? 255 : (int) (this.a * 255.0f));
                ((LinearLayout) view.findViewById(R$id.volume_item_container)).setVisibility(c.this.F.contains(iVar) ? 4 : 0);
                Set set = c.this.D;
                if (set != null && set.contains(iVar)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    alphaAnimation.setDuration(0L);
                    alphaAnimation.setFillEnabled(true);
                    alphaAnimation.setFillAfter(true);
                    view.clearAnimation();
                    view.startAnimation(alphaAnimation);
                }
            }
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i) {
            return false;
        }
    }

    public c(Context context) {
        this(context, 0);
    }

    public static boolean H(Uri uri, Uri uri2) {
        if (uri == null || !uri.equals(uri2)) {
            return uri == null && uri2 == null;
        }
        return true;
    }

    public static int j(View view) {
        return view.getLayoutParams().height;
    }

    public static boolean l(Bitmap bitmap) {
        return bitmap != null && bitmap.isRecycled();
    }

    public static void u(View view, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i2;
        view.setLayoutParams(layoutParams);
    }

    public void A() throws Resources.NotFoundException {
        int iB = androidx.mediarouter.app.f.b(this.d);
        getWindow().setLayout(iB, -2);
        View decorView = getWindow().getDecorView();
        this.g = (iB - decorView.getPaddingLeft()) - decorView.getPaddingRight();
        Resources resources = this.d.getResources();
        this.J = resources.getDimensionPixelSize(R$dimen.mr_controller_volume_group_list_item_icon_size);
        this.K = resources.getDimensionPixelSize(R$dimen.mr_controller_volume_group_list_item_height);
        this.L = resources.getDimensionPixelSize(R$dimen.mr_controller_volume_group_list_max_height);
        this.X = null;
        this.Y = null;
        z();
        y(false);
    }

    public void B(boolean z) {
        this.p.requestLayout();
        this.p.getViewTreeObserver().addOnGlobalLayoutListener(new i(z));
    }

    public void C(boolean z) {
        int i2;
        Bitmap bitmap;
        int iJ = j(this.w);
        u(this.w, -1);
        D(d());
        View decorView = getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(getWindow().getAttributes().width, 1073741824), 0);
        u(this.w, iJ);
        if (this.h == null && (this.r.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) this.r.getDrawable()).getBitmap()) != null) {
            i2 = i(bitmap.getWidth(), bitmap.getHeight());
            this.r.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        } else {
            i2 = 0;
        }
        int iK = k(d());
        int size = this.C.size();
        int size2 = this.c.y() ? this.K * this.c.l().size() : 0;
        if (size > 0) {
            size2 += this.M;
        }
        int iMin = Math.min(size2, this.L);
        if (!this.f0) {
            iMin = 0;
        }
        int iMax = Math.max(i2, iMin) + iK;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int iHeight = rect.height() - (this.o.getMeasuredHeight() - this.p.getMeasuredHeight());
        if (this.h != null || i2 <= 0 || iMax > iHeight) {
            if (j(this.A) + this.w.getMeasuredHeight() >= this.p.getMeasuredHeight()) {
                this.r.setVisibility(8);
            }
            iMax = iMin + iK;
            i2 = 0;
        } else {
            this.r.setVisibility(0);
            u(this.r, i2);
        }
        if (!d() || iMax > iHeight) {
            this.x.setVisibility(8);
        } else {
            this.x.setVisibility(0);
        }
        D(this.x.getVisibility() == 0);
        int iK2 = k(this.x.getVisibility() == 0);
        int iMax2 = Math.max(i2, iMin) + iK2;
        if (iMax2 > iHeight) {
            iMin -= iMax2 - iHeight;
        } else {
            iHeight = iMax2;
        }
        this.w.clearAnimation();
        this.A.clearAnimation();
        this.p.clearAnimation();
        if (z) {
            c(this.w, iK2);
            c(this.A, iMin);
            c(this.p, iHeight);
        } else {
            u(this.w, iK2);
            u(this.A, iMin);
            u(this.p, iHeight);
        }
        u(this.n, rect.height());
        t(z);
    }

    public final void D(boolean z) {
        int i2 = 0;
        this.z.setVisibility((this.y.getVisibility() == 0 && z) ? 0 : 8);
        LinearLayout linearLayout = this.w;
        if (this.y.getVisibility() == 8 && !z) {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E() {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.mediarouter.app.c.E():void");
    }

    public final void F() {
        if (!q(this.c)) {
            this.y.setVisibility(8);
        } else if (this.y.getVisibility() == 8) {
            this.y.setVisibility(0);
            this.G.setMax(this.c.u());
            this.G.setProgress(this.c.s());
            this.m.setVisibility(this.c.y() ? 0 : 8);
        }
    }

    public void G(View view) {
        u((LinearLayout) view.findViewById(R$id.volume_item_container), this.K);
        View viewFindViewById = view.findViewById(R$id.mr_volume_item_icon);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        int i2 = this.J;
        layoutParams.width = i2;
        layoutParams.height = i2;
        viewFindViewById.setLayoutParams(layoutParams);
    }

    public final void a(Map map, Map map2) {
        this.A.setEnabled(false);
        this.A.requestLayout();
        this.g0 = true;
        this.A.getViewTreeObserver().addOnGlobalLayoutListener(new k(map, map2));
    }

    public void b(Map map, Map map2) {
        OverlayListView.a aVarD;
        Set set = this.D;
        if (set == null || this.E == null) {
            return;
        }
        int size = set.size() - this.E.size();
        l lVar = new l();
        int firstVisiblePosition = this.A.getFirstVisiblePosition();
        boolean z = false;
        for (int i2 = 0; i2 < this.A.getChildCount(); i2++) {
            View childAt = this.A.getChildAt(i2);
            Object obj = (t0.i) this.B.getItem(firstVisiblePosition + i2);
            Rect rect = (Rect) map.get(obj);
            int top = childAt.getTop();
            int i3 = rect != null ? rect.top : (this.K * size) + top;
            AnimationSet animationSet = new AnimationSet(true);
            Set set2 = this.D;
            if (set2 != null && set2.contains(obj)) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                alphaAnimation.setDuration(this.j0);
                animationSet.addAnimation(alphaAnimation);
                i3 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i3 - top, 0.0f);
            translateAnimation.setDuration(this.i0);
            animationSet.addAnimation(translateAnimation);
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(this.l0);
            if (!z) {
                animationSet.setAnimationListener(lVar);
                z = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            map.remove(obj);
            map2.remove(obj);
        }
        for (Map.Entry entry : map2.entrySet()) {
            t0.i iVar = (t0.i) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) map.get(iVar);
            if (this.E.contains(iVar)) {
                aVarD = new OverlayListView.a(bitmapDrawable, rect2).c(1.0f, 0.0f).e(this.k0).f(this.l0);
            } else {
                aVarD = new OverlayListView.a(bitmapDrawable, rect2).g(this.K * size).e(this.i0).f(this.l0).d(new a(iVar));
                this.F.add(iVar);
            }
            this.A.a(aVarD);
        }
    }

    public final void c(View view, int i2) {
        j jVar = new j(j(view), i2, view);
        jVar.setDuration(this.i0);
        if (Build.VERSION.SDK_INT >= 21) {
            jVar.setInterpolator(this.l0);
        }
        view.startAnimation(jVar);
    }

    public final boolean d() {
        return this.h == null && !(this.V == null && this.S == null);
    }

    public void e(boolean z) {
        Set set;
        int firstVisiblePosition = this.A.getFirstVisiblePosition();
        for (int i2 = 0; i2 < this.A.getChildCount(); i2++) {
            View childAt = this.A.getChildAt(i2);
            t0.i iVar = (t0.i) this.B.getItem(firstVisiblePosition + i2);
            if (!z || (set = this.D) == null || !set.contains(iVar)) {
                ((LinearLayout) childAt.findViewById(R$id.volume_item_container)).setVisibility(0);
                AnimationSet animationSet = new AnimationSet(true);
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 1.0f);
                alphaAnimation.setDuration(0L);
                animationSet.addAnimation(alphaAnimation);
                new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f).setDuration(0L);
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
            }
        }
        this.A.c();
        if (z) {
            return;
        }
        h(false);
    }

    public void f() {
        this.Z = false;
        this.b0 = null;
        this.c0 = 0;
    }

    public final void g() {
        AnimationAnimationListenerC0024c animationAnimationListenerC0024c = new AnimationAnimationListenerC0024c();
        int firstVisiblePosition = this.A.getFirstVisiblePosition();
        boolean z = false;
        for (int i2 = 0; i2 < this.A.getChildCount(); i2++) {
            View childAt = this.A.getChildAt(i2);
            if (this.D.contains((t0.i) this.B.getItem(firstVisiblePosition + i2))) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(this.j0);
                alphaAnimation.setFillEnabled(true);
                alphaAnimation.setFillAfter(true);
                if (!z) {
                    alphaAnimation.setAnimationListener(animationAnimationListenerC0024c);
                    z = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(alphaAnimation);
            }
        }
    }

    public void h(boolean z) {
        this.D = null;
        this.E = null;
        this.g0 = false;
        if (this.h0) {
            this.h0 = false;
            B(z);
        }
        this.A.setEnabled(true);
    }

    public int i(int i2, int i3) {
        return i2 >= i3 ? (int) (((this.g * i3) / i2) + 0.5f) : (int) (((this.g * 9.0f) / 16.0f) + 0.5f);
    }

    public final int k(boolean z) {
        if (!z && this.y.getVisibility() != 0) {
            return 0;
        }
        int paddingTop = 0 + this.w.getPaddingTop() + this.w.getPaddingBottom();
        if (z) {
            paddingTop += this.x.getMeasuredHeight();
        }
        if (this.y.getVisibility() == 0) {
            paddingTop += this.y.getMeasuredHeight();
        }
        return (z && this.y.getVisibility() == 0) ? paddingTop + this.z.getMeasuredHeight() : paddingTop;
    }

    public final boolean m() {
        MediaDescriptionCompat mediaDescriptionCompat = this.V;
        Bitmap bitmapB = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.b();
        MediaDescriptionCompat mediaDescriptionCompat2 = this.V;
        Uri uriC = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.c() : null;
        n nVar = this.W;
        Bitmap bitmapB2 = nVar == null ? this.X : nVar.b();
        n nVar2 = this.W;
        Uri uriC2 = nVar2 == null ? this.Y : nVar2.c();
        if (bitmapB2 != bitmapB) {
            return true;
        }
        return bitmapB2 == null && !H(uriC2, uriC);
    }

    public boolean n() {
        return (this.S.b() & 514) != 0;
    }

    public boolean o() {
        return (this.S.b() & 516) != 0;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f = true;
        this.a.b(s0.c, this.b, 2);
        v(this.a.j());
    }

    @Override // androidx.appcompat.app.c, androidx.appcompat.app.j, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(R.color.transparent);
        setContentView(R$layout.mr_controller_material_dialog_b);
        findViewById(R.id.button3).setVisibility(8);
        m mVar = new m();
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.mr_expandable_area);
        this.n = frameLayout;
        frameLayout.setOnClickListener(new e());
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.mr_dialog_area);
        this.o = linearLayout;
        linearLayout.setOnClickListener(new f());
        int iD = androidx.mediarouter.app.i.d(this.d);
        Button button = (Button) findViewById(R.id.button2);
        this.i = button;
        button.setText(R$string.mr_controller_disconnect);
        this.i.setTextColor(iD);
        this.i.setOnClickListener(mVar);
        Button button2 = (Button) findViewById(R.id.button1);
        this.j = button2;
        button2.setText(R$string.mr_controller_stop_casting);
        this.j.setTextColor(iD);
        this.j.setOnClickListener(mVar);
        this.u = (TextView) findViewById(R$id.mr_name);
        ImageButton imageButton = (ImageButton) findViewById(R$id.mr_close);
        this.l = imageButton;
        imageButton.setOnClickListener(mVar);
        this.q = (FrameLayout) findViewById(R$id.mr_custom_control);
        this.p = (FrameLayout) findViewById(R$id.mr_default_control);
        g gVar = new g();
        ImageView imageView = (ImageView) findViewById(R$id.mr_art);
        this.r = imageView;
        imageView.setOnClickListener(gVar);
        findViewById(R$id.mr_control_title_container).setOnClickListener(gVar);
        this.w = (LinearLayout) findViewById(R$id.mr_media_main_control);
        this.z = findViewById(R$id.mr_control_divider);
        this.x = (RelativeLayout) findViewById(R$id.mr_playback_control);
        this.f23s = (TextView) findViewById(R$id.mr_control_title);
        this.t = (TextView) findViewById(R$id.mr_control_subtitle);
        ImageButton imageButton2 = (ImageButton) findViewById(R$id.mr_control_playback_ctrl);
        this.k = imageButton2;
        imageButton2.setOnClickListener(mVar);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R$id.mr_volume_control);
        this.y = linearLayout2;
        linearLayout2.setVisibility(8);
        SeekBar seekBar = (SeekBar) findViewById(R$id.mr_volume_slider);
        this.G = seekBar;
        seekBar.setTag(this.c);
        q qVar = new q();
        this.H = qVar;
        this.G.setOnSeekBarChangeListener(qVar);
        this.A = (OverlayListView) findViewById(R$id.mr_volume_group_list);
        this.C = new ArrayList();
        r rVar = new r(this.A.getContext(), this.C);
        this.B = rVar;
        this.A.setAdapter((ListAdapter) rVar);
        this.F = new HashSet();
        androidx.mediarouter.app.i.u(this.d, this.w, this.A, this.c.y());
        androidx.mediarouter.app.i.w(this.d, (MediaRouteVolumeSlider) this.G, this.w);
        HashMap map = new HashMap();
        this.N = map;
        map.put(this.c, this.G);
        MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) findViewById(R$id.mr_group_expand_collapse);
        this.m = mediaRouteExpandCollapseButton;
        mediaRouteExpandCollapseButton.setOnClickListener(new h());
        r();
        this.i0 = this.d.getResources().getInteger(R$integer.mr_controller_volume_group_list_animation_duration_ms);
        this.j0 = this.d.getResources().getInteger(R$integer.mr_controller_volume_group_list_fade_in_duration_ms);
        this.k0 = this.d.getResources().getInteger(R$integer.mr_controller_volume_group_list_fade_out_duration_ms);
        View viewS = s(bundle);
        this.h = viewS;
        if (viewS != null) {
            this.q.addView(viewS);
            this.q.setVisibility(0);
        }
        this.e = true;
        A();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.a.q(this.b);
        v(null);
        this.f = false;
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.app.c, android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (i2 != 25 && i2 != 24) {
            return super.onKeyDown(i2, keyEvent);
        }
        this.c.H(i2 == 25 ? -1 : 1);
        return true;
    }

    @Override // androidx.appcompat.app.c, android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i2, KeyEvent keyEvent) {
        if (i2 == 25 || i2 == 24) {
            return true;
        }
        return super.onKeyUp(i2, keyEvent);
    }

    public boolean p() {
        return (this.S.b() & 1) != 0;
    }

    public boolean q(t0.i iVar) {
        return this.v && iVar.t() == 1;
    }

    public void r() {
        if (Build.VERSION.SDK_INT >= 21) {
            this.l0 = this.f0 ? this.m0 : this.n0;
        } else {
            this.l0 = this.o0;
        }
    }

    public View s(Bundle bundle) {
        return null;
    }

    public final void t(boolean z) {
        List listL = this.c.l();
        if (listL.isEmpty()) {
            this.C.clear();
            this.B.notifyDataSetChanged();
            return;
        }
        if (androidx.mediarouter.app.f.i(this.C, listL)) {
            this.B.notifyDataSetChanged();
            return;
        }
        HashMap mapE = z ? androidx.mediarouter.app.f.e(this.A, this.B) : null;
        HashMap mapD = z ? androidx.mediarouter.app.f.d(this.d, this.A, this.B) : null;
        this.D = androidx.mediarouter.app.f.f(this.C, listL);
        this.E = androidx.mediarouter.app.f.g(this.C, listL);
        this.C.addAll(0, this.D);
        this.C.removeAll(this.E);
        this.B.notifyDataSetChanged();
        if (z && this.f0 && this.D.size() + this.E.size() > 0) {
            a(mapE, mapD);
        } else {
            this.D = null;
            this.E = null;
        }
    }

    public final void v(MediaSessionCompat.Token token) {
        MediaControllerCompat mediaControllerCompat = this.O;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.g(this.Q);
            this.O = null;
        }
        if (token != null && this.f) {
            MediaControllerCompat mediaControllerCompat2 = new MediaControllerCompat(this.d, token);
            this.O = mediaControllerCompat2;
            mediaControllerCompat2.e(this.Q);
            MediaMetadataCompat mediaMetadataCompatA = this.O.a();
            this.V = mediaMetadataCompatA != null ? mediaMetadataCompatA.e() : null;
            this.S = this.O.b();
            z();
            y(false);
        }
    }

    public void w() {
        e(true);
        this.A.requestLayout();
        this.A.getViewTreeObserver().addOnGlobalLayoutListener(new b());
    }

    public void x() {
        Set set = this.D;
        if (set == null || set.size() == 0) {
            h(true);
        } else {
            g();
        }
    }

    public void y(boolean z) {
        if (this.I != null) {
            this.d0 = true;
            this.e0 = z | this.e0;
            return;
        }
        this.d0 = false;
        this.e0 = false;
        if (!this.c.C() || this.c.w()) {
            dismiss();
            return;
        }
        if (this.e) {
            this.u.setText(this.c.m());
            this.i.setVisibility(this.c.a() ? 0 : 8);
            if (this.h == null && this.Z) {
                if (l(this.b0)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Can't set artwork image with recycled bitmap: ");
                    sb.append(this.b0);
                } else {
                    this.r.setImageBitmap(this.b0);
                    this.r.setBackgroundColor(this.c0);
                }
                f();
            }
            F();
            E();
            B(z);
        }
    }

    public void z() {
        if (this.h == null && m()) {
            n nVar = this.W;
            if (nVar != null) {
                nVar.cancel(true);
            }
            n nVar2 = new n();
            this.W = nVar2;
            nVar2.execute(new Void[0]);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context, int i2) {
        Context contextB = androidx.mediarouter.app.i.b(context, i2, true);
        super(contextB, androidx.mediarouter.app.i.c(contextB));
        this.v = true;
        this.q0 = new d();
        this.d = getContext();
        this.Q = new o();
        t0 t0VarI = t0.i(this.d);
        this.a = t0VarI;
        this.b = new p();
        this.c = t0VarI.m();
        v(t0VarI.j());
        this.M = this.d.getResources().getDimensionPixelSize(R$dimen.mr_controller_volume_group_list_padding_top);
        this.p0 = (AccessibilityManager) this.d.getSystemService("accessibility");
        if (Build.VERSION.SDK_INT >= 21) {
            this.m0 = AnimationUtils.loadInterpolator(contextB, R$interpolator.mr_linear_out_slow_in);
            this.n0 = AnimationUtils.loadInterpolator(contextB, R$interpolator.mr_fast_out_slow_in);
        }
        this.o0 = new AccelerateDecelerateInterpolator();
    }
}
