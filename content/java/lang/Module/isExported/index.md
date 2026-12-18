---
title: isExported()
compat: java.lang.Module#isExported
---

# isExported()

```java
public boolean isExported(String pn)
public boolean isExported(String pn, Module other)
```

## 描述

`Module` 的 **`isExported`** 判断本模块是否导出指定包，有两个重载：单参数版本检查是否**无条件**导出，双参数版本检查是否至少导出给指定模块。

- `isExported(String pn)`：本模块无条件导出该包时返回 `true`。在未命名模块上调用总是返回 `true`。无条件开放的包在运行期被视为无条件导出，所以对这样的包也返回 `true`。
- `isExported(String pn, Module other)`：本模块至少把该包导出给 `other` 时返回 `true`。如果测试的是本模块里的包是否导出给自身，返回 `true`。在未命名模块上调用总是返回 `true`。对 `other` 开放的包在运行期被视为导出给 `other`，所以也返回 `true`。

两个重载都**不检查**给定模块是否读取本模块。

## 参数

<dl class="api-list">
<dt><code>pn</code></dt>
<dd>包名（完全限定名，例如 <code>java.lang</code>）。不能为 <code>null</code>。</dd>
<dt><code>other</code></dt>
<dd>目标模块，双参数重载使用。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：

- 单参数重载：本模块无条件导出 `pn` 时返回 `true`，否则返回 `false`。
- 双参数重载：本模块把 `pn` 至少导出给 `other` 时返回 `true`，否则返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `pn` 为 `null`；双参数重载里 `other` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Module/ModuleJob051Queries.java#isExported -->
```java
Module unnamed14 = ModuleJob051Queries.class.getModule();
Module base14 = Object.class.getModule();
System.out.println("java.base 无条件导出 java.lang: " + base14.isExported("java.lang"));
// => java.base 无条件导出 java.lang: true
System.out.println("java.base 无条件导出 sun.misc: " + base14.isExported("sun.misc"));
// => java.base 无条件导出 sun.misc: false
System.out.println("java.base 把 java.lang 导出给未命名模块: " + base14.isExported("java.lang", unnamed14));
// => java.base 把 java.lang 导出给未命名模块: true
System.out.println("java.base 把 java.lang 导出给自己: " + base14.isExported("java.lang", base14));
// => java.base 把 java.lang 导出给自己: true
System.out.println("java.base 导出不存在的包: " + base14.isExported("no.such"));
// => java.base 导出不存在的包: false
System.out.println("未命名模块的 isExported 恒为 true: " + unnamed14.isExported("no.such"));
// => 未命名模块的 isExported 恒为 true: true
try {
    base14.isExported(null);
} catch (NullPointerException e) {
    System.out.println("isExported(null): " + e.getClass().getSimpleName());
// => isExported(null): NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#isExported-String, java.lang.Module#isExported-String-Module}}

## 参见

- {{Jref java.lang.Module#addExports}} —— 在运行期把包导出给另一个模块
- {{Jref java.lang.Module#isOpen-String}} —— 查询包是否开放
- {{Jref java.lang.Module#getDescriptor}} —— 模块声明里的静态导出信息
- [`Module`](../index.md) —— 这个类型的全部成员
