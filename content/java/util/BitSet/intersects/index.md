---
title: intersects()
compat: java.util.BitSet#intersects
---

# intersects()

```java
public boolean intersects(java.util.BitSet set)
```

## 描述

`BitSet` 的 **`intersects`** 判断两个位集是否存在至少一个**同时置位**的位。

如果参数 `set` 中存在某个位为 `true`，且当前位集中同一个位也为 `true`，返回 `true`；否则返回 `false`。空位集与任何位集都不相交。当前位集和参数位集都不会被修改。

## 参数

<dl class="api-list">
<dt><code>set</code></dt>
<dd>要判断是否相交的另一个位集。</dd>
</dl>

## 返回值

存在公共置位时返回 `true`，否则返回 `false`（`boolean` 类型）。

## 示例

有公共位、没有公共位、空位集以及与自己求交：

<!-- doctest java/util/BitSet/BitSetJob040.java#intersects-basic -->
```java
System.out.println("{0,2} 与 {1,2} 相交 -> " + of(0, 2).intersects(of(1, 2)));
// => {0,2} 与 {1,2} 相交 -> true
System.out.println("{0,2} 与 {1,3} 相交 -> " + of(0, 2).intersects(of(1, 3)));
// => {0,2} 与 {1,3} 相交 -> false
System.out.println("空 BitSet 与任何集合相交 -> " + new BitSet().intersects(of(0)));
// => 空 BitSet 与任何集合相交 -> false
System.out.println("和自己相交 -> " + of(7).intersects(of(7)));
// => 和自己相交 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#intersects}}

## 参见

- {{Jref java.util.BitSet#and}} —— 求交集并写回结果
- {{Jref java.util.BitSet#isEmpty}} —— 判断是否一个置位都没有
- [`BitSet`](../index.md) —— 这个类型的全部成员
