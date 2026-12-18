---
title: boot()
compat: java.lang.ModuleLayer#boot
generated: true
---

# boot()

`ModuleLayer` 的 `boot` 是静态方法，不接收参数，返回 `ModuleLayer`。

```java
public static ModuleLayer boot()
```

> 规范原文：Returns the boot layer. The boot layer contains at least one module, java.base. Its parent is the empty layer

## 返回值

The boot layer

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ModuleLayer#boot}}

## 参见

- {{Jref java.lang.ModuleLayer#configuration}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ModuleLayer#defineModules-Configuration-List-String-ClassLoader}} —— 同类的方法，放在一起看更清楚
- [`ModuleLayer`](../index.md) —— 这个类型的全部成员