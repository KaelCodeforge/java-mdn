---
title: stream()
compat: java.util.BitSet#stream
---

# stream()

```java
public IntStream stream()
```

## 描述

`BitSet` 的 **`stream`** 返回一个由所有处于置位状态（`true`）的位的下标组成的 `IntStream`。

下标按从小到大的顺序返回；流的元素个数等于置位数量，也就是 `cardinality()` 的返回值。在执行终结型流操作期间，位集必须保持不变，否则终结操作的结果是未定义的。

## 返回值

返回一个 `IntStream`，元素为置位下标（从小到大）；位集为空时流为空。

## 示例

把置位下标收集到数组、求个数、求和，以及空位集的空流：

<!-- doctest java/util/BitSet/BitSetJob040.java#stream-basic -->
```java
BitSet st = of(0, 2, 5);
System.out.println("{0,2,5} stream().toArray() -> " + Arrays.toString(st.stream().toArray()));
// => {0,2,5} stream().toArray() -> [0, 2, 5]
System.out.println("stream().count() -> " + st.stream().count() + "，cardinality() -> " + st.cardinality());
// => stream().count() -> 3，cardinality() -> 3
System.out.println("stream().sum() -> " + st.stream().sum());
// => stream().sum() -> 7
System.out.println("空 BitSet stream().count() -> " + new BitSet().stream().count());
// => 空 BitSet stream().count() -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#stream}}

## 参见

- {{Jref java.util.BitSet#cardinality}} —— 置位个数
- {{Jref java.util.BitSet#nextSetBit}} —— 用传统循环遍历置位下标
- {{Jref java.util.BitSet#toLongArray}} —— 转换成数组形式
- [`BitSet`](../index.md) —— 这个类型的全部成员
