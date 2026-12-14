---
title: variant()
compat: java.util.UUID#variant
generated: true
---

# variant()

`UUID` 的 `variant` 是实例方法，不接收参数，返回 `int`。

```java
public int variant()
```

> 规范原文：The variant number associated with this UUID. The variant number describes the layout of the UUID. The variant number has the following meaning: &lt;ul&gt; &lt;li&gt;0 Reserved for NCS backward compatibility &lt;li&gt;2 &lt;a href="http://www.ietf.org/rfc/rfc4122.txt"&gt;IETF RFC 4122&lt;/a&gt; (Leach-Salz), used by this class &lt;li&gt;6 Reserved, Microsoft Corporation backward compatibility &lt…

## 返回值

The variant number of this UUID

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.UUID#variant}}

## 参见

- {{Jref java.util.UUID#clockSequence}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.UUID#compareTo}} —— 同类的方法，放在一起看更清楚
- [`UUID`](../index.md) —— 这个类型的全部成员