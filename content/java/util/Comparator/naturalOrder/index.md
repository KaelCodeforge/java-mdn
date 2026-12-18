---
title: naturalOrder()
compat: java.util.Comparator#naturalOrder
---

# naturalOrder()

```java
public static Comparator<T> naturalOrder()
```

## 描述

`Comparator` 的 **`naturalOrder`** 方法返回一个按元素自身 `Comparable` 实现排定的自然顺序做比较的比较器，等价于直接调用元素的 `compareTo`。当排序对象本身已经「可比」、又需要一个 `Comparator` 对象传给别人（例如 `List.sort`、`TreeSet` 构造器）时用它。

## 返回值

返回 `Comparator<T>`，对 `Comparable` 对象施加自然顺序。返回的比较器是**可序列化**的，并在比较 `null` 时抛出 `NullPointerException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 比较时有一个元素为 `null` | `NullPointerException` |
| 元素类型之间无法互相比较 | `ClassCastException` |

## 示例

<!-- doctest java/util/Comparator/ComparatorBasics.java#naturalOrder-basic -->
```java
Comparator<String> naturalOrder = Comparator.naturalOrder();
List<String> n1 = words("pear", "fig", "banana", "apple");
Collections.sort(n1, naturalOrder);
System.out.println("自然顺序 -> " + n1);
// => 自然顺序 -> [apple, banana, fig, pear]
System.out.println("compare(\"apple\", \"fig\") -> " + naturalOrder.compare("apple", "fig"));
// => compare("apple", "fig") -> -5
try {
    naturalOrder.compare(null, "a");
} catch (NullPointerException e) {
    System.out.println("比较 null -> " + e.getClass().getSimpleName());
// => 比较 null -> NullPointerException
}
Comparator rawNatural = Comparator.naturalOrder();
try {
    rawNatural.compare("a", Integer.valueOf(1));
} catch (ClassCastException e) {
    System.out.println("元素类型不可互相比较 -> " + e.getClass().getSimpleName());
// => 元素类型不可互相比较 -> ClassCastException
}
```
<!-- /doctest -->

需要允许 `null` 时，见 {{Jref java.util.Comparator#nullsFirst}} 或 {{Jref java.util.Comparator#nullsLast}}。

## 版本兼容性

{{Compat java.util.Comparator#naturalOrder}}

## 参见

- {{Jref java.util.Comparator#reverseOrder}} —— 自然顺序的逆序
- {{Jref java.util.Comparator#comparing-FunctionsuperT-extendsU}} —— 自定义排序键的比较器
- [`Comparator`](../index.md) —— 这个类型的全部成员
