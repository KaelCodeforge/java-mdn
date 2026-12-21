---
title: reversed()
compat: java.util.Comparator#reversed
---

# reversed()

```java
public Comparator<T> reversed()
```

## 描述

`Comparator` 的 **`reversed`** 方法返回一个顺序恰好与本比较器相反的新比较器：原来排在前面的元素现在排在后边。原比较器本身不会被修改。在内部，默认实现等价于 `Collections.reverseOrder(this)`。对 `reversed()` 返回的比较器再调用一次 `reversed()`，排序会恢复成原比较器的方向。

## 返回值

返回一个 `Comparator<T>`，它施加的是本比较器顺序的逆序。它是**新的比较器对象**，不是当前对象本身；对同一个比较器多次调用会得到各自的逆序比较器。

## 示例

<!-- doctest java/util/Comparator/ComparatorBasics.java#reversed-basic -->
```java
Comparator<String> byLen = (x, y) -> Integer.compare(x.length(), y.length());
Comparator<String> reversed = byLen.reversed();
System.out.println("原比较器 compare(\"apple\", \"fig\") -> " + byLen.compare("apple", "fig"));
// => 原比较器 compare("apple", "fig") -> 1
System.out.println("reversed compare(\"apple\", \"fig\") -> " + reversed.compare("apple", "fig"));
// => reversed compare("apple", "fig") -> -1
List<String> desc = words("pear", "fig", "banana", "apple");
Collections.sort(desc, reversed);
System.out.println("按长度降序 -> " + desc);
// => 按长度降序 -> [banana, apple, pear, fig]
List<String> back = words("pear", "fig", "banana", "apple");
Collections.sort(back, reversed.reversed());
System.out.println("reversed().reversed() 恢复长度升序 -> " + back);
// => reversed().reversed() 恢复长度升序 -> [fig, pear, apple, banana]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Comparator#reversed}}

## 参见

- {{Jref java.util.Comparator#reverseOrder}} —— 直接按逆自然顺序比较，不需要已有比较器
- {{Jref java.util.Comparator#compare}} —— 本方法把它的结果取反
- [`Comparator`](../index.md) —— 这个类型的全部成员
