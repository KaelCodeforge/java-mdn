---
title: compareTo()
compat: java.lang.Long#compareTo
---

# compareTo()

```java
public int compareTo(Long anotherLong)
```

## 描述

把当前 `Long` 对象与另一个 `Long` 对象按数值做**有符号**比较，是 `Comparable<Long>` 的实现。

`compareTo` 只比较数值，不看对象身份；返回 `0` 时两个对象用 `equals` 也一定相等，这与 `Long` 的 `equals` 和 `hashCode` 约定一致，所以可以直接用于排序和 `TreeMap` / `TreeSet`。

## 参数

<dl class="api-list">
<dt><code>anotherLong</code></dt>
<dd>用来比较的另一个 <code>Long</code> 对象，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `int`：两个对象数值相等时为 `0`；当前对象数值小于参数时小于 `0`；大于参数时大于 `0`。内部按 `compare` 的规则返回 `-1` / `0` / `1`，结果只保证符号，不用依赖具体大小。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `anotherLong` 为 `null` | `NullPointerException` |

## 示例

**正常比较**

<!-- doctest java/lang/Long/LongJob24.java#compareTo-basic -->
```java
Long one = Long.valueOf(1L);
Long two = Long.valueOf(2L);
System.out.println("1.compareTo(2) = " + one.compareTo(two));
// => 1.compareTo(2) = -1
System.out.println("2.compareTo(2) = " + two.compareTo(Long.valueOf(2L)));
// => 2.compareTo(2) = 0
System.out.println("2.compareTo(1) = " + two.compareTo(one));
// => 2.compareTo(1) = 1
System.out.println("MIN.compareTo(MAX) = " + Long.valueOf(Long.MIN_VALUE).compareTo(Long.MAX_VALUE));
// => MIN.compareTo(MAX) = -1
```
<!-- /doctest -->

**参数为 null 抛 NullPointerException**

<!-- doctest java/lang/Long/LongJob24.java#compareTo-null -->
```java
try {
    Long.valueOf(1L).compareTo(null);
} catch (NullPointerException ex) {
    System.out.println("compareTo(null) -> " + ex.getClass().getName());
// => compareTo(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#compareTo}}

## 参见

- {{Jref java.lang.Long#compare}}：静态比较方法
- {{Jref java.lang.Long#equals}}：相等性判断
- [`Long`](../index.md)：这个类型的全部成员
