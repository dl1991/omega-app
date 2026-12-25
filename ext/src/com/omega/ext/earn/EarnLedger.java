package com.omega.ext.earn;

import android.content.Context;

import com.omega.ext.core.JsonStore;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 赚钱台账（P12）：只追加的流水 filesDir/omega/earn_ledger.jsonl。
 * 规则：只有 ARRIVED（真到账，且对上提现申请 + 凭证）才算赚到；BOOKED（账面）单独显示，不计入。
 * 自动接管：按剩余天数算日均缺口，再减去已跑通路子的近 7 天日均，得出每天还要新实验补多少。
 */
public final class EarnLedger {
    public static final String BOOKED = "BOOKED", WITHDRAW_REQ = "WITHDRAW_REQ", ARRIVED = "ARRIVED";

    public static final class Summary {
        public long arrivedCents, bookedCents, targetCents, gapCents, needPerDayCents, provenPerDayCents, newPerDayCents;
        public int daysLeft;
        public Map<String, Long> byRoute = new LinkedHashMap<>();
    }

    private EarnLedger() {}

    public static boolean add(Context c, String type, String route, long cents, String proof, String withdrawId) {
        try {
            if (ARRIVED.equals(type) && (withdrawId == null || withdrawId.isEmpty() || proof == null || proof.isEmpty()))
                return false; // 到账必须对上提现申请和凭证
            JSONObject o = new JSONObject();
            o.put("t", System.currentTimeMillis()).put("type", type).put("route", route == null ? "" : route)
                    .put("cents", cents).put("proof", proof == null ? "" : proof).put("withdraw", withdrawId == null ? "" : withdrawId);
            return JsonStore.append(c, "earn_ledger", o);
        } catch (Exception e) {
            return false;
        }
    }

    public static void setTarget(Context c, long cents, long deadlineMs) {
        try { JsonStore.write(c, "earn_target", new JSONObject().put("cents", cents).put("deadline", deadlineMs)); } catch (Exception ignored) {}
    }

    public static JSONArray lines(Context c) { return JsonStore.readLines(c, "earn_ledger"); }

    public static Summary summary(Context c) {
        Summary s = new Summary();
        JSONObject t = JsonStore.readObj(c, "earn_target");
        s.targetCents = t.optLong("cents", 0);
        long deadline = t.optLong("deadline", 0);
        long now = System.currentTimeMillis();
        s.daysLeft = deadline > now ? (int) Math.ceil((deadline - now) / 86400000.0) : 0;
        JSONArray a = lines(c);
        long weekAgo = now - 7L * 86400000L, recentProven = 0;
        for (int i = 0; i < a.length(); i++) {
            JSONObject o = a.optJSONObject(i);
            if (o == null) continue;
            long cents = o.optLong("cents");
            if (ARRIVED.equals(o.optString("type"))) {
                s.arrivedCents += cents;
                String r = o.optString("route");
                s.byRoute.put(r, (s.byRoute.containsKey(r) ? s.byRoute.get(r) : 0L) + cents);
                if (o.optLong("t") >= weekAgo) recentProven += cents;
            } else if (BOOKED.equals(o.optString("type"))) {
                s.bookedCents += cents;
            }
        }
        s.gapCents = Math.max(0, s.targetCents - s.arrivedCents);
        s.needPerDayCents = s.daysLeft > 0 ? (long) Math.ceil(s.gapCents / (double) s.daysLeft) : s.gapCents;
        s.provenPerDayCents = recentProven / 7;
        s.newPerDayCents = Math.max(0, s.needPerDayCents - s.provenPerDayCents);
        return s;
    }

    public static String yuan(long cents) {
        return String.format(java.util.Locale.CHINA, "¥%,.2f", cents / 100.0);
    }
}
