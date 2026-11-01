package com.eerussianguy.beneath.providers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import com.eerussianguy.beneath.Accessors;
import com.eerussianguy.beneath.Beneath;
import com.eerussianguy.beneath.common.items.BeneathItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import net.dries007.tfc.TerraFirmaCraft;
import net.dries007.tfc.common.component.heat.HeatCapability;
import net.dries007.tfc.common.component.heat.HeatDefinition;
import net.dries007.tfc.common.fluids.TFCFluids;
import net.dries007.tfc.util.Helpers;
import net.dries007.tfc.util.Metal;
import net.dries007.tfc.util.data.DataManager;
import net.dries007.tfc.util.data.FluidHeat;

public class BuiltinItemHeat extends DataManagerProvider<HeatDefinition> implements Accessors
{
    public static <T> void fakeDataManager(DataManager<T> manager, Map<String, T> values)
    {
        final Map<ResourceLocation, T> map = new HashMap<>();
        for (T value : manager.getValues())
        {
            map.put(manager.getId(value), value);
        }
        for (Map.Entry<String, T> entry : values.entrySet())
        {
            map.put(Helpers.identifier(entry.getKey()), entry.getValue());
        }
        manager.bindValues(map);
    }

    public static final float FLUID_HEAT_CAPACITY = 0.003f;

    public final List<MeltingRecipe> meltingRecipes = new ArrayList<>();

    public BuiltinItemHeat(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup)
    {
        super(HeatCapability.MANAGER, output, lookup, TerraFirmaCraft.MOD_ID);
    }

    @Override
    protected void addData(HolderLookup.Provider provider)
    {
        fakeDataManager(FluidHeat.MANAGER, Map.of(
            Metal.BISMUTH_BRONZE.getSerializedName(), fluidHeat(Metal.BISMUTH_BRONZE, 0.35f, 985),
            Metal.BLACK_BRONZE.getSerializedName(), fluidHeat(Metal.BLACK_BRONZE, 0.35f, 1070),
            Metal.BRONZE.getSerializedName(), fluidHeat(Metal.BRONZE, 0.35f, 950),
            Metal.COPPER.getSerializedName(), fluidHeat(Metal.COPPER, 0.35f, 1080),
            Metal.GOLD.getSerializedName(), fluidHeat(Metal.GOLD, 0.6f, 1060),
            Metal.WROUGHT_IRON.getSerializedName(), fluidHeat(Metal.WROUGHT_IRON, 0.35f, 1535),
            Metal.STEEL.getSerializedName(), fluidHeat(Metal.STEEL, 0.35f, 1540),
            Metal.BLACK_STEEL.getSerializedName(), fluidHeat(Metal.BLACK_STEEL, 0.35f, 1485),
            Metal.BLUE_STEEL.getSerializedName(), fluidHeat(Metal.BLUE_STEEL, 0.35f, 1540),
            Metal.RED_STEEL.getSerializedName(), fluidHeat(Metal.RED_STEEL, 0.35f, 1540)
        ));

        addAndMelt(BeneathItems.GOLD_CHUNK, Metal.GOLD, 100);

        BeneathItems.HANGING_SIGNS.values().stream()
            .flatMap(map -> map.keySet().stream())
            .distinct()
            .forEach(metal -> addAndMelt(
                "hanging_sign/" + metal.getSerializedName(),
                metal.getSerializedName() + "/hanging_sign",
                Ingredient.of(BeneathItems.HANGING_SIGNS.values().stream().map(map -> new ItemStack(map.get(metal)))),
                metal,
                4
            ));
    }

    private static FluidHeat fluidHeat(Metal metal, float baseHeatCapacity, float meltTemperature)
    {
        return new FluidHeat(TFCFluids.METALS.get(metal).getSource(), meltTemperature, FLUID_HEAT_CAPACITY / baseHeatCapacity);
    }

    private void addAndMelt(ItemLike item, Metal metal, int units)
    {
        addAndMelt(nameOf(item), nameOf(item), Ingredient.of(item), metal, units);
    }

    private void addAndMelt(String recipeName, String heatName, Ingredient ingredient, Metal metal, int units)
    {
        meltingRecipes.add(new MeltingRecipe(recipeName, ingredient, metal, units));
        add(heatName, ingredient, metal, units);
    }

    private void add(String name, Ingredient ingredient, Metal metal, int units)
    {
        add(name, Helpers.identifier(metal.getSerializedName()), ingredient, units);
    }

    private void add(String name, ResourceLocation metalSerializedName, Ingredient ingredient, int units)
    {
        if (FluidHeat.MANAGER.getValues().isEmpty())
        {
            Beneath.LOGGER.error("FluidHeat manager has not been loaded.");
            return;
        }
        final FluidHeat fluidHeat = FluidHeat.MANAGER.getOrThrow(metalSerializedName);
        add(name, new HeatDefinition(
            ingredient,
            (fluidHeat.specificHeatCapacity() / FLUID_HEAT_CAPACITY) * (units / 100f),
            fluidHeat.meltTemperature() * 0.6f,
            fluidHeat.meltTemperature() * 0.8f));
    }

    record MeltingRecipe(String name, Ingredient ingredient, Metal metal, int units) {}
}
