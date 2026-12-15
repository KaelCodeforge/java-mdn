---
title: getDeclaredField()
compat: java.lang.Class#getDeclaredField
generated: true
---

# getDeclaredField()

`Class` 的 `getDeclaredField` 是实例方法，接收 1 个参数，返回 `Field`。

```java
public Field getDeclaredField(String name)
```

> 规范原文：Returns a Field object that reflects the specified declared field of the class or interface represented by this Class object. The name parameter is a String that specifies the simple name of the desired field. If this Class object represents an array type, then this method does not find the length field of the array type

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>the name of the field</dd>
</dl>

## 返回值

the Field object for the specified field in this class

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a field with the specified name is not found | `NoSuchFieldException` |
| if name is null | `NullPointerException` |
| If a security manager, s, is present and any of the following conditio… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getDeclaredField}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员