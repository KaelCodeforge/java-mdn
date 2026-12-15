---
title: hashCode()
compat: java.lang.Character#hashCode
generated: true
---

# hashCode()

`Character` 的 `hashCode` 是实例方法，不接收参数，返回 `int`，共 2 个重载。

```java
public int hashCode()
public static int hashCode(char value)
```

> 规范原文：Returns the standard hash code as defined by the Object#hashCode method. This method is final in order to ensure that the equals and hashCode methods will be consistent in all subclasses

> 其余重载：Returns a hash code for a char value; compatible with Character.hashCode()

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>The char for which to return a hash code</dd>
</dl>

## 返回值

a hash code value for a char value

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Character#hashCode, java.lang.Character#hashCode-char}}

## 参见

- {{Jref java.lang.Character#charCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Character#charValue}} —— 同类的方法，放在一起看更清楚
- [`Character`](../index.md) —— 这个类型的全部成员