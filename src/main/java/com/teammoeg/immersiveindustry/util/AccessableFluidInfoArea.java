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
		super(tank, area, overlayWidth, overlayHeight, overlayTexture);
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
