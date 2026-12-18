---
title: BitSet(...)
compat: java.util.BitSet#constructors
---

# BitSet(...)

```java
public BitSet()
public BitSet(int numberOfBits)
```

## 描述

`BitSet` 的构造器有两个重载：无参版本创建一个空位集；带 `int` 的版本创建一个初始容量足以显式表示 `0` 到 `numberOfBits - 1` 号位的位集。两种构造器创建出的所有位初始都是 `false`。

- **`BitSet()`**：创建一个新的位集，所有位初始为 `false`。
- **`BitSet(int numberOfBits)`**：创建一个位集，其初始大小足以显式表示下标 `0` 到 `numberOfBits - 1` 的位，所有位初始为 `false`。`numberOfBits` 为 0 是合法的；实际占用的空间按内部存储单位向上取整，因此 `size()` 可能大于传入的值。

## 参数

<dl class="api-list">
<dt><code>numberOfBits</code></dt>
<dd>位集的初始大小，即要显式表示的位数；必须是非负数。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `numberOfBits` 为负数（如 `new BitSet(-1)`） | `NegativeArraySizeException` |

## 示例

无参构造、带容量构造、容量为 0 的边界，以及负数容量抛出的异常：

<!-- doctest java/util/BitSet/BitSetJob040.java#constructors-basic -->
```java
BitSet empty = new BitSet();
System.out.println("new BitSet(): isEmpty=" + empty.isEmpty() + "，size=" + empty.size() + "，get(0)=" + empty.get(0));
// => new BitSet(): isEmpty=true，size=64，get(0)=false
BitSet sized = new BitSet(100);
System.out.println("new BitSet(100): size=" + sized.size() + "，get(99)=" + sized.get(99));
// => new BitSet(100): size=128，get(99)=false
BitSet zero = new BitSet(0);
System.out.println("new BitSet(0): size=" + zero.size() + "，isEmpty=" + zero.isEmpty());
// => new BitSet(0): size=0，isEmpty=true
zero.set(0);
System.out.println("new BitSet(0) 之后 set(0): " + zero);
// => new BitSet(0) 之后 set(0): {0}
try {
    new BitSet(-1);
} catch (NegativeArraySizeException e) {
    System.out.println("new BitSet(-1) 抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => new BitSet(-1) 抛: NegativeArraySizeException，消息 nbits < 0: -1
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#BitSet, java.util.BitSet#BitSet-int}}

## 参见

- {{Jref java.util.BitSet#size}} —— 查看位集当前分配的位数
- {{Jref java.util.BitSet#set-int}} —— 向位集写入位
- [`BitSet`](../index.md) —— 这个类型的全部成员
