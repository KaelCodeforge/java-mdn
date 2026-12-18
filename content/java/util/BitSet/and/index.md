---
title: and()
compat: java.util.BitSet#and
---

# and()

```java
public void and(java.util.BitSet set)
```

## 描述

`BitSet` 的 **`and`** 对当前位集与参数位集做逻辑 **AND**，结果直接写回当前位集。

修改后，当前位集中的某一位为 `true`，当且仅当它**原本就是 `true`** 且参数 `set` 中对应的位**也是 `true`**。参数 `set` 本身不会被修改。结果原地写入当前位集（通常所说的"修改的是 `this`"）。和自己做 `and` 不会改变任何位。

## 参数

<dl class="api-list">
<dt><code>set</code></dt>
<dd>参与逻辑与运算的另一个位集，不会被修改。</dd>
</dl>

## 返回值

没有返回值。

## 示例

两个位集求交集、交集为空，以及与自己做 AND：

<!-- doctest java/util/BitSet/BitSetJob040.java#and-basic -->
```java
BitSet andA = of(0, 1, 2, 3);
andA.and(of(1, 2, 3, 4));
System.out.println("{0,1,2,3} and {1,2,3,4} -> " + andA);
// => {0,1,2,3} and {1,2,3,4} -> {1, 2, 3}
BitSet andDisjoint = of(0, 2);
andDisjoint.and(of(1, 3));
System.out.println("{0,2} and {1,3} -> " + andDisjoint + "，isEmpty=" + andDisjoint.isEmpty());
// => {0,2} and {1,3} -> {}，isEmpty=true
BitSet andSelf = of(0, 5);
andSelf.and(andSelf);
System.out.println("和自己 AND 不变 -> " + andSelf);
// => 和自己 AND 不变 -> {0, 5}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#and}}

## 参见

- {{Jref java.util.BitSet#or}} —— 逻辑或
- {{Jref java.util.BitSet#andNot}} —— 从当前位集中减去另一个位集的置位
- {{Jref java.util.BitSet#xor}} —— 逻辑异或
- [`BitSet`](../index.md) —— 这个类型的全部成员
