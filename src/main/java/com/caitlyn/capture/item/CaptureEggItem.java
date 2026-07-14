package com.caitlyn.capture.item;

import com.caitlyn.capture.CaptureEgg;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

import java.util.List;
import java.util.Optional;

/**
 * A reusable "Capture Egg" that can hold exactly one mob at a time.
 * Right click a mob to suck it in, right click again (in air/on a block) to let it back out.
 */
public class CaptureEggItem extends Item {

    // Any entity type in this tag can NEVER be captured, even though everything else can.
    // Vanilla ships with just the Ender Dragon in it (see the tag json), and you can add
    // any modded boss id to that same json without touching this code at all.
    public static final TagKey<EntityType<?>> UNCAPTURABLE =
            TagKey.of(RegistryKeys.ENTITY_TYPE, new Identifier(CaptureEgg.MOD_ID, "uncapturable"));

    private static final String NBT_ENTITY = "CapturedEntity";
    private static final String NBT_NAME = "CapturedName";

    public CaptureEggItem(Settings settings) {
        super(settings);
    }

    public static boolean isCaptured(ItemStack stack) {
        return stack.hasNbt() && stack.getNbt().contains(NBT_ENTITY);
    }

    // ---------- CAPTURING (shared logic, used by useOnEntity AND the villager-trade-bypass mixin) ----------
    public static ActionResult attemptCapture(ItemStack stack, PlayerEntity user, LivingEntity entity) {
        if (isCaptured(stack)) {
            return ActionResult.PASS;
        }

        if (entity.getType().isIn(UNCAPTURABLE)) {
            if (!user.getWorld().isClient) {
                user.sendMessage(Text.literal("This creature refuses to be captured!")
                        .formatted(Formatting.RED), true);
            }
            return ActionResult.FAIL;
        }

        if (user.getWorld().isClient) {
            // Let the server do the real work; just acknowledge the click on the client.
            return ActionResult.SUCCESS;
        }

        NbtCompound entityNbt = new NbtCompound();
        entity.writeNbt(entityNbt); // this also saves villager profession + trade "Offers" automatically
        entityNbt.putString("id", EntityType.getId(entity.getType()).toString());

        NbtCompound stackNbt = stack.getOrCreateNbt();
        stackNbt.put(NBT_ENTITY, entityNbt);
        stackNbt.putString(NBT_NAME, entity.getDisplayName().getString());

        entity.discard();

        user.getWorld().playSound(null, user.getBlockPos(), SoundEvents.ITEM_BUNDLE_INSERT,
                SoundCategory.PLAYERS, 1.0F, 1.0F);

        return ActionResult.CONSUME;
    }

    // Called automatically when you right click directly on a living entity that
    // does NOT already consume the click for its own purpose (trading, taming, etc.).
    @Override
    public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity entity, Hand hand) {
        return attemptCapture(stack, user, entity);
    }

    // ---------- RELEASING ----------
    // Called when you right click in the air or on a block (i.e. NOT on an entity).
    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);

        if (!isCaptured(stack)) {
            return TypedActionResult.pass(stack);
        }

        if (world.isClient) {
            return TypedActionResult.success(stack);
        }

        NbtCompound stackNbt = stack.getNbt();
        NbtCompound entityNbt = stackNbt.getCompound(NBT_ENTITY);

        Optional<Entity> releasedOpt = EntityType.getEntityFromNbt(entityNbt, world);
        if (releasedOpt.isPresent()) {
            Entity released = releasedOpt.get();
            released.refreshPositionAndAngles(
                    user.getX() + user.getRotationVector().x,
                    user.getY(),
                    user.getZ() + user.getRotationVector().z,
                    user.getYaw(), 0);
            world.spawnEntity(released);

            world.playSound(null, user.getBlockPos(), SoundEvents.ITEM_BUNDLE_REMOVE_ONE,
                    SoundCategory.PLAYERS, 1.0F, 1.0F);

            stackNbt.remove(NBT_ENTITY);
            stackNbt.remove(NBT_NAME);
        }

        return TypedActionResult.consume(stack);
    }

    // ---------- GLINT WHEN FULL ----------
    @Override
    public boolean hasGlint(ItemStack stack) {
        return isCaptured(stack);
    }

    // ---------- PURPLE ITEM NAME ----------
    @Override
    public Text getName(ItemStack stack) {
        MutableText name = Text.translatable(this.getTranslationKey(stack));
        return name.formatted(Formatting.LIGHT_PURPLE);
    }

    // ---------- TOOLTIP (shows what's inside) ----------
    @Override
    public void appendTooltip(ItemStack stack, World world, List<Text> tooltip, TooltipContext context) {
        if (isCaptured(stack)) {
            String capturedName = stack.getNbt().getString(NBT_NAME);
            tooltip.add(Text.literal(capturedName).formatted(Formatting.GRAY, Formatting.ITALIC));

            NbtCompound entityNbt = stack.getNbt().getCompound(NBT_ENTITY);
            if (entityNbt.contains("VillagerData")) {
                NbtCompound villagerData = entityNbt.getCompound("VillagerData");
                String profession = villagerData.getString("profession").replace("minecraft:", "");
                if (!profession.equals("none") && !profession.equals("nitwit")) {
                    String display = profession.substring(0, 1).toUpperCase() + profession.substring(1);
                    tooltip.add(Text.literal(display).formatted(Formatting.DARK_GRAY, Formatting.ITALIC));
                }
            }
        } else {
            tooltip.add(Text.literal("Empty - right click a mob to capture it").formatted(Formatting.DARK_GRAY));
        }
    }
}
