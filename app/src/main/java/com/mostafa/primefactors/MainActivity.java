package com.mostafa.primefactors;

import android.app.Activity;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class MainActivity extends Activity {
    final boolean ar = Locale.getDefault().getLanguage().equals("ar");
    EditText input;
    TextView out;

    String t(String en, String a) { return ar ? a : en; }
    int dp(int v) { return (int) (v * getResources().getDisplayMetrics().density + 0.5f); }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setTitle(t("Prime Tool", "الأعداد الأولية"));
        ScrollView sv = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(16), dp(16), dp(16));
        sv.addView(root);
        TextView title = new TextView(this);
        title.setText(t("Prime Tool", "الأعداد الأولية"));
        title.setTextSize(26);
        title.setGravity(Gravity.CENTER);
        root.addView(title);
        input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_NUMBER);
        input.setHint(t("Enter a whole number (2 to 15 digits)", "اكتب رقم صحيح (لحد 15 رقم)"));
        root.addView(input);
        Button go = new Button(this);
        go.setText(t("Analyze", "حلّل"));
        go.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { analyze(); }
        });
        root.addView(go);
        out = new TextView(this);
        out.setTextSize(18);
        out.setPadding(0, dp(16), 0, 0);
        root.addView(out);
        setContentView(sv);
    }

    boolean isPrime(long n) {
        if (n < 2) return false;
        if (n < 4) return true;
        if (n % 2 == 0) return false;
        for (long i = 3; i * i <= n; i += 2) if (n % i == 0) return false;
        return true;
    }

    void analyze() {
        String s = input.getText().toString().trim();
        if (s.length() == 0 || s.length() > 15) {
            out.setText(t("Enter a number with 1 to 15 digits.", "اكتب رقم من 1 لـ 15 رقم."));
            return;
        }
        long n = Long.parseLong(s);
        if (n < 2) {
            out.setText(t("Enter a number of 2 or more.", "اكتب رقم 2 أو أكبر."));
            return;
        }
        StringBuilder sb = new StringBuilder();
        boolean p = isPrime(n);
        sb.append(n).append(p ? t(" is prime.", " عدد أولي.") : t(" is not prime.", " مش عدد أولي.")).append("\n\n");
        if (!p) {
            sb.append(t("Prime factors: ", "التحليل لعوامل أولية: "));
            long m = n;
            boolean first = true;
            for (long f = 2; f * f <= m; f++) {
                int e = 0;
                while (m % f == 0) { m /= f; e++; }
                if (e > 0) {
                    if (!first) sb.append(" x ");
                    sb.append(f);
                    if (e > 1) sb.append("^").append(e);
                    first = false;
                }
            }
            if (m > 1) {
                if (!first) sb.append(" x ");
                sb.append(m);
            }
            sb.append("\n\n");
            ArrayList<Long> divs = new ArrayList<Long>();
            for (long d = 1; d * d <= n; d++) {
                if (n % d == 0) {
                    divs.add(d);
                    if (d != n / d) divs.add(n / d);
                }
            }
            Collections.sort(divs);
            sb.append(t("Divisors (", "القواسم (")).append(divs.size()).append("): ");
            for (int i = 0; i < divs.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(divs.get(i));
            }
            sb.append("\n\n");
        }
        long q = n + 1;
        while (!isPrime(q)) q++;
        sb.append(t("Next prime: ", "أقرب عدد أولي بعده: ")).append(q);
        out.setText(sb.toString());
    }
}
