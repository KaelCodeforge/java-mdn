---
title: UUID(...)
compat: java.util.UUID#UUID
---

# UUID(...)

```java
public UUID(long mostSignificantBits, long leastSignificantBits)
```

## 描述

使用指定的数据构造一个新的 `UUID`。`mostSignificantBits` 用作 UUID 的最高有效 64 位，`leastSignificantBits` 成为最低有效 64 位。

构造器只是把两个 `long` 原样保存为 128 位的两半，**不会**校验或改写版本位、变体位：传进去什么位，`version()`、`variant()` 就按这些位算出来什么值。需要规范的默认值或从标准字符串创建时，改用对应的静态工厂。

## 参数

<dl class="api-list">
<dt><code>mostSignificantBits</code></dt>
<dd>这个 UUID 的最高有效 64 位，决定 <code>time_low</code>、<code>time_mid</code>、<code>version</code>、<code>time_hi</code> 等字段。</dd>
<dt><code>leastSignificantBits</code></dt>
<dd>这个 UUID 的最低有效 64 位，决定 <code>variant</code>、<code>clock_seq</code>、<code>node</code> 字段。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/UUID/UuidJob063.java#UUID-constructor -->
```java
UUID constructed = new UUID(0x123e4567e89b12d3L, 0xa456426614174000L);
System.out.println("toString -> " + constructed);
// => toString -> 123e4567-e89b-12d3-a456-426614174000
System.out.println("等于 fromString 解析结果 -> " + constructed.equals(UUID.fromString("123e4567-e89b-12d3-a456-426614174000")));
// => 等于 fromString 解析结果 -> true
System.out.println("version -> " + constructed.version() + "，variant -> " + constructed.variant());
// => version -> 1，variant -> 2
System.out.println("全零 -> " + new UUID(0L, 0L));
// => 全零 -> 00000000-0000-0000-0000-000000000000
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.UUID#UUID}}

## 参见

- {{Jref java.util.UUID#fromString}} —— 从标准字符串创建
- {{Jref java.util.UUID#getMostSignificantBits}} / {{Jref java.util.UUID#getLeastSignificantBits}} —— 取回构造时传入的两个 long
- [`UUID`](../index.md) —— 这个类的全部成员
