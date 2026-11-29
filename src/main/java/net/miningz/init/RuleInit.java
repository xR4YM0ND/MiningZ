package net.miningz.init;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.VerticalSurfaceType;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.noise.NoiseParametersKeys;
import net.minecraft.world.gen.surfacebuilder.MaterialRules;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class RuleInit {

    private static final MaterialRules.MaterialRule GRANITE = MaterialRules.block(Blocks.GRANITE.getDefaultState());
    private static final MaterialRules.MaterialRule ANDESITE = MaterialRules.block(Blocks.ANDESITE.getDefaultState());
    private static final MaterialRules.MaterialRule TUFF = MaterialRules.block(Blocks.TUFF.getDefaultState());
    private static final MaterialRules.MaterialRule CALCITE = MaterialRules.block(Blocks.CALCITE.getDefaultState());
    private static final MaterialRules.MaterialRule DIORITE = MaterialRules.block(Blocks.DIORITE.getDefaultState());
    private static final MaterialRules.MaterialRule BLACKSTONE = MaterialRules.block(Blocks.BLACKSTONE.getDefaultState());
    private static final MaterialRules.MaterialRule SMOOTH_BASALT = MaterialRules.block(Blocks.SMOOTH_BASALT.getDefaultState());

    private static final boolean isMeadowLoaded = FabricLoader.getInstance().isModLoaded("meadow");
    private static final boolean isNaturesSpiritLoaded = FabricLoader.getInstance().isModLoaded("natures_spirit");
    private static final boolean isAlpineWhispersLoaded = FabricLoader.getInstance().isModLoaded("alpinewhispers");
    private static final boolean isHearthAndTimberLoaded = FabricLoader.getInstance().isModLoaded("hearth_and_timber");

    private static final Identifier LIMESTONE = Identifier.of("meadow", "limestone");
    private static final Identifier TRAVERTINE = Identifier.of("natures_spirit", "travertine");
    private static final Identifier ALPINE_GNEISS = Identifier.of("alpinewhispers", "alpine_gneiss");
    private static final Identifier GROUTLESS_RUBBLESTONE = Identifier.of("hearth_and_timber", "groutless_rubblestone");

    private static final MaterialRules.MaterialCondition BEDROCK_FLOOR = MaterialRules.verticalGradient("bedrock_floor", YOffset.getBottom(), YOffset.aboveBottom(5));

    private static final Logger LOGGER = LogManager.getLogger("MiningZ");

    private static volatile MaterialRules.MaterialRule miningRules;

    public static void init() {

    }

    public static MaterialRules.MaterialRule getMiningRules() {
        if (miningRules == null) {
            MaterialRules.MaterialRule customRules = createMiningRules();
            miningRules = MaterialRules.condition(MaterialRules.not(BEDROCK_FLOOR), MaterialRules.sequence(
                    MaterialRules.condition(MaterialRules.water(0, 0), customRules),
                    MaterialRules.condition(MaterialRules.not(MaterialRules.stoneDepth(0, true, 0, VerticalSurfaceType.FLOOR)), customRules)));
        }
        return miningRules;
    }

    private static boolean useModdedRules() {
        if (!isMeadowLoaded || !isNaturesSpiritLoaded || !isAlpineWhispersLoaded || !isHearthAndTimberLoaded) {
            return false;
        }
        for (Identifier blockId : List.of(LIMESTONE, TRAVERTINE, ALPINE_GNEISS, GROUTLESS_RUBBLESTONE)) {
            if (!Registries.BLOCK.containsId(blockId)) {
                LOGGER.warn("Block {} is missing, falling back to the vanilla stone layers.", blockId);
                return false;
            }
        }
        return true;
    }

    private static MaterialRules.MaterialRule createMiningRules() {

        MaterialRules.MaterialCondition highNoise = MaterialRules.noiseThreshold(NoiseParametersKeys.CALCITE, 0.2, 0.4);

        if (useModdedRules()) {

            MaterialRules.MaterialCondition lowNoise = MaterialRules.noiseThreshold(NoiseParametersKeys.CALCITE, 0.15, 0.3);

            MaterialRules.MaterialRule sequence = MaterialRules.sequence(

                    MaterialRules.condition(
                            MaterialRules.aboveY(YOffset.fixed(48), 1),
                            MaterialRules.condition(
                                    MaterialRules.not(MaterialRules.aboveY(YOffset.fixed(56), 1)),
                                    ANDESITE
                            )
                    ),

                    MaterialRules.condition(
                            MaterialRules.aboveY(YOffset.fixed(39), 1),
                            MaterialRules.condition(
                                    MaterialRules.not(MaterialRules.aboveY(YOffset.fixed(48), 1)),
                                    MaterialRules.sequence(
                                            MaterialRules.condition(highNoise, CALCITE),
                                            DIORITE
                                    )
                            )
                    ),

                    MaterialRules.condition(
                            MaterialRules.aboveY(YOffset.fixed(29), 1),
                            MaterialRules.condition(
                                    MaterialRules.not(MaterialRules.aboveY(YOffset.fixed(39), 1)),
                                    MaterialRules.block(Registries.BLOCK.get(LIMESTONE).getDefaultState())
                            )
                    ),

                    MaterialRules.condition(
                            MaterialRules.aboveY(YOffset.fixed(6), 1),
                            MaterialRules.condition(
                                    MaterialRules.not(MaterialRules.aboveY(YOffset.fixed(29), 1)),
                                    MaterialRules.sequence(
                                            MaterialRules.condition(lowNoise, MaterialRules.block(Registries.BLOCK.get(TRAVERTINE).getDefaultState())),
                                            MaterialRules.block(Registries.BLOCK.get(ALPINE_GNEISS).getDefaultState())
                                    )
                            )
                    ),

                    MaterialRules.condition(
                            MaterialRules.aboveY(YOffset.fixed(-2), 1),
                            MaterialRules.condition(
                                    MaterialRules.not(MaterialRules.aboveY(YOffset.fixed(6), 1)),
                                    GRANITE
                            )
                    ),

                    MaterialRules.condition(
                            MaterialRules.aboveY(YOffset.fixed(-23), 1),
                            MaterialRules.condition(
                                    MaterialRules.not(MaterialRules.aboveY(YOffset.fixed(-2), 1)),
                                    TUFF
                            )
                    ),

                    MaterialRules.condition(
                            MaterialRules.aboveY(YOffset.fixed(-40), 1),
                            MaterialRules.condition(
                                    MaterialRules.not(MaterialRules.aboveY(YOffset.fixed(-23), 1)),
                                    MaterialRules.sequence(
                                        MaterialRules.condition(highNoise, SMOOTH_BASALT),
                                        MaterialRules.block(Registries.BLOCK.get(GROUTLESS_RUBBLESTONE).getDefaultState())
                                    )
                            )
                    ),

                    MaterialRules.condition(
                            MaterialRules.aboveY(YOffset.fixed(-63), 1),
                            MaterialRules.condition(
                                    MaterialRules.not(MaterialRules.aboveY(YOffset.fixed(-54), 1)),
                                    BLACKSTONE
                            )
                    )
            );

            return sequence;
        } else {
            MaterialRules.MaterialRule sequence = MaterialRules.sequence(

                    MaterialRules.condition(
                            MaterialRules.aboveY(YOffset.fixed(27), 1),
                            MaterialRules.condition(
                                    MaterialRules.not(MaterialRules.aboveY(YOffset.fixed(41), 1)),
                                    ANDESITE
                            )
                    ),

                    MaterialRules.condition(
                            MaterialRules.aboveY(YOffset.fixed(18), 1),
                            MaterialRules.condition(
                                    MaterialRules.not(MaterialRules.aboveY(YOffset.fixed(27), 1)),
                                    MaterialRules.sequence(
                                            MaterialRules.condition(highNoise, CALCITE),
                                            DIORITE
                                    )
                            )
                    ),

                    MaterialRules.condition(
                            MaterialRules.aboveY(YOffset.fixed(4), 1),
                            MaterialRules.condition(
                                    MaterialRules.not(MaterialRules.aboveY(YOffset.fixed(18), 1)),
                                    GRANITE
                            )
                    ),

                    MaterialRules.condition(
                            MaterialRules.aboveY(YOffset.fixed(-14), 1),
                            MaterialRules.condition(
                                    MaterialRules.not(MaterialRules.aboveY(YOffset.fixed(4), 1)),
                                    TUFF
                            )
                    ),

                    MaterialRules.condition(
                            MaterialRules.aboveY(YOffset.fixed(-31), 1),
                            MaterialRules.condition(
                                    MaterialRules.not(MaterialRules.aboveY(YOffset.fixed(-14), 1)),
                                    SMOOTH_BASALT
                            )
                    ),

                    MaterialRules.condition(
                            MaterialRules.aboveY(YOffset.fixed(-63), 1),
                            MaterialRules.condition(
                                    MaterialRules.not(MaterialRules.aboveY(YOffset.fixed(-54), 1)),
                                    BLACKSTONE
                            )
                    )
            );
            return sequence;
        }

    }
}
