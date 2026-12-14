---
title: valueOf()
compat: java.lang.Enum#valueOf
generated: true
---

# valueOf()

`Enum` 的 `valueOf` 是静态方法，接收 2 个参数，返回 `T`。

```java
public static T valueOf(Class<T>, String)
```

> 规范原文：Returns the enum constant of the specified enum type with the specified name. The name must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) Note that for a particular enum type T, the implicitly declared public static T valueOf(String) method on that enum may be used instead of this method to map from a name to the co…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>The enum type whose constant is to be returned</dd>
<dt><code>enumType</code></dt>
<dd>the Class object of the enum type from which to return a constant</dd>
<dt><code>name</code></dt>
<dd>the name of the constant to return</dd>
</dl>

## 返回值

the enum constant of the specified enum type with the specified name

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified enum type has no constant with the specified name, or… | `IllegalArgumentException` |
| if enumType or name is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Enum#valueOf}}

## 参见

- {{Jref java.lang.Enum#compareTo}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Enum#equals}} —— 同类的方法，放在一起看更清楚
- [`Enum`](../index.md) —— 这个类型的全部成员