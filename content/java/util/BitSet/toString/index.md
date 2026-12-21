---
title: toString()
compat: java.util.BitSet#toString
---

# toString()

```java
public String toString()
```

## 描述

`BitSet` 的 **`toString`** 返回这个位集的字符串形式：把所有置为 `true` 的下标按从小到大的顺序列出来，用英文逗号和空格 `", "` 分隔，首尾各加一个花括号，形如集合的数学写法 `{2, 4, 10}`。

没有置位的位集得到 `"{}"`。`BitSet` 并没有把位本身画成 0/1 串，要看某一位的值用 {{Jref java.util.BitSet#get}}。

## 返回值

返回表示置位下标的字符串（`String`），格式为 `{i1, i2, ...}`，下标升序排列；没有任何置位时返回 `"{}"`。每次调用都会生成新字符串，不返回缓存对象。

## 示例

空位集、逐步置位以及高位下标：

<!-- doctest java/util/BitSet/BitSetJob041.java#toString-basic -->
```java
{
BitSet drPepper = new BitSet();
System.out.println("空 BitSet toString() -> " + drPepper.toString());
// => 空 BitSet toString() -> {}
drPepper.set(2);
System.out.println("set(2) 后 -> " + drPepper.toString());
// => set(2) 后 -> {2}
drPepper.set(4);
drPepper.set(10);
System.out.println("再 set(4)、set(10) -> " + drPepper.toString());
// => 再 set(4)、set(10) -> {2, 4, 10}
BitSet high = of(0, 1, 63, 64);
System.out.println("{0,1,63,64} -> " + high);
// => {0,1,63,64} -> {0, 1, 63, 64}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.BitSet#toString}}

## 参见

- {{Jref java.util.BitSet#stream}}：以流的形式给出所有置位下标
- {{Jref java.util.BitSet#cardinality}}：置位的个数
- {{Jref java.util.BitSet#get}}：查询单个下标是 `true` 还是 `false`
- [`BitSet`](../index.md)：这个类型的全部成员
