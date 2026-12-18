---
title: Controller
compat: java.lang.ModuleLayer#Controller
---

# Controller

`ModuleLayer` 的嵌套类 **`Controller`** 用来控制某个模块层里的模块：`ModuleLayer` 的静态建层方法（{{Jref java.lang.ModuleLayer#defineModules-Configuration-List-String-ClassLoader}}、{{Jref java.lang.ModuleLayer#defineModulesWithOneLoader-Configuration-List-ClassLoader}}、{{Jref java.lang.ModuleLayer#defineModulesWithManyLoaders-Configuration-List-ClassLoader}}）在创建层时返回一个 `Controller`，通过它可以在层建好之后调整本层模块的读取、导出与开放关系。

## 语法

```java
public static final class Controller
```

## 描述

`Controller` 持有一个它所控制的模块层（`layer()` 返回该层）。它的方法都返回 `this`，因此可以链式调用：

| 方法 | 作用 |
|---|---|
| `layer()` | 返回被控制的 `ModuleLayer` |
| `addReads(Module source, Module target)` | 让层内的 `source` 模块读取 `target`；已经读取时为空操作 |
| `addExports(Module source, String pn, Module target)` | 把 `source` 模块里的包 `pn` 导出给 `target` |
| `addOpens(Module source, String pn, Module target)` | 把 `source` 模块里的包 `pn` 开放给 `target` |

`source` 必须是这个层里的模块，否则 `addReads`、`addExports`、`addOpens` 抛 `IllegalArgumentException`；`addExports` 和 `addOpens` 在包不在 `source` 模块里时也抛 `IllegalArgumentException`。`addReads` 添加的是弱读取边，不会阻止 `target` 被垃圾回收。与其他方法一样，传入 `null` 参数会抛 `NullPointerException`。

**安全提醒**：`Controller` 对象绝不应该交给不受信任的代码，否则对方可以随意修改层的可读性与导出关系。

## 示例

**静态工厂返回 Controller**

<!-- doctest java/lang/ModuleLayer/ModuleLayerTour.java#Controller-basic -->
```java
Configuration controllerCf = ModuleLayer.boot().configuration()
        .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
ModuleLayer.Controller controller = ModuleLayer.defineModulesWithOneLoader(
        controllerCf, List.of(ModuleLayer.boot()), ClassLoader.getSystemClassLoader());
ModuleLayer controlledLayer = controller.layer();
Module jcmd = controlledLayer.findModule("jdk.jcmd").get();
Module logging = ModuleLayer.boot().findModule("java.logging").get();
System.out.println("controller.layer() 含 jdk.jcmd: " + controlledLayer.findModule("jdk.jcmd").isPresent());
// => controller.layer() 含 jdk.jcmd: true
System.out.println("jdk.jcmd 读 java.logging（前）: " + jcmd.canRead(logging));
// => jdk.jcmd 读 java.logging（前）: false
```
<!-- /doctest -->

**addReads / addExports / addOpens**

<!-- doctest java/lang/ModuleLayer/ModuleLayerTour.java#Controller-addReads-addExports-addOpens -->
```java
Configuration controllerCf2 = ModuleLayer.boot().configuration()
        .resolve(ModuleFinder.of(), ModuleFinder.ofSystem(), Set.of("jdk.jcmd"));
ModuleLayer.Controller controller2 = ModuleLayer.defineModulesWithOneLoader(
        controllerCf2, List.of(ModuleLayer.boot()), ClassLoader.getSystemClassLoader());
Module jcmd2 = controller2.layer().findModule("jdk.jcmd").get();
Module logging2 = ModuleLayer.boot().findModule("java.logging").get();
System.out.println("addReads 返回 controller 自身: " + (controller2.addReads(jcmd2, logging2) == controller2));
// => addReads 返回 controller 自身: true
System.out.println("jdk.jcmd 读 java.logging（后）: " + jcmd2.canRead(logging2));
// => jdk.jcmd 读 java.logging（后）: true
System.out.println("sun.tools.common 已导出（前）: " + jcmd2.isExported("sun.tools.common"));
// => sun.tools.common 已导出（前）: false
controller2.addExports(jcmd2, "sun.tools.common", logging2);
System.out.println("导出给 java.logging（后）: " + jcmd2.isExported("sun.tools.common", logging2));
// => 导出给 java.logging（后）: true
System.out.println("开放给 java.logging（前）: " + jcmd2.isOpen("sun.tools.common", logging2));
// => 开放给 java.logging（前）: false
controller2.addOpens(jcmd2, "sun.tools.common", logging2);
System.out.println("开放给 java.logging（后）: " + jcmd2.isOpen("sun.tools.common", logging2));
// => 开放给 java.logging（后）: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ModuleLayer#Controller}}

## 参见

- {{Jref java.lang.ModuleLayer#defineModules-Configuration-List-String-ClassLoader}} —— 返回 Controller 的静态方法
- {{Jref java.lang.ModuleLayer#defineModulesWithOneLoader-Configuration-List-ClassLoader}} —— 单加载器版本
- {{Jref java.lang.ModuleLayer#defineModulesWithManyLoaders-Configuration-List-ClassLoader}} —— 每模块一个加载器版本
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员
