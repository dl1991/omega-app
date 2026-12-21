package com.openminis.app.mibot.bots;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import com.openminis.app.MinisApp;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.ui.terminal.emulator.TextAttributes;
import com.openminis.app.usage.UsageReportBuilder;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: BotsPage.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\r"}, d2 = {"Lcom/openminis/app/mibot/bots/PersonaCards;", UsageReportBuilder.UNKNOWN_MODEL, "<init>", "()V", "import", UsageReportBuilder.UNKNOWN_MODEL, "ctx", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "pngCard", "b", UsageReportBuilder.UNKNOWN_MODEL, "app_githubDebug"}, k = TextAttributes.BOLD, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
public final class PersonaCards {
    public static final int $stable = 0;
    public static final PersonaCards INSTANCE = new PersonaCards();

    private PersonaCards() {
    }

    /* JADX WARN: Code duplicated, block: B:68:0x01fa  */
    /* JADX INFO: renamed from: import, reason: not valid java name */
    public final String m6import(Context ctx, Uri uri) {
        Object obj;
        String jsonText;
        int i;
        boolean z;
        String it;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Result.Companion companion = Result.Companion;
            PersonaCards $this$import_u24lambda_u2415 = this;
            int i2 = 0;
            InputStream inputStreamOpenInputStream = ctx.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                InputStream it2 = inputStreamOpenInputStream;
                try {
                    byte[] bytes = ByteStreamsKt.readBytes(it2);
                    CloseableKt.closeFinally(it2, (Throwable) null);
                    if (bytes != null) {
                        boolean isPng = bytes.length > 8 && bytes[1] == 80 && bytes[2] == 78 && bytes[3] == 71;
                        if (isPng) {
                            jsonText = $this$import_u24lambda_u2415.pngCard(bytes);
                            if (jsonText == null) {
                                throw new IllegalStateException(LangKt.tc(ctx, "PNG 里没有人设卡数据", "No card data in this PNG").toString());
                            }
                        } else {
                            jsonText = new String(bytes, Charsets.UTF_8);
                        }
                        JSONObject root = new JSONObject(jsonText);
                        JSONObject d = root.optJSONObject("data");
                        if (d == null) {
                            d = root;
                        }
                        String strOptString = d.optString("name");
                        if (StringsKt.isBlank(strOptString)) {
                            throw new IllegalStateException("card has no name".toString());
                        }
                        String name = strOptString;
                        MinisApp applicationContext = ctx.getApplicationContext();
                        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.openminis.app.MinisApp");
                        ProviderRepository repo = applicationContext.getProviderRepository();
                        Intrinsics.checkNotNull(name);
                        String lowerCase = name.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        String strTrim = StringsKt.trim(new Regex("[^a-z0-9]+").replace(lowerCase, "_"), new char[]{'_'});
                        if (StringsKt.isBlank(strTrim)) {
                            strTrim = "persona_" + (System.currentTimeMillis() % ((long) 100000));
                        }
                        String slug = strTrim;
                        Sequence $this$first$iv = SequencesKt.generateSequence(slug, new Function1() { // from class: com.openminis.app.mibot.bots.PersonaCards$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj2) {
                                return PersonaCards.import$lambda$15$lambda$3((String) obj2);
                            }
                        });
                        Iterator it3 = $this$first$iv.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                            }
                            Object element$iv = it3.next();
                            String cand = (String) element$iv;
                            Iterable $this$none$iv = repo.getSubAgents();
                            PersonaCards $this$import_u24lambda_u2416 = $this$import_u24lambda_u2415;
                            if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                                Iterator it4 = $this$none$iv.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        i = i2;
                                        z = true;
                                        break;
                                    }
                                    Iterable $this$none$iv2 = $this$none$iv;
                                    Iterator it5 = it4;
                                    i = i2;
                                    String cand2 = cand;
                                    if (StringsKt.equals(((SubAgentDefinition) it4.next()).getName(), cand2, true)) {
                                        z = false;
                                        break;
                                    }
                                    cand = cand2;
                                    i2 = i;
                                    $this$none$iv = $this$none$iv2;
                                    it4 = it5;
                                }
                            } else {
                                i = i2;
                                z = true;
                            }
                            if (z) {
                                String wire = StringsKt.take((String) element$iv, 40);
                                JSONObject jSONObjectOptJSONObject = d.optJSONObject("extensions");
                                JSONObject extras = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("mibot") : null;
                                StringBuilder $this$import_u24lambda_u2415_u24lambda_u2410 = new StringBuilder();
                                $this$import_u24lambda_u2415_u24lambda_u2410.append("You are role-playing the persona \"").append(name).append("\". Stay in character.\n");
                                import$lambda$15$lambda$10$sec(d, $this$import_u24lambda_u2415_u24lambda_u2410, "System", "system_prompt");
                                import$lambda$15$lambda$10$sec(d, $this$import_u24lambda_u2415_u24lambda_u2410, "Description", "description");
                                import$lambda$15$lambda$10$sec(d, $this$import_u24lambda_u2415_u24lambda_u2410, "Personality", "personality");
                                import$lambda$15$lambda$10$sec(d, $this$import_u24lambda_u2415_u24lambda_u2410, "Scenario", "scenario");
                                import$lambda$15$lambda$10$sec(d, $this$import_u24lambda_u2415_u24lambda_u2410, "Example dialogue", "mes_example");
                                import$lambda$15$lambda$10$sec(d, $this$import_u24lambda_u2415_u24lambda_u2410, "Opening line", "first_mes");
                                if (extras != null && (it = extras.optString("speech_habits")) != null) {
                                    if (StringsKt.isBlank(it)) {
                                        it = null;
                                    }
                                    if (it != null) {
                                        $this$import_u24lambda_u2415_u24lambda_u2410.append("\n## Speech habits\n").append(it).append("\n");
                                    }
                                }
                                String instructions = $this$import_u24lambda_u2415_u24lambda_u2410.toString();
                                String strOptString2 = d.optString("creator_notes");
                                if (StringsKt.isBlank(strOptString2)) {
                                    strOptString2 = d.optString("description");
                                }
                                Intrinsics.checkNotNullExpressionValue(strOptString2, "ifBlank(...)");
                                String strTake = StringsKt.take(StringsKt.replace$default(strOptString2, '\n', ' ', false, 4, (Object) null), 200);
                                if (StringsKt.isBlank(strTake)) {
                                    strTake = "Persona: " + name;
                                }
                                String desc = strTake;
                                SubAgentDefinition def = new SubAgentDefinition((String) null, wire, StringsKt.take("[" + name + "] " + desc, 200), StringsKt.take(instructions, 4000), (String) null, (ThinkingLevel) null, false, repo.getSubAgents().size(), 0L, 369, (DefaultConstructorMarker) null);
                                repo.upsertSubAgent(def);
                                File $this$import_u24lambda_u2415_u24lambda_u2413 = new File(ctx.getFilesDir(), "mibot/personas");
                                $this$import_u24lambda_u2415_u24lambda_u2413.mkdirs();
                                FilesKt.writeText$default(FilesKt.resolve($this$import_u24lambda_u2415_u24lambda_u2413, def.getId() + ".json"), jsonText, (Charset) null, 2, (Object) null);
                                if (isPng) {
                                    File $this$import_u24lambda_u2415_u24lambda_u2414 = BotsPageKt.avatarFile(ctx, def.getId());
                                    File parentFile = $this$import_u24lambda_u2415_u24lambda_u2414.getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                    }
                                    FilesKt.writeBytes($this$import_u24lambda_u2415_u24lambda_u2414, bytes);
                                }
                                obj = Result.constructor-impl(LangKt.tc(ctx, "已导入「" + name + "」", "Imported \"" + name + "\""));
                                break;
                            }
                            i2 = i;
                            $this$import_u24lambda_u2415 = $this$import_u24lambda_u2416;
                        }
                        Throwable it6 = Result.exceptionOrNull-impl(obj);
                        if (it6 != null) {
                            String strTc = LangKt.tc(ctx, "导入失败：", "Import failed: ");
                            String message = it6.getMessage();
                            if (message == null) {
                                message = it6.getClass().getSimpleName();
                            }
                            obj = strTc + message;
                        }
                        return (String) obj;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(it2, th);
                        throw th2;
                    }
                }
            }
            throw new IllegalStateException("cannot read file".toString());
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String import$lambda$15$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it + "_";
    }

    private static final void import$lambda$15$lambda$10$sec(JSONObject d, StringBuilder $this_buildString, String label, String key) {
        String it = d.optString(key);
        Intrinsics.checkNotNull(it);
        if (StringsKt.isBlank(it)) {
            it = null;
        }
        if (it != null) {
            $this_buildString.append("\n## ").append(label).append("\n").append(it).append("\n");
        }
    }

    private final String pngCard(byte[] b) {
        byte[] chunk;
        int nul;
        Object obj;
        String ccv3 = null;
        String chara = null;
        int pos = 8;
        while (pos + 12 <= b.length) {
            int len = (b[pos + 3] & 255) | ((b[pos] & 255) << 24) | ((b[pos + 1] & 255) << 16) | ((b[pos + 2] & 255) << 8);
            String type = new String(b, pos + 4, 4, Charsets.ISO_8859_1);
            int start = pos + 8;
            if (len >= 0 && start + len <= b.length) {
                if (Intrinsics.areEqual(type, "tEXt") && (nul = ArraysKt.indexOf((chunk = ArraysKt.copyOfRange(b, start, start + len)), (byte) 0)) > 0) {
                    String key = new String(chunk, 0, nul, Charsets.ISO_8859_1);
                    String value = new String(chunk, nul + 1, (chunk.length - nul) - 1, Charsets.ISO_8859_1);
                    try {
                        Result.Companion companion = Result.Companion;
                        PersonaCards personaCards = this;
                        byte[] bArrDecode = Base64.decode(value, 0);
                        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                        obj = Result.constructor-impl(new String(bArrDecode, Charsets.UTF_8));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    String decoded = (String) obj;
                    if (StringsKt.equals(key, "ccv3", true)) {
                        ccv3 = decoded;
                    }
                    if (StringsKt.equals(key, "chara", true)) {
                        chara = decoded;
                    }
                }
                if (Intrinsics.areEqual(type, "IEND")) {
                    break;
                }
                pos = start + len + 4;
            } else {
                break;
            }
        }
        return ccv3 == null ? chara : ccv3;
    }
}
