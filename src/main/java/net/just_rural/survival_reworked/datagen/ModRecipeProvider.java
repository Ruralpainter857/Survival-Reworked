package net.just_rural.survival_reworked.datagen;

import net.just_rural.survival_reworked.registries.BlockRegistry;
import net.just_rural.survival_reworked.registries.ItemRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BlockRegistry.TEMPLATE_BLOCK.get())
                .pattern("RWR")
                .pattern("FCF")
                .pattern("PPP")
                .define('P', Tags.Items.STRIPPED_WOODS)
                .define('C', Items.CHEST)
                .define('F', Tags.Items.FENCES_WOODEN)
                .define('R', Items.RED_WOOL)
                .define('W', Items.WHITE_WOOL)
                .unlockedBy("has_dye", has(Items.BLACK_DYE)).save(recipeOutput);
    }
}

