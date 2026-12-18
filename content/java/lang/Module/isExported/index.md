---
title: isExported()
compat: java.lang.Module#isExported
generated: true
---

# isExported()

`Module` 的 `isExported` 是实例方法，返回 `boolean`，共 2 个重载。

```java
public boolean isExported(String pn)
public boolean isExported(String pn, Module other)
```

> 规范原文：Returns true if this module exports the given package unconditionally. This method always returns true when invoked on an unnamed module. A package that is opened unconditionally is considered exported unconditionally at run-time and so this method returns true if the package is opened unconditionally. This method does not check if the given module reads this module

> 其余重载：Returns true if this module exports the given package to at least the given module. This method returns true if invoked to test if a package in this module is exported to itself. It always returns true when invoked on an unnamed module. A package that is open to the given module is considered export…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>pn</code></dt>
<dd>The package name</dd>
<dt><code>other</code></dt>
<dd>The other module</dd>
</dl>

## 返回值

- true if this module exports the package unconditionally
- true if this module exports the package to at least the given module

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Module#isExported-String, java.lang.Module#isExported-String-Module}}

## 参见

- {{Jref java.lang.Module#addExports}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Module#addOpens}} —— 同类的方法，放在一起看更清楚
- [`Module`](../index.md) —— 这个类型的全部成员