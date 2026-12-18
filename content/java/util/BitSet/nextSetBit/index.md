---
title: nextSetBit()
compat: java.util.BitSet#nextSetBit
---

# nextSetBit()

```java
public int nextSetBit(int fromIndex)
```

## 描述

`BitSet` 的 **`nextSetBit`** 返回从指定下标开始（包含该下标）向后遇到的第一个**为 `true`** 的位的下标；不存在这样的位时返回 `-1`。

要遍历位集中所有为 `true` 的位，可以按下面的循环写：

```java
for (int i = bs.nextSetBit(0); i >= 0; i = bs.nextSetBit(i + 1)) {
    // operate on index i here
    if (i == Integer.MAX_VALUE) {
        break; // or (i + 1) would overflow
    }
}
```

循环里判断 `i == Integer.MAX_VALUE` 是为了防止 `i + 1` 溢出成负数。

## 参数

<dl class="api-list">
<dt><code>fromIndex</code></dt>
<dd>开始检查的下标（包含），不能为负。</dd>
</dl>

## 返回值

返回大于等于 `fromIndex` 的第一个 `true` 位的下标（`int`）；如果从 `fromIndex` 起后面没有任何置位（包括空位集），返回 `-1`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `fromIndex` 小于 0 | `IndexOutOfBoundsException` |

## 示例

**从不同起点查找，以及找不到时返回 -1**

<!-- doctest java/util/BitSet/BitSetJob040.java#nextSetBit-basic -->
```java
BitSet ns = of(0, 1, 2, 5);
System.out.println("{0,1,2,5} nextSetBit(0) -> " + ns.nextSetBit(0));
// => {0,1,2,5} nextSetBit(0) -> 0
System.out.println("nextSetBit(1) -> " + ns.nextSetBit(1));
// => nextSetBit(1) -> 1
System.out.println("nextSetBit(3) -> " + ns.nextSetBit(3));
// => nextSetBit(3) -> 5
System.out.println("nextSetBit(6) -> " + ns.nextSetBit(6));
// => nextSetBit(6) -> -1
System.out.println("空 BitSet nextSetBit(0) -> " + new BitSet().nextSetBit(0));
// => 空 BitSet nextSetBit(0) -> -1
try {
    ns.nextSetBit(-1);
} catch (IndexOutOfBoundsException e) {
    System.out.println("nextSetBit(-1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => nextSetBit(-1) 抛: IndexOutOfBoundsException，消息 fromIndex < 0: -1
}
```
<!-- /doctest -->

**用标准循环遍历置位下标**

<!-- doctest java/util/BitSet/BitSetJob040.java#nextSetBit-iterate -->
```java
BitSet iter = of(1, 4, 9);
StringBuilder visited = new StringBuilder();
for (int i = iter.nextSetBit(0); i >= 0; i = iter.nextSetBit(i + 1)) {
    if (visited.length() > 0) {
        visited.append(", ");
    }
    visited.append(i);
}
System.out.println("遍历置位下标 -> " + visited);
// => 遍历置位下标 -> 1, 4, 9
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#nextSetBit}}

## 参见

- {{Jref java.util.BitSet#nextClearBit}} —— 找下一个为 `false` 的位
- {{Jref java.util.BitSet#previousSetBit}} —— 向后找上一个为 `true` 的位
- {{Jref java.util.BitSet#stream}} —— 以流的方式遍历置位下标
- [`BitSet`](../index.md) —— 这个类型的全部成员
