package com.teammoeg.immersiveindustry.util;

import blusunrize.immersiveengineering.client.gui.info.FluidInfoArea;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.IFluidTank;

public class AccessableFluidInfoArea extends FluidInfoArea implements AccessableInfoArea<FluidStack> {
	Rect2i area;
	IFluidTank tank;
	public AccessableFluidInfoArea(IFluidTank tank, Rect2i area, int overlayUMin, int overlayVMin, int overlayWidth, int overlayHeight, ResourceLocation overlayTexture) {
		// IE 12 expects the overlay size, not the UV origin. Passing UV coordinates here
		// draws a huge missing-texture rectangle across the screen.
		// IE 12's FluidInfoArea calls GuiGraphics.blitSprite, so this argument must be a
		// GUI-atlas sprite id, not a full GUI texture path.
		super(tank, area, overlayWidth, overlayHeight,
				net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("immersiveengineering", "fermenter/tank_overlay"));
		this.area=area;
		this.tank=tank;
	}
	@Override
	public Rect2i getArea() {
		return area;
	}
	@Override
	public FluidStack getStack() {
		return tank.getFluid();
	}
}
