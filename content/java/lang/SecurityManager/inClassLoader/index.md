---
title: inClassLoader()
compat: java.lang.SecurityManager#inClassLoader
---

# inClassLoader()

```java
protected boolean inClassLoader()
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager.inClassLoader` 判断执行栈上是否存在来自由类加载器加载的类的方法，更准确地说，是判断 `currentClassLoader()` 是否返回非 `null` 值。实现就是 `return currentClassLoader() != null;`。

由于 `currentClassLoader()` 只认非系统类加载器（既不是系统类加载器，也不是它的祖先），所以当调用链上全部是由系统类加载器加载的类时，这里返回 `false`。

## 返回值

返回 `boolean`：如果调用 `currentClassLoader()` 得到非 `null` 的返回值，返回 `true`；否则（包括所有方法都来自系统类加载器或其祖先、被特权调用者截断、或已拥有全部权限的情况）返回 `false`。

## 示例

**只有系统类加载器时返回 `false`，与 `currentClassLoader()` 返回 `null` 一致**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#inClassLoader -->
```java
Probe pInLoader = new Probe();
System.out.println("inClassLoader(): " + pInLoader.probeInClassLoader() + "，currentClassLoader(): " + pInLoader.probeCurrentClassLoader());
// => inClassLoader(): false，currentClassLoader(): null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#inClassLoader}}

## 参见

- {{Jref java.lang.SecurityManager#currentClassLoader}}：这个方法的直接依据
- {{Jref java.lang.SecurityManager#classLoaderDepth}}：返回非系统类加载器类的栈深度
- {{Jref java.lang.SecurityManager#currentLoadedClass}}：返回非系统类加载器加载的类
- [`SecurityManager`](../index.md)：这个类型的全部成员
