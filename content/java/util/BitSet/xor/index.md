---
title: xor()
compat: java.util.BitSet#xor
---

# xor()

```java
public void xor(java.util.BitSet set)
```

## 描述

`BitSet` 的 **`xor`** 对当前位集和参数位集做逻辑**异或**，并把结果直接写回当前位集（原地修改）。运算后某一位为 `true` 当且仅当它原来在两个位集中**恰好有一个**是 `true`：原本为 `true` 且参数中为 `false`，或原本为 `false` 且参数中为 `true`。

它等价于「对两个集合取对称差」：交集里的位被清除，只在一边出现的位被置上。结果写回当前位集对象本身，引用不变；参数 `set` 不会被修改。和自己异或（`a.xor(a)`）会把所有位清空；如果按位与/或运算，见 {{Jref java.util.BitSet#and}} 和 {{Jref java.util.BitSet#or}}。

## 参数

<dl class="api-list">
<dt><code>set</code></dt>
<dd>用来和当前位集做异或的位集，可以是同一个对象；为 <code>null</code> 时抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `set` 为 `null` | `NullPointerException`（`BitSet` 的方法默认不接受 `null` 参数） |

## 示例

两个位集异或，以及和自己异或、和空位集异或：

<!-- doctest java/util/BitSet/BitSetJob041.java#xor-basic -->
```java
{
BitSet a = of(0, 1, 2, 3);
BitSet b = of(1, 3, 4);
a.xor(b);
System.out.println("{0,1,2,3} xor {1,3,4} -> " + a + "（只在一方出现的位保留）");
// => {0,1,2,3} xor {1,3,4} -> {0, 2, 4}（只在一方出现的位保留）
System.out.println("参数 b 未被修改 -> " + b);
// => 参数 b 未被修改 -> {1, 3, 4}
BitSet self = of(0, 5, 60);
self.xor(self);
System.out.println("和自己 xor -> " + self + "，isEmpty=" + self.isEmpty());
// => 和自己 xor -> {}，isEmpty=true
BitSet unchanged = of(2, 7);
unchanged.xor(new BitSet());
System.out.println("和空 BitSet xor 不变 -> " + unchanged);
// => 和空 BitSet xor 不变 -> {2, 7}
BitSet longer = of(0);
longer.xor(of(0, 1, 100));
System.out.println("{0} xor {0,1,100} -> " + longer);
// => {0} xor {0,1,100} -> {1, 100}
}
```
<!-- /doctest -->

传入 `null`：

<!-- doctest java/util/BitSet/BitSetJob041.java#xor-null -->
```java
{
BitSet bs = of(1, 2);
try {
    bs.xor(null);
} catch (NullPointerException ex) {
    System.out.println("xor(null) -> " + ex.getClass().getName());
// => xor(null) -> java.lang.NullPointerException
}
System.out.println("出错后原 BitSet 不变 -> " + bs);
// => 出错后原 BitSet 不变 -> {1, 2}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#xor}}

## 参见

- {{Jref java.util.BitSet#and}}：逻辑与，只保留两边都置位的位
- {{Jref java.util.BitSet#or}}：逻辑或，合并两边的置位
- {{Jref java.util.BitSet#andNot}}：只清除参数中置位的位
- {{Jref java.util.BitSet#flip}}：逐位取反
- [`BitSet`](../index.md)：这个类型的全部成员
