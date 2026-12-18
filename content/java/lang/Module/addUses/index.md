---
title: addUses()
compat: java.lang.Module#addUses
---

# addUses()

```java
public Module addUses(Class<?> service)
```

## 描述

`Module` 的 **`addUses(Class<?>)`** 在调用方模块就是本模块时，更新本模块，增加对指定服务类型的服务依赖（相当于在模块声明里加一条 `uses`）。

这个方法是给框架用的：框架代表其他模块调用 `java.util.ServiceLoader`，或者框架从其他代码那里拿到服务类型的引用。对未命名模块或自动模块调用是空操作。本方法**不会**让 `Configuration.resolveAndBind` 重新运行：它只更新运行期的服务依赖记录，不重新解析模块图。在命名模块（非自动模块）上，调用方模块不是本模块时抛 `IllegalCallerException`。

## 参数

<dl class="api-list">
<dt><code>service</code></dt>
<dd>服务类型。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `this`，即本模块对象本身（不是副本），便于链式调用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 本模块是命名模块，且调用方模块不是本模块 | `IllegalCallerException` |
| `service` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Module/ModuleJob051Relations.java#addUses -->
```java
Module unnamed4 = ModuleJob051Relations.class.getModule();
Module base4 = Object.class.getModule();
System.out.println("未命名模块 addUses 是空操作并返回自身: "
        + (unnamed4.addUses(String.class) == unnamed4));
// => 未命名模块 addUses 是空操作并返回自身: true
System.out.println("未命名模块 canUse 恒为 true: " + unnamed4.canUse(String.class));
// => 未命名模块 canUse 恒为 true: true
try {
    unnamed4.addUses(null);
} catch (NullPointerException e) {
    System.out.println("addUses(null): " + e.getClass().getSimpleName());
// => addUses(null): NullPointerException
}
try {
    base4.addUses(String.class);
} catch (IllegalCallerException e) {
    System.out.println("非本模块调用 java.base.addUses: " + e.getClass().getSimpleName());
// => 非本模块调用 java.base.addUses: IllegalCallerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#addUses}}

## 参见

- {{Jref java.lang.Module#canUse}} —— 判断是否依赖某个服务类型
- {{Jref java.lang.Module#addReads}} —— 让模块读取另一个模块
- [`Module`](../index.md) —— 这个类型的全部成员
