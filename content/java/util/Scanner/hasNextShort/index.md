---
title: hasNextShort()
compat: java.util.Scanner#hasNextShort
generated: true
---

# hasNextShort()

`Scanner` 的 `hasNextShort` 是实例方法，不接收参数，返回 `boolean`，共 2 个重载。

```java
public boolean hasNextShort()
public boolean hasNextShort(int radix)
```

> 规范原文：Returns true if the next token in this scanner's input can be interpreted as a short value in the default radix using the #nextShort method. The scanner does not advance past any input

> 其余重载：Returns true if the next token in this scanner's input can be interpreted as a short value in the specified radix using the #nextShort method. The scanner does not advance past any input

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>radix</code></dt>
<dd>the radix used to interpret the token as a short value</dd>
</dl>

## 返回值

- true if and only if this scanner's next token is a valid short value in the default radix
- true if and only if this scanner's next token is a valid short value in the specified radix

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this scanner is closed | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#hasNextShort, java.util.Scanner#hasNextShort-int}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员