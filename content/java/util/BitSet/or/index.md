---
title: or()
compat: java.util.BitSet#or
---

# or()

```java
public void or(java.util.BitSet set)
```

## 描述

`BitSet` 的 **`or`** 对当前位集与参数位集做逻辑 **OR**，结果直接写回当前位集。

修改后，当前位集中的某一位为 `true`，当且仅当它**原本就是 `true`**，或者参数 `set` 中对应的位是 `true`。结果原地写入当前位集。参数 `set` 不会被修改。和自己做 `or` 不会改变任何位。

## 参数

<dl class="api-list">
<dt><code>set</code></dt>
<dd>参与逻辑或运算的另一个位集，不会被修改。</dd>
</dl>

## 返回值

没有返回值。

## 示例

两个位集求并集、与空位集求并，以及和自己 OR：

<!-- doctest java/util/BitSet/BitSetJob040.java#or-basic -->
```java
BitSet orA = of(0, 2);
orA.or(of(1, 2));
System.out.println("{0,2} or {1,2} -> " + orA);
// => {0,2} or {1,2} -> {0, 1, 2}
BitSet orEmpty = of(3);
orEmpty.or(new BitSet());
System.out.println("{3} or 空 -> " + orEmpty);
// => {3} or 空 -> {3}
BitSet orSelf = of(0, 7);
orSelf.or(orSelf);
System.out.println("和自己 OR 不变 -> " + orSelf);
// => 和自己 OR 不变 -> {0, 7}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#or}}

## 参见

- {{Jref java.util.BitSet#and}} —— 逻辑与
- {{Jref java.util.BitSet#xor}} —— 逻辑异或
- {{Jref java.util.BitSet#andNot}} —— 逻辑与非
- [`BitSet`](../index.md) —— 这个类型的全部成员
