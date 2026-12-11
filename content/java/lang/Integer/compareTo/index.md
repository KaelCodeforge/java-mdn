---
title: compareTo()
compat: java.lang.Integer#compareTo
---

# compareTo()

实现 `Comparable<Integer>`：按数值比较两个 `Integer` 对象。排序、`TreeMap` 的键都靠它。null 参数抛 `NullPointerException`。JDK 1.2 起（接口方法）。

```java
public int compareTo(Integer anotherInteger)
```

## 参数

`anotherInteger` —— 待比较的对象，不能为 `null`。

## 返回值

`-1` / `0` / `1`。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#compareto -->
```java
System.out.println("5 比 9：" + Integer.valueOf(5).compareTo(Integer.valueOf(9)));
// => 5 比 9：-1
System.out.println("9 比 5：" + Integer.valueOf(9).compareTo(Integer.valueOf(5)));
// => 9 比 5：1
System.out.println("7 比 7：" + Integer.valueOf(7).compareTo(Integer.valueOf(7)));
// => 7 比 7：0
```
<!-- /doctest -->

**参见**：[compare()](../compare/) —— 不装箱、不判空，纯数值版本

## 版本兼容性

{{Compat java.lang.Integer#compareTo}}
