---
title: addOpens()
compat: java.lang.Module#addOpens
---

# addOpens()

```java
public Module addOpens(String pn, Module other)
```

## 描述

`Module` 的 **`addOpens(String, Module)`** 在本模块已经至少对调用方模块开放了某个包时，更新本模块，把这个包开放给指定模块。开放一个包后，目标模块不仅能看到包里的 public 类型和 public 成员，还能通过支持私有访问、绕过或抑制默认语言访问控制的反射 API 访问包里所有类型及其所有成员。

包已经对 `other` 开放时没有效果。只有在本模块是命名模块、并且该包已经至少对调用方模块开放（或者调用方就是本模块）时，才能继续把它开放给别的模块；否则抛 `IllegalCallerException`。

一个典型用途是：消费模块用限定开放把包开放给某个 API 模块，而实际的反射访问被委托给另一个模块时，API 模块的代码可以调用本方法，把消费模块里的这个包再开放给那个模块。对未命名模块调用是空操作。

## 参数

<dl class="api-list">
<dt><code>pn</code></dt>
<dd>包名（完全限定名，例如 <code>java.lang</code>）。不能为 <code>null</code>。</dd>
<dt><code>other</code></dt>
<dd>目标模块，把包开放给它。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `this`，即本模块对象本身（不是副本），便于链式调用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `pn` 为 `null`，或者本模块是命名模块且 `pn` 不是本模块里的包 | `IllegalArgumentException` |
| 本模块是命名模块，且本模块没有把这个包至少开放给调用方模块 | `IllegalCallerException` |
| `other` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Module/ModuleJob051Relations.java#addOpens -->
```java
Module unnamed3 = ModuleJob051Relations.class.getModule();
Module base3 = Object.class.getModule();
System.out.println("未命名模块 addOpens 是空操作并返回自身: "
        + (unnamed3.addOpens("any.pkg", base3) == unnamed3));
// => 未命名模块 addOpens 是空操作并返回自身: true
System.out.println("未命名模块已开放所有包: " + unnamed3.isOpen("any.pkg"));
// => 未命名模块已开放所有包: true
try {
    unnamed3.addOpens(null, base3);
} catch (IllegalArgumentException e) {
    System.out.println("addOpens(null, m): " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => addOpens(null, m): IllegalArgumentException: package is null
}
try {
    unnamed3.addOpens("any.pkg", null);
} catch (NullPointerException e) {
    System.out.println("addOpens(pn, null): " + e.getClass().getSimpleName());
// => addOpens(pn, null): NullPointerException
}
try {
    base3.addOpens("java.lang", unnamed3);
} catch (IllegalCallerException e) {
    System.out.println("非本模块调用 java.base.addOpens: " + e.getClass().getSimpleName());
// => 非本模块调用 java.base.addOpens: IllegalCallerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#addOpens}}

## 参见

- {{Jref java.lang.Module#isOpen-String-Module}} —— 检查包是否已开放给某个模块
- {{Jref java.lang.Module#addExports}} —— 导出包（只允许访问 public 成员）
- [`Module`](../index.md) —— 这个类型的全部成员
