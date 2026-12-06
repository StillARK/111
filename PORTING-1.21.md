# ImmersiveIndustry 1.21.1 移植评估

源：TeamMoegMC/ImmersiveIndustry `1.20` 分支，mod_version 0.2.4
目标：Minecraft 1.21.1 / NeoForge 21.1.267 / IE 1.21.1-12.4.2-194

## 源码规模

- Java 文件：113
- 使用 `net.minecraftforge` 的文件：72
- 独立 Forge import：48
- IE API import：88
- 多方块相关文件：13

## 已确认的 1.20 → 1.21 缺口

### IE API

以下 import 在 IE 12.4.2 中已不存在或已重构（其中部分可能是内部类路径变化）：

```
IEProperties.IEObjState
IEProperties.VisibilityList
FluidTagInput
IERecipeTypes.TypeWithClass
ClientMultiblocks.MultiblockManualData
MultiblockHandler.IMultiblock
RedstoneControl.RSState
StoredCapability
CapabilityReference
IEBlockInterfaces.IBlockOverlayText
IEBlockInterfaces.IConfigurableSides
IEBlockInterfaces.IProcessBE
IEBlockInterfaces.IStateBasedDirectional
IEContainerMenu.MultiblockMenuContext
ResettableCapability
```

### Forge → NeoForge

主要涉及：

```
net.minecraftforge.api.distmarker.*
net.minecraftforge.client.event.*
net.minecraftforge.client.model.data.ModelData
net.minecraftforge.common.capabilities.*
net.minecraftforge.common.ForgeConfigSpec
net.minecraftforge.common.extensions.IForgeMenuType
net.minecraftforge.event.*
net.minecraftforge.eventbus.api.*
net.minecraftforge.fluids.*
net.minecraftforge.fml.*
net.minecraftforge.items.*
net.minecraftforge.network.*
net.minecraftforge.registries.*
```

其中网络层 `SimpleChannel` / `NetworkRegistry` 需要改成 NeoForge 的 payload registrar，注册、配置、Capability 也可能需要重写。

## 结论

可以移植，但不是短期工作。

建议分阶段：

1. 更新构建系统到 NeoForge 21.1 / ModDevGradle，修掉构建和依赖问题。
2. 批量替换 Forge import，处理网络、注册、Capability。
3. 逐个修 15 个 IE API 缺口，优先 `IIMultiblock`、`FluidTagInput`、多方块容器。
4. 编译通过后测试 6 个多方块结构。
5. 处理 mixin 和 NBT/资源路径差异。

数据、模型、NBT 结构大部分可复用。
