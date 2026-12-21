---
title: addExports()
compat: java.lang.Module#addExports
---

# addExports()

```java
public Module addExports(String pn, Module other)
```

## 描述

`Module` 的 **`addExports(String, Module)`** 在调用方模块就是本模块时，更新本模块，把指定包导出给指定模块；包已经导出（或已开放）给该模块时没有效果。

这是运行期调整导出关系的反射 API，通常由框架或模块层控制器使用。只有本模块自己（调用方代码所在模块等于 `this`）才能修改命名模块的导出关系；调用方不是本模块时抛 `IllegalCallerException`。对未命名模块调用是空操作：未命名模块本来就导出所有包。包已经无条件导出、已经导出给 `other`、或已经对 `other` 开放时，方法直接返回，不改变状态。

## 参数

<dl class="api-list">
<dt><code>pn</code></dt>
<dd>包名（完全限定名，例如 <code>java.lang</code>）。不能为 <code>null</code>。</dd>
<dt><code>other</code></dt>
<dd>目标模块，把包导出给它。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `this`，即本模块对象本身（不是副本），便于链式调用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `pn` 为 `null`，或者本模块是命名模块且 `pn` 不是本模块里的包 | `IllegalArgumentException` |
| 本模块是命名模块，且调用方模块不是本模块 | `IllegalCallerException` |
| `other` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Module/ModuleJob051Relations.java#addExports -->
```java
Module unnamed2 = ModuleJob051Relations.class.getModule();
Module base2 = Object.class.getModule();
System.out.println("未命名模块 addExports 是空操作并返回自身: "
        + (unnamed2.addExports("any.pkg", base2) == unnamed2));
// => 未命名模块 addExports 是空操作并返回自身: true
System.out.println("未命名模块已导出所有包: " + unnamed2.isExported("any.pkg"));
// => 未命名模块已导出所有包: true
try {
    unnamed2.addExports(null, base2);
} catch (IllegalArgumentException e) {
    System.out.println("addExports(null, m): " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => addExports(null, m): IllegalArgumentException: package is null
}
try {
    unnamed2.addExports("any.pkg", null);
} catch (NullPointerException e) {
    System.out.println("addExports(pn, null): " + e.getClass().getSimpleName());
// => addExports(pn, null): NullPointerException
}
try {
    base2.addExports("java.lang", unnamed2);
} catch (IllegalCallerException e) {
    System.out.println("非本模块调用 java.base.addExports: " + e.getClass().getSimpleName());
// => 非本模块调用 java.base.addExports: IllegalCallerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#addExports}}

## 参见

- {{Jref java.lang.Module#isExported-String-Module}} —— 检查是否已导出给某个模块
- {{Jref java.lang.Module#addOpens}} —— 开放包以允许深度反射
- {{Jref java.lang.Module#addReads}} —— 让模块读取另一个模块
- [`Module`](../index.md) —— 这个类型的全部成员
