---
title: BitSet
compat: java.util.BitSet
---

# BitSet

**`BitSet`** 是按位存放布尔值的可增长位向量：每个位只有 `true` / `false` 两种状态，用非负整数下标访问，比 `boolean[]` 省空间。

## 描述

`BitSet` 实现一个按需增长的位向量。每个组件（component）的值都是 `boolean`，位由非负整数下标索引。单个位可以被检查、设置或清除；一个 `BitSet` 还可以通过逻辑 AND、逻辑 OR 和逻辑异或运算修改另一个 `BitSet` 的内容。

```java
public class BitSet implements Cloneable, java.io.Serializable
```

默认情况下，位集中所有位的初始值都是 `false`。

每个位集都有一个**当前大小**（current size），表示它当前实际用来存放位值的空间有多少位。注意这个大小与实现相关，可能随实现不同而变化。位集的**逻辑长度**（logical length）则由最高的置位下标决定，与实现无关。读到 `size()` 时不要把它当成"有多少个元素"：它可能大于实际需要的位数，而 `length()` 返回的才是最高置位下标加一。

除非另有说明，向 `BitSet` 的任何方法传入 `null` 参数都会导致 `NullPointerException`。

`BitSet` 不是线程安全的；多线程使用时必须由调用方做外部同步。

按用途归类常用成员：

| 场景 | 成员 |
|---|---|
| 构造 | {{Jref java.util.BitSet#BitSet}}、{{Jref java.util.BitSet#BitSet-int}} |
| 读单个位 | {{Jref java.util.BitSet#get-int}}、{{Jref java.util.BitSet#get-int-int}} |
| 写单个位 | {{Jref java.util.BitSet#set-int}}、{{Jref java.util.BitSet#clear-int}}、{{Jref java.util.BitSet#flip-int}} |
| 批量写 | {{Jref java.util.BitSet#set-int-int}}、{{Jref java.util.BitSet#clear-int-int}}、{{Jref java.util.BitSet#flip-int-int}} |
| 集合运算 | {{Jref java.util.BitSet#and}}、{{Jref java.util.BitSet#or}}、{{Jref java.util.BitSet#xor}}、{{Jref java.util.BitSet#andNot}} |
| 统计与查询 | {{Jref java.util.BitSet#cardinality}}、{{Jref java.util.BitSet#isEmpty}}、{{Jref java.util.BitSet#length}}、{{Jref java.util.BitSet#size}}、{{Jref java.util.BitSet#intersects}} |
| 找下一个／上一个位 | {{Jref java.util.BitSet#nextSetBit}}、{{Jref java.util.BitSet#nextClearBit}}、{{Jref java.util.BitSet#previousSetBit}}、{{Jref java.util.BitSet#previousClearBit}} |
| 遍历与转换 | {{Jref java.util.BitSet#stream}}、{{Jref java.util.BitSet#toByteArray}}、{{Jref java.util.BitSet#toLongArray}}、{{Jref java.util.BitSet#toString}}、{{Jref java.util.BitSet#valueOf-long}} |

## 示例

创建一个位集、置位、与其他位集做逻辑运算、翻转位，最后清空：

<!-- doctest java/util/BitSet/BitSetJob040.java#class-overview -->
```java
BitSet overview = new BitSet();
overview.set(1);
overview.set(3);
overview.set(5);
System.out.println("直接构造并置位 -> " + overview + "，cardinality=" + overview.cardinality()
        + "，length=" + overview.length() + "，size=" + overview.size());
// => 直接构造并置位 -> {1, 3, 5}，cardinality=3，length=6，size=64
BitSet other = new BitSet();
other.set(3);
other.set(4);
overview.and(other);
System.out.println("与 {3,4} 做 AND -> " + overview);
// => 与 {3,4} 做 AND -> {3}
overview.flip(0);
System.out.println("再 flip(0) -> " + overview);
// => 再 flip(0) -> {0, 3}
overview.clear();
System.out.println("clear() 后 isEmpty=" + overview.isEmpty());
// => clear() 后 isEmpty=true
```
<!-- /doctest -->

## 成员一览

{{Members java.util.BitSet}}

## 版本兼容性

{{Compat java.util.BitSet}}

{{MemberCompat java.util.BitSet}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [Arrays](../Arrays/index.md) —— 数组工具类，`BitSet` 常与它配合把位结果打印或转换
