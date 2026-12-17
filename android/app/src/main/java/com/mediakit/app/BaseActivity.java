package com.mediakit.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Typeface;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.PathInterpolator;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public abstract class BaseActivity extends Activity {
    private static final String PREFS = "sy_ui";
    protected static final String VERSION_LABEL = "1.5.0";
    private final ArrayList<View> actionButtons = new ArrayList<>();
    private final float buttonTextSize = 14.0f;
    private boolean dark;
    boolean pendingToggle;
    private boolean themeAnimating;

    private void animateSystemBarColors(int i, int i2) {
        try {
            ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
            ofObject.setDuration(440L);
            ofObject.addUpdateListener(new AnonymousClass2());
            ofObject.start();
        } catch (Throwable unused) {
            getWindow().setStatusBarColor(i2);
            getWindow().setNavigationBarColor(i2);
        }
    }

    private Button baseButton(String str, Function0<Unit> function0) {
        Button button = new Button(this);
        button.setText(str);
        button.setAllCaps(false);
        button.setTextSize(getButtonTextSize());
        button.setTypeface(bold());
        button.setMinWidth(0);
        button.setMinimumWidth(0);
        button.setMinHeight(0);
        button.setMinimumHeight(0);
        button.setPadding(dp(14), 0, dp(14), 0);
        button.setIncludeFontPadding(false);
        try {
            button.setStateListAnimator(null);
        } catch (Throwable unused) {
        }
        button.setOnClickListener(new AnonymousClass3(function0));
        this.actionButtons.add(button);
        return button;
    }

    public static LinearLayout.LayoutParams matchWrap$default(BaseActivity baseActivity, int i, int i2, Object obj) {
        if (obj == null) {
            return baseActivity.matchWrap(i);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target");
    }

    private void setLightSystemBarFlags(boolean z) {
        View decorView = getWindow().getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility | ConstantsKt.DEFAULT_BUFFER_SIZE | 16 : systemUiVisibility & (-8193) & (-17));
    }

    protected int accent() {
        return this.dark ? -1670305 : -4701654;
    }

    protected int accentSoft() {
        return this.dark ? -13229798 : -728357;
    }

    protected final Button actionButton(String str, Function0<Unit> function0) {
        Button baseButton = baseButton(str, function0);
        baseButton.setBackground(pillBg(surface(), line(), 1.0f));
        baseButton.setTextColor(ink2());
        baseButton.setLayoutParams(new LinearLayout.LayoutParams(-2, dp(42)));
        return baseButton;
    }

    protected final void applyLauncherIcon(boolean z) {
        getSharedPreferences(PREFS, 0).edit().putBoolean("icon_dark", z).apply();
    }

    protected final void applySystemBars() {
        Window window = getWindow();
        window.setStatusBarColor(paper());
        window.setNavigationBarColor(paper());
        setLightSystemBarFlags(!this.dark);
    }

    protected final TextView badge(String str, boolean z) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(11.0f);
        textView.setLetterSpacing(0.02f);
        textView.setPadding(dp(12), dp(4), dp(12), dp(4));
        if (z) {
            textView.setBackground(pillBg(okSoft(), ok(), 1.0f));
            textView.setTextColor(ok());
        } else {
            textView.setBackground(pillBg(surface(), line(), 1.0f));
            textView.setTextColor(ink2());
        }
        return textView;
    }

    protected Typeface bold() {
        return Typeface.create("sans-serif", 1);
    }

    protected final LinearLayout.LayoutParams btnLp(int i, int i2) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, dp(42), 1.0f);
        layoutParams.leftMargin = dp(i + 3);
        layoutParams.rightMargin = dp(i2 + 3);
        return layoutParams;
    }

    protected final GradientDrawable cardBg(boolean z) {
        GradientDrawable shape = shape(surface(), 10.0f, z ? line2() : line(), 1.0f);
        if (z) {
            float f = getResources().getDisplayMetrics().density;
            float f2 = f * 4.0f;
            shape.setStroke(Math.max(1, (int) f), line2(), f2, f2);
        }
        return shape;
    }

    protected int danger() {
        return this.dark ? -1078401 : -6084062;
    }

    protected final String displayName(Uri uri) {
        int columnIndex;
        String string;
        String str = "未命名";
        try {
            Cursor query = getContentResolver().query(uri, null, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst() && (columnIndex = query.getColumnIndex("_display_name")) >= 0 && (string = query.getString(columnIndex)) != null) {
                        if (string.trim().length() > 0) {
                            str = string;
                        }
                    }
                    query.close();
                } catch (Throwable th) {
                    try {
                        query.close();
                    } catch (Throwable unused) {
                    }
                    throw th;
                }
            }
        } catch (Throwable unused2) {
        }
        return str;
    }

    protected final View divider() {
        View view = new View(this);
        view.setBackgroundColor(line());
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(1)));
        return view;
    }

    protected final int dp(int i) {
        return (int) (i * getResources().getDisplayMetrics().density);
    }

    protected final TextView fieldLabel(String str) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(11.0f);
        textView.setLetterSpacing(0.04f);
        textView.setTextColor(ink3());
        textView.setPadding(dp(2), 0, 0, dp(4));
        return textView;
    }

    protected TextView footer(String str) {
        TextView textView = new TextView(this);
        textView.setText("声影工坊 1.5.0  ·  " + str);
        textView.setTextSize(11.0f);
        textView.setTextColor(ink3());
        textView.setGravity(17);
        return textView;
    }

    protected final ArrayList<View> getActionButtons() {
        return this.actionButtons;
    }

    protected float getButtonTextSize() {
        return 14.0f;
    }

    protected TextView hint(String str) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(12.0f);
        textView.setTextColor(ink3());
        textView.setLineSpacing(dp(2), 1.0f);
        textView.setPadding(dp(2), dp(8), dp(2), 0);
        return textView;
    }

    protected final void initTheme() {
        this.dark = getSharedPreferences(PREFS, 0).getBoolean("dark", false);
        boolean z = getSharedPreferences(PREFS, 0).getBoolean("icon_dark", false);
        boolean z2 = this.dark;
        if (z != z2) {
            applyLauncherIcon(z2);
        }
    }

    protected int ink() {
        return this.dark ? -1054244 : -15264494;
    }

    protected int ink2() {
        return this.dark ? -4804703 : -10725814;
    }

    protected int ink3() {
        return this.dark ? -7041664 : -9475490;
    }

    protected final GradientDrawable inputBg() {
        return shape(surface(), 4.0f, line(), 1.0f);
    }

    protected final boolean isDark() {
        return this.dark;
    }

    protected int line() {
        return this.dark ? -13620444 : -2238519;
    }

    protected int line2() {
        return this.dark ? -12502479 : -3554639;
    }

    protected final GradientDrawable markBg() {
        return shape(ink(), 4.0f, 0, 0.0f);
    }

    protected final LinearLayout.LayoutParams matchWrap(int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(i);
        return layoutParams;
    }

    protected int ok() {
        return this.dark ? -8536164 : -13669553;
    }

    protected int okSoft() {
        return this.dark ? -14865372 : -1839129;
    }

    protected int onAccent() {
        return this.dark ? -14937845 : -1292;
    }

    protected abstract View onThemeChanged();

    protected final void openAppSettings() {
        try {
            startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", getPackageName(), null)));
        } catch (Throwable unused) {
            toast("打不开系统设置，请手动到「设置 → 应用」里授权");
        }
    }

    protected int paper() {
        return this.dark ? -15462130 : -527124;
    }

    protected final Button pickButton(String str, Function0<Unit> function0) {
        Button baseButton = baseButton(str, function0);
        baseButton.setBackground(pillBg(surface(), accent(), 1.0f));
        baseButton.setTextColor(accent());
        baseButton.setLayoutParams(new LinearLayout.LayoutParams(-2, dp(44)));
        return baseButton;
    }

    protected final GradientDrawable pillBg(int i, int i2, float f) {
        return shape(i, 999.0f, i2, f);
    }

    protected final Button primaryButton(String str, Function0<Unit> function0) {
        Button baseButton = baseButton(str, function0);
        baseButton.setBackground(pillBg(accent(), 0, 0.0f));
        baseButton.setTextColor(onAccent());
        baseButton.setTextSize(15.0f);
        baseButton.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(52)));
        return baseButton;
    }

    protected final Drawable progressDrawable() {
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shape(surface2(), 2.0f, 0, 0.0f), new ClipDrawable(shape(accent(), 2.0f, 0, 0.0f), 8388611, 1)});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.progress);
        return layerDrawable;
    }

    protected final TextView rulerText(String str, int i) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(11.0f);
        textView.setTypeface(Typeface.MONOSPACE);
        textView.setTextColor(ink3());
        textView.setGravity(i);
        return textView;
    }

    protected LinearLayout sectionHead(String str, TextView textView) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        TextView sectionTitle = sectionTitle(str);
        sectionTitle.setPadding(0, 0, 0, 0);
        linearLayout.addView(sectionTitle, new LinearLayout.LayoutParams(0, -2, 1.0f));
        if (textView != null) {
            textView.setTextSize(11.0f);
            textView.setTextColor(ink3());
            textView.setGravity(8388613);
            linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        return linearLayout;
    }

    protected TextView sectionTitle(String str) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(13.0f);
        textView.setTypeface(bold());
        textView.setLetterSpacing(0.06f);
        textView.setTextColor(ink2());
        textView.setPadding(0, dp(8), 0, 0);
        return textView;
    }

    protected Typeface serifBold() {
        return Typeface.create("serif", 1);
    }

    protected final void setActionsEnabled(boolean z) {
        Iterator<View> it = this.actionButtons.iterator();
        while (it.hasNext()) {
            View next = it.next();
            next.setEnabled(z);
            next.setAlpha(z ? 1.0f : 0.45f);
        }
    }

    protected final GradientDrawable shape(int i, float f, int i2, float f2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(dp(1) * f);
        if (f2 > 0.0f) {
            gradientDrawable.setStroke(Math.max(1, (int) (f2 * getResources().getDisplayMetrics().density)), i2);
        }
        return gradientDrawable;
    }

    protected final long sizeOf(Uri uri) {
        int columnIndex;
        long j = 0;
        try {
            Cursor query = getContentResolver().query(uri, null, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst() && (columnIndex = query.getColumnIndex("_size")) >= 0 && !query.isNull(columnIndex)) {
                        j = query.getLong(columnIndex);
                    }
                    query.close();
                } catch (Throwable th) {
                    try {
                        query.close();
                    } catch (Throwable unused) {
                    }
                    throw th;
                }
            }
        } catch (Throwable unused2) {
        }
        return j;
    }

    protected final Button softButton(String str, Function0<Unit> function0) {
        Button baseButton = baseButton(str, function0);
        baseButton.setBackground(pillBg(accentSoft(), accent(), 1.0f));
        baseButton.setTextColor(accent());
        baseButton.setLayoutParams(new LinearLayout.LayoutParams(-2, dp(42)));
        return baseButton;
    }

    protected final int sp(float f) {
        return (int) TypedValue.applyDimension(2, f, getResources().getDisplayMetrics());
    }

    protected final View spacedDivider(int i, int i2) {
        View divider = divider();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp(1));
        layoutParams.topMargin = dp(i);
        layoutParams.bottomMargin = dp(i2);
        divider.setLayoutParams(layoutParams);
        return divider;
    }

    protected int surface() {
        return this.dark ? -15001580 : -520;
    }

    protected int surface2() {
        return this.dark ? -14541287 : -922400;
    }

    protected int surface3() {
        return this.dark ? -14015201 : -1514796;
    }

    protected final LinearLayout tile(String str, String str2, Function0<Unit> function0) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(tileBg(false));
        linearLayout.setPadding(dp(12), dp(12), dp(12), dp(12));
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(16.0f);
        textView.setTypeface(bold());
        textView.setTextColor(ink());
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-1, -2));
        TextView textView2 = new TextView(this);
        textView2.setText(str2);
        textView2.setTextSize(11.0f);
        textView2.setTextColor(ink3());
        textView2.setPadding(0, dp(3), 0, 0);
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOnClickListener(new AnonymousClass4(function0));
        this.actionButtons.add(linearLayout);
        return linearLayout;
    }

    protected final GradientDrawable tileBg(boolean z) {
        int surface;
        int line;
        if (z) {
            surface = accentSoft();
            line = accent();
        } else {
            surface = surface();
            line = line();
        }
        return shape(surface, 10.0f, line, 1.0f);
    }

    protected final EditText timeInput(String str) {
        EditText editText = new EditText(this);
        editText.setHint(str);
        editText.setTextSize(17.0f);
        editText.setTypeface(Typeface.MONOSPACE);
        editText.setTextColor(ink());
        editText.setHintTextColor(ink3());
        editText.setBackground(inputBg());
        editText.setPadding(dp(12), 0, dp(12), 0);
        editText.setInputType(1);
        editText.setSingleLine(true);
        return editText;
    }

    protected final void toast(String str) {
        Toast.makeText(this, str, 0).show();
    }

    protected final void toggleTheme(View view) {
        if (this.themeAnimating) {
            this.pendingToggle = !this.pendingToggle;
            return;
        }
        int[] location = new int[2];
        view.getLocationOnScreen(location);
        float width = location[0] + (view.getWidth() / 2.0f);
        float height = location[1] + (view.getHeight() / 2.0f);
        int paper = paper();
        this.dark = !this.dark;
        getSharedPreferences(PREFS, 0).edit().putBoolean("dark", this.dark).apply();
        applyLauncherIcon(this.dark);
        ViewGroup viewGroup = (ViewGroup) findViewById(android.R.id.content);
        if (viewGroup == null || viewGroup.getChildCount() == 0) {
            onThemeChanged();
            applySystemBars();
            return;
        }
        View childAt = viewGroup.getChildAt(0);
        View onThemeChanged = onThemeChanged();
        if (onThemeChanged == null) {
            applySystemBars();
            return;
        }
        this.themeAnimating = true;
        setLightSystemBarFlags(!this.dark);
        animateSystemBarColors(paper, paper());
        onThemeChanged.setVisibility(4);
        viewGroup.addView(onThemeChanged, new FrameLayout.LayoutParams(-1, -1));
        onThemeChanged.post(new AnonymousClass1(viewGroup, width, height, onThemeChanged, childAt));
    }

    protected LinearLayout topBar(String str) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(R.drawable.ic_wave);
        imageView.setColorFilter(paper());
        imageView.setBackground(markBg());
        imageView.setPadding(dp(6), dp(6), dp(6), dp(6));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(dp(28), dp(28)));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(dp(10), 0, dp(4), 0);
        TextView textView = new TextView(this);
        textView.setText("声影工坊");
        textView.setTextSize(16.0f);
        textView.setTypeface(bold());
        textView.setTextColor(ink());
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(-1, -2));
        TextView textView2 = new TextView(this);
        textView2.setText(str);
        textView2.setTextSize(11.0f);
        textView2.setLetterSpacing(0.04f);
        textView2.setTextColor(ink3());
        textView2.setSingleLine(true);
        linearLayout2.addView(textView2, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView3 = new TextView(this);
        textView3.setText(this.dark ? "☀ 浅色" : "☾ 深色");
        textView3.setTextSize(12.0f);
        textView3.setTextColor(ink2());
        textView3.setPadding(dp(8), dp(8), dp(8), dp(8));
        textView3.setOnClickListener(new AnonymousClass5());
        linearLayout.addView(textView3, new LinearLayout.LayoutParams(-2, -2));
        TextView textView4 = new TextView(this);
        textView4.setText("v1.5.0");
        textView4.setTextSize(11.0f);
        textView4.setTypeface(Typeface.MONOSPACE);
        textView4.setTextColor(ink2());
        textView4.setBackground(pillBg(surface2(), line(), 1.0f));
        textView4.setPadding(dp(9), dp(4), dp(9), dp(4));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = dp(4);
        linearLayout.addView(textView4, layoutParams);
        return linearLayout;
    }

    protected final boolean uiAlive() {
        return (isFinishing() || isDestroyed()) ? false : true;
    }

    protected final LinearLayout.LayoutParams weight() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.leftMargin = dp(4);
        layoutParams.rightMargin = dp(4);
        return layoutParams;
    }

    /* renamed from: com.mediakit.app.BaseActivity$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ ViewGroup val$content;
        final /* synthetic */ View val$fresh;
        final /* synthetic */ View val$oldView;
        final /* synthetic */ float val$screenX;
        final /* synthetic */ float val$screenY;

        /* renamed from: com.mediakit.app.BaseActivity$1$1, reason: invalid class name and collision with other inner class name */
        class C00001 extends AnimatorListenerAdapter {
            private boolean done = false;

            C00001() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                onAnimationEnd(animator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (this.done) {
                    return;
                }
                this.done = true;
                try {
                    AnonymousClass1.this.val$content.removeView(AnonymousClass1.this.val$oldView);
                } catch (Throwable unused) {
                }
                AnonymousClass1.this.val$fresh.setAlpha(1.0f);
                BaseActivity baseActivity = BaseActivity.this;
                baseActivity.themeAnimating = false;
                if (baseActivity.pendingToggle) {
                    baseActivity.pendingToggle = false;
                    if (baseActivity.uiAlive()) {
                        baseActivity.toggleTheme(AnonymousClass1.this.val$fresh);
                    }
                }
            }
        }

        AnonymousClass1(ViewGroup viewGroup, float f, float f2, View view, View view2) {
            this.val$content = viewGroup;
            this.val$screenX = f;
            this.val$screenY = f2;
            this.val$fresh = view;
            this.val$oldView = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] contentLocation = new int[2];
            this.val$content.getLocationOnScreen(contentLocation);
            float max = Math.max(0.0f, Math.min(this.val$content.getWidth(), this.val$screenX - contentLocation[0]));
            float max2 = Math.max(0.0f, Math.min(this.val$content.getHeight(), this.val$screenY - contentLocation[1]));
            float hypot = (float) Math.hypot(Math.max(max, this.val$content.getWidth() - max), Math.max(max2, this.val$content.getHeight() - max2));
            if (hypot <= 0.0f) {
                hypot = 1.0f;
            }
            this.val$fresh.setVisibility(0);
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(this.val$fresh, (int) max, (int) max2, 0.0f, hypot);
            createCircularReveal.setDuration(440L);
            createCircularReveal.setInterpolator(new PathInterpolator(0.2f, 0.8f, 0.2f, 1.0f));
            createCircularReveal.addListener(new C00001());
            createCircularReveal.start();
        }
    }

    /* renamed from: com.mediakit.app.BaseActivity$2, reason: invalid class name */
    class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        AnonymousClass2() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            BaseActivity.this.getWindow().setStatusBarColor(intValue);
            BaseActivity.this.getWindow().setNavigationBarColor(intValue);
        }
    }

    /* renamed from: com.mediakit.app.BaseActivity$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        final /* synthetic */ Function0 val$onClick;

        AnonymousClass3(Function0 function0) {
            this.val$onClick = function0;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.val$onClick.invoke();
        }
    }

    /* renamed from: com.mediakit.app.BaseActivity$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        final /* synthetic */ Function0 val$onClick;

        AnonymousClass4(Function0 function0) {
            this.val$onClick = function0;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.isEnabled()) {
                this.val$onClick.invoke();
            }
        }
    }

    /* renamed from: com.mediakit.app.BaseActivity$5, reason: invalid class name */
    class AnonymousClass5 implements View.OnClickListener {
        AnonymousClass5() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseActivity.this.toggleTheme(view);
        }
    }
}
