---
title: getField()
compat: java.lang.Class#getField
generated: true
---

# getField()

`Class` 的 `getField` 是实例方法，接收 1 个参数，返回 `Field`。

```java
public Field getField(String name)
```

> 规范原文：Returns a Field object that reflects the specified public member field of the class or interface represented by this Class object. The name parameter is a String specifying the simple name of the desired field. The field to be reflected is determined by the algorithm that follows. Let C be the class or interface represented by this object: &lt;OL&gt; &lt;LI&gt; If C declares a public field with th…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>the field name</dd>
</dl>

## 返回值

the Field object of this class specified by name

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if a field with the specified name is not found | `NoSuchFieldException` |
| if name is null | `NullPointerException` |
| If a security manager, s, is present and the caller's class loader is… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#getField}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员