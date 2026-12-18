---
title: toString()
compat: java.lang.Module#toString
generated: true
---

# toString()

`Module` 的 `toString` 是实例方法，不接收参数，返回 `String`。

```java
public String toString()
```

> 规范原文：Returns the string representation of this module. For a named module, the representation is the string "module", followed by a space, and then the module name. For an unnamed module, the representation is the string "unnamed module", followed by a space, and then an implementation specific string that identifies the unnamed module

## 返回值

The string representation of this module

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Module#toString}}

## 参见

- {{Jref java.lang.Module#addExports}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Module#addOpens}} —— 同类的方法，放在一起看更清楚
- [`Module`](../index.md) —— 这个类型的全部成员