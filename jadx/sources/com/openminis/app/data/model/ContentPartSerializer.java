package com.openminis.app.data.model;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.uistate.InterfacesKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.JsonContentPolymorphicSerializer;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ContentPart.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0014¨\u0006\t"}, d2 = {"Lcom/openminis/app/data/model/ContentPartSerializer;", "Lkotlinx/serialization/json/JsonContentPolymorphicSerializer;", "Lcom/openminis/app/data/model/ContentPart;", "<init>", "()V", "selectDeserializer", "Lkotlinx/serialization/KSerializer;", InterfacesKt.DESCRIBED_ELEMENT, "Lkotlinx/serialization/json/JsonElement;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContentPartSerializer extends JsonContentPolymorphicSerializer<ContentPart> {
    public static final int $stable = 0;
    public static final ContentPartSerializer INSTANCE = new ContentPartSerializer();

    private ContentPartSerializer() {
        super(Reflection.getOrCreateKotlinClass(ContentPart.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // kotlinx.serialization.json.JsonContentPolymorphicSerializer
    public DeserializationStrategy<ContentPart> selectDeserializer(JsonElement element) {
        JsonPrimitive jsonPrimitive;
        Intrinsics.checkNotNullParameter(element, "element");
        JsonElement jsonElement = (JsonElement) JsonElementKt.getJsonObject(element).get((Object) ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
        String content = (jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : jsonPrimitive.getContent();
        if (content != null) {
            switch (content.hashCode()) {
                case -1140106033:
                    if (content.equals("toolUse")) {
                        return ContentPart.Tool.INSTANCE.serializer();
                    }
                    break;
                case -900786673:
                    if (content.equals("mediaRef")) {
                        return ContentPart.Media.INSTANCE.serializer();
                    }
                    break;
                case -395736107:
                    if (content.equals("toolResult")) {
                        return ContentPart.Result.INSTANCE.serializer();
                    }
                    break;
                case 3556653:
                    if (content.equals("text")) {
                        return ContentPart.Text.INSTANCE.serializer();
                    }
                    break;
            }
        }
        return ContentPart.Text.INSTANCE.serializer();
    }
}
