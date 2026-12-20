package net.damushken.starve_no_more.util;

import io.netty.buffer.ByteBuf;
import net.damushken.starve_no_more.StarveNoMore;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ModAttachments {

    public record PlumpState(boolean plump, boolean playerLineage,
                             boolean effectivePlump, float scale) {

        public static final PlumpState DEFAULT = new PlumpState(false, false, false, 1.25f);

        public static final StreamCodec<ByteBuf, PlumpState> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.BOOL, PlumpState::plump,
                ByteBufCodecs.BOOL, PlumpState::playerLineage,
                ByteBufCodecs.BOOL, PlumpState::effectivePlump,
                ByteBufCodecs.FLOAT, PlumpState::scale,
                PlumpState::new);
    }

    private static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, StarveNoMore.MOD_ID);

    public static final Supplier<AttachmentType<PlumpState>> PLUMP_STATE =
            ATTACHMENTS.register("plump_state", () ->
                    AttachmentType.builder(() -> PlumpState.DEFAULT)
                            .sync(PlumpState.STREAM_CODEC)
                            .build());

    public static void register(IEventBus modEventBus) {
        ATTACHMENTS.register(modEventBus);
    }
}
