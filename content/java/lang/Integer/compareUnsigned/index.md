---
title: compareUnsigned()
compat: java.lang.Integer#compareUnsigned
---

# compareUnsigned()

```java
public static int compareUnsigned(int value, int other)
```

## 描述

把两个 `int` 的 32 位**当无符号数**比较。`-1` 的位模式按无符号解释是 4294967295，比 1 大。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个待比较的 <code>int</code>，按 32 位无符号数解释。</dd>
<dt><code>other</code></dt>
<dd>第二个待比较的 <code>int</code>，按 32 位无符号数解释。</dd>
</dl>

## 返回值

按无符号解释后 `value < other` 为负数、相等为 `0`、`value > other` 为正数。

## 示例

<!-- doctest java/lang/Integer/IntegerArith.java#compare-unsigned -->
```java
System.out.println("有符号比较 -1 < 1：" + Integer.compare(-1, 1));
// => 有符号比较 -1 < 1：-1
System.out.println("无符号比较把 -1 当 4294967295 > 1：" + Integer.compareUnsigned(-1, 1));
// => 无符号比较把 -1 当 4294967295 > 1：1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#compareUnsigned}}
