---
title: reverseOrder()
compat: java.util.Comparator#reverseOrder
---

# reverseOrder()

```java
public static Comparator<T> reverseOrder()
```

## 描述

`Comparator` 的 **`reverseOrder`** 方法返回一个施加「自然顺序的逆序」的比较器：本来最大的元素排在最前面。它是 {{Jref java.util.Comparator#naturalOrder}} 的镜像，不需要先拿到自然顺序比较器再调 `reversed()`。

## 返回值

返回 `Comparator<T>`，对 `Comparable` 对象施加自然顺序的逆序。返回的比较器是**可序列化**的，并在比较 `null` 时抛出 `NullPointerException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 比较时有一个元素为 `null` | `NullPointerException` |
| 元素类型之间无法互相比较 | `ClassCastException` |

## 示例

<!-- doctest java/util/Comparator/ComparatorBasics.java#reverseOrder-basic -->
```java
Comparator<String> reverseOrder = Comparator.reverseOrder();
List<String> n2 = words("pear", "fig", "banana", "apple");
Collections.sort(n2, reverseOrder);
System.out.println("逆自然顺序 -> " + n2);
// => 逆自然顺序 -> [pear, fig, banana, apple]
System.out.println("compare(\"apple\", \"fig\") -> " + reverseOrder.compare("apple", "fig"));
// => compare("apple", "fig") -> 5
try {
    reverseOrder.compare(null, "a");
} catch (NullPointerException e) {
    System.out.println("比较 null -> " + e.getClass().getSimpleName());
// => 比较 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Comparator#reverseOrder}}

## 参见

- {{Jref java.util.Comparator#naturalOrder}} —— 正序的自然顺序比较器
- {{Jref java.util.Comparator#reversed}} —— 把任意比较器的顺序取反
- [`Comparator`](../index.md) —— 这个类型的全部成员
