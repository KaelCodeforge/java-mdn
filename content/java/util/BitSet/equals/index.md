---
title: equals()
compat: java.util.BitSet#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`BitSet` 的 **`equals`** 比较当前对象与指定对象是否"置位完全相同"。

结果为 `true` 当且仅当参数不为 `null`、是一个 `BitSet` 对象，并且它置为 `true` 的位集合与当前位集完全一致。也就是说，对每个非负 `int` 下标 `k`，都满足 `((BitSet) obj).get(k) == this.get(k)`。**两个位集的当前大小（`size()`）不参与比较**：一个刚刚构造的 `BitSet()` 和一个 `new BitSet(1024)` 只要置位相同就相等。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要比较的对象；为 <code>null</code> 或不是 <code>BitSet</code> 时结果为 <code>false</code>。</dd>
</dl>

## 返回值

如果两个对象置位相同返回 `true`，否则返回 `false`。与 `null` 或非 `BitSet` 对象比较返回 `false`，不会抛异常。

## 示例

容量不同但置位相同、置位不同、与 `null` 及非 `BitSet` 对象比较：

<!-- doctest java/util/BitSet/BitSetJob040.java#equals-basic -->
```java
BitSet eqA = new BitSet();
eqA.set(3);
BitSet eqB = new BitSet(500);
eqB.set(3);
System.out.println("容量不同、置位相同 -> " + eqA.equals(eqB));
// => 容量不同、置位相同 -> true
eqB.set(4);
System.out.println("多置一位 -> " + eqA.equals(eqB));
// => 多置一位 -> false
System.out.println("和 null 比 -> " + eqA.equals(null));
// => 和 null 比 -> false
System.out.println("和非 BitSet 比 -> " + eqA.equals("{3}"));
// => 和非 BitSet 比 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#equals}}

## 参见

- {{Jref java.util.BitSet#hashCode}} —— 配套的哈希值，只由置位决定
- {{Jref java.util.BitSet#size}} —— 大小不参与 `equals` 比较
- [`BitSet`](../index.md) —— 这个类型的全部成员
