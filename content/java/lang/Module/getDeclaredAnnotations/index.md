---
title: getDeclaredAnnotations()
compat: java.lang.Module#getDeclaredAnnotations
generated: true
---

# getDeclaredAnnotations()

`Module` 的 `getDeclaredAnnotations` 是实例方法，不接收参数，返回 `Annotation[]`。

```java
public Annotation[] getDeclaredAnnotations()
```

> 规范原文：This method returns an empty array when invoked on an unnamed module. Note that any annotations returned by this method are declaration annotations

## 返回值

返回 `Annotation[]`。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Module#getDeclaredAnnotations}}

## 参见

- {{Jref java.lang.Module#addExports}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Module#addOpens}} —— 同类的方法，放在一起看更清楚
- [`Module`](../index.md) —— 这个类型的全部成员