package mcdii.amethyst;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.phys.Vec3;

public final class moditems {
	private moditems() {}

	public static final Item axe = register("axe");
	public static final Item axe_unique = register("axe_unique");
	public static final Item battlestaff = register("battlestaff");
	public static final Item battlestaff_unique = register("battlestaff_unique");
	public static final Item claymore = register("claymore");
	public static final Item claymore_unique = register("claymore_unique");
	public static final Item cleaver = register("cleaver");
	public static final Item cleaver_unique = register("cleaver_unique");
	public static final Item curvedgreatsword = register("curvedgreatsword");
	public static final Item curvedgreatsword_unique = register("curvedgreatsword_unique");
	public static final Item dagger = register("dagger");
	public static final Item dagger_unique = register("dagger_unique");
	public static final Item daggers = register("daggers");
	public static final Item daggers_unique = register("daggers_unique");
	public static final Item glaive = register("glaive");
	public static final Item glaive_unique = register("glaive_unique");
	public static final Item greataxe = register("greataxe");
	public static final Item greataxe_unique = register("greataxe_unique");
	public static final Item greatsword = register("greatsword");
	public static final Item greatsword_unique = register("greatsword_unique");
	public static final Item moonsword = register("moonsword");
	public static final Item moonsword_unique = register("moonsword_unique");
	public static final Item pickaxe = register("pickaxe");
	public static final Item pickaxe_unique = register("pickaxe_unique");
	public static final Item pike = register("pike");
	public static final Item sabre = register("sabre");
	public static final Item sabre_unique = register("sabre_unique");
	public static final Item scythe = register("scythe");
	public static final Item scythe_unique = register("scythe_unique");
	public static final Item shortspear = register("shortspear");
	public static final Item shortspear_unique = register("shortspear_unique");
	public static final Item shovel = register("shovel");
	public static final Item shovel_unique = register("shovel_unique");
	public static final Item straightsword = register("straightsword");
	public static final Item straightsword_unique = register("straightsword_unique");
	public static final Item sword = register("sword");
	public static final Item sword_unique = register("sword_unique");
	public static final Item sword_var1 = register("sword_var1");

	private static Item register(String name) {
		Identifier id = Identifier.fromNamespaceAndPath(MCDungeonsIIPort.MOD_ID, name);
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
		WeaponStats stats = WeaponStats.forName(name);
		Item.Properties properties = new Item.Properties()
				.sword(ToolMaterial.WOOD, stats.mcdDamage / 10.0F, stats.attackSpeedModifier)
				.durability(stats.durability)
				.setId(key);
		return Registry.register(BuiltInRegistries.ITEM, key, new DungeonsWeaponItem(properties, stats));
	}

	public static void initialize() {
		Identifier tabId = Identifier.fromNamespaceAndPath(MCDungeonsIIPort.MOD_ID, "weapons");
		ResourceKey<CreativeModeTab> tabKey = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), tabId);
		CreativeModeTab tab = CreativeModeTab.builder(CreativeModeTab.Row.BOTTOM, 0)
				.title(Component.translatable("itemGroup.mc-dungeons-ii-port.weapons"))
				.icon(() -> new ItemStack(greatsword))
				.displayItems((parameters, output) -> {
					output.accept(axe);
					output.accept(axe_unique);
					output.accept(battlestaff);
					output.accept(battlestaff_unique);
					output.accept(claymore);
					output.accept(claymore_unique);
					output.accept(cleaver);
					output.accept(cleaver_unique);
					output.accept(curvedgreatsword);
					output.accept(curvedgreatsword_unique);
					output.accept(dagger);
					output.accept(dagger_unique);
					output.accept(daggers);
					output.accept(daggers_unique);
					output.accept(glaive);
					output.accept(glaive_unique);
					output.accept(greataxe);
					output.accept(greataxe_unique);
					output.accept(greatsword);
					output.accept(greatsword_unique);
					output.accept(moonsword);
					output.accept(moonsword_unique);
					output.accept(pickaxe);
					output.accept(pickaxe_unique);
					output.accept(pike);
					output.accept(sabre);
					output.accept(sabre_unique);
					output.accept(scythe);
					output.accept(scythe_unique);
					output.accept(shortspear);
					output.accept(shortspear_unique);
					output.accept(shovel);
					output.accept(shovel_unique);
					output.accept(straightsword);
					output.accept(straightsword_unique);
					output.accept(sword);
					output.accept(sword_unique);
					output.accept(sword_var1);
				})
				.build();
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, tabKey, tab);
	}

	private enum SpecialEffect {
		NONE,
		ELEMENTAL,
		SWEEP,
		LEECH,
		POISON,
		VANGUARD,
		STRENGTH,
		PULL,
		PROSPECTOR,
		LIGHTNING,
		HASTE,
		FROST,
		FIRE,
		WEAKNESS
	}

	private record WeaponStats(float mcdDamage, float attackSpeedModifier, int durability, SpecialEffect effect) {
		private static WeaponStats forName(String name) {
			String baseName = name.endsWith("_unique") ? name.substring(0, name.length() - 7) : name;
			float damage = switch (baseName) {
				case "axe", "pike", "sabre", "sword", "sword_var1" -> 22.0F;
				case "battlestaff" -> 30.0F;
				case "claymore" -> 25.0F;
				case "cleaver" -> 18.0F;
				case "curvedgreatsword", "greatsword" -> 18.0F;
				case "dagger" -> 25.0F;
				case "daggers" -> 9.0F;
				case "glaive" -> 28.0F;
				case "greataxe" -> 30.0F;
				case "moonsword" -> 23.0F;
				case "pickaxe" -> 24.0F;
				case "scythe" -> 30.0F;
				case "shortspear" -> 20.0F;
				case "shovel" -> 60.0F;
				case "straightsword" -> 26.0F;
				default -> 20.0F;
			};

			float speed = switch (baseName) {
				case "dagger", "daggers" -> -0.8F;
				case "sabre", "shortspear", "moonsword" -> -1.4F;
				case "axe", "cleaver", "pickaxe", "pike", "scythe", "sword", "sword_var1" -> -2.0F;
				case "battlestaff", "glaive", "greataxe", "greatsword", "curvedgreatsword", "claymore", "shovel" -> -2.8F;
				default -> -2.2F;
			};

			int durability = switch (baseName) {
				case "dagger", "daggers" -> 220;
				case "sabre", "sword", "sword_var1", "straightsword", "moonsword" -> 300;
				case "axe", "cleaver", "pike", "pickaxe", "shortspear" -> 360;
				case "battlestaff", "glaive", "scythe" -> 420;
				case "claymore", "curvedgreatsword", "greataxe", "greatsword", "shovel" -> 520;
				default -> 340;
			};
			if (name.endsWith("_unique")) durability = Math.round(durability * 1.2F);

			SpecialEffect effect = switch (name) {
				case "axe_unique" -> SpecialEffect.HASTE;
				case "battlestaff_unique" -> SpecialEffect.ELEMENTAL;
				case "claymore_unique", "shovel_unique" -> SpecialEffect.SWEEP;
				case "cleaver_unique", "scythe_unique" -> SpecialEffect.LEECH;
				case "curvedgreatsword_unique", "greatsword_unique" -> SpecialEffect.PULL;
				case "dagger_unique", "shortspear_unique" -> SpecialEffect.WEAKNESS;
				case "daggers_unique" -> SpecialEffect.POISON;
				case "glaive_unique" -> SpecialEffect.VANGUARD;
				case "greataxe_unique" -> SpecialEffect.STRENGTH;
				case "moonsword_unique", "sabre_unique" -> SpecialEffect.HASTE;
				case "pickaxe_unique" -> SpecialEffect.PROSPECTOR;
				case "pike_unique" -> SpecialEffect.LIGHTNING;
				case "straightsword_unique" -> SpecialEffect.FROST;
				case "sword_unique" -> SpecialEffect.FIRE;
				default -> SpecialEffect.NONE;
			};

			return new WeaponStats(damage, speed, durability, effect);
		}
	}

	private static final class DungeonsWeaponItem extends Item {
		private final WeaponStats stats;

		private DungeonsWeaponItem(Properties properties, WeaponStats stats) {
			super(properties);
			this.stats = stats;
		}

		@Override
		public float getAttackDamageBonus(Entity target, float damage, DamageSource source) {
			float bonus = super.getAttackDamageBonus(target, damage, source);
			if (stats.effect == SpecialEffect.VANGUARD && target instanceof LivingEntity living
					&& living.getHealth() >= living.getMaxHealth()) {
				return bonus + damage * 0.6F;
			}
			return bonus;
		}

		@Override
		public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
			if (!attacker.level().isClientSide()) applySpecialEffect(target, attacker);
			stack.hurtAndBreak(1, attacker, EquipmentSlot.MAINHAND);
		}

		private void applySpecialEffect(LivingEntity target, LivingEntity attacker) {
			switch (stats.effect) {
				case ELEMENTAL -> {
					if (target.isDeadOrDying() && chance(attacker, 0.25F)) {
						switch (attacker.level().getRandom().nextInt(4)) {
							case 0 -> attacker.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 100));
							case 1 -> attacker.addEffect(new MobEffectInstance(MobEffects.SPEED, 100, 0));
							case 2 -> attacker.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 100, 0));
							default -> attacker.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 0));
						}
					}
				}
				case SWEEP -> {
					float splashDamage = (float) attacker.getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.5F;
					for (LivingEntity nearby : target.level().getEntitiesOfClass(LivingEntity.class,
							target.getBoundingBox().inflate(1.75), entity -> entity != target && entity != attacker && entity.isAlive())) {
						nearby.hurt(attacker.damageSources().mobAttack(attacker), splashDamage);
					}
				}
				case LEECH -> {
					if (target.isDeadOrDying()) attacker.heal(attacker.getMaxHealth() * 0.07F);
				}
				case POISON -> {
					if (chance(attacker, 0.2F)) target.addEffect(new MobEffectInstance(MobEffects.POISON, 80));
				}
				case STRENGTH -> {
					if (chance(attacker, 0.7F)) attacker.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 100, 0));
				}
				case PULL -> {
					for (LivingEntity nearby : attacker.level().getEntitiesOfClass(LivingEntity.class,
							attacker.getBoundingBox().inflate(10.0), entity -> entity != attacker && entity.isAlive())) {
						Vec3 towardAttacker = attacker.position().subtract(nearby.position()).normalize().scale(0.35);
						nearby.addDeltaMovement(towardAttacker);
					}
				}
				case PROSPECTOR -> {
					if (target.isDeadOrDying() && attacker instanceof Player player && chance(attacker, 0.15F)) {
						player.getInventory().add(new ItemStack(Items.EMERALD));
					}
				}
				case LIGHTNING -> {
					float extraDamage = (float) attacker.getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.25F;
					target.hurt(attacker.damageSources().lightningBolt(), extraDamage);
				}
				case HASTE -> {
					if (chance(attacker, 0.2F)) attacker.addEffect(new MobEffectInstance(MobEffects.SPEED, 60, 0));
				}
				case FROST -> target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 50, 1));
				case FIRE -> target.igniteForSeconds(4.0F);
				case WEAKNESS -> {
					if (chance(attacker, 0.2F)) target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80));
				}
				case VANGUARD, NONE -> {}
			}
		}

		private static boolean chance(LivingEntity entity, float chance) {
			return entity.level().getRandom().nextFloat() < chance;
		}
	}
}
