---
title: firstElement()
compat: java.util.Vector#firstElement
---

# firstElement()

```java
public E firstElement()
```

## 描述

`Vector.firstElement()` 返回这个 `Vector` 的第一个元素，也就是下标 0 处的元素。

老式方法，功能上等价于 `get(0)`，但空表时的异常类型不同。

## 返回值

返回 `E`：下标 0 处的第一个元素。表为空（没有元素）时抛 `NoSuchElementException`，而不是下标越界异常。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 `Vector` 没有任何元素 | `NoSuchElementException` |

## 示例

<!-- doctest java/util/Vector/VectorJob017.java#firstElement -->
```java
Vector<String> first = new Vector<String>(Arrays.asList("甲", "乙"));
System.out.println("firstElement() = " + first.firstElement());
// => firstElement() = 甲
try {
    new Vector<String>().firstElement();
} catch (NoSuchElementException ex) {
    System.out.println("空 vector: " + ex.getClass().getSimpleName());
// => 空 vector: NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#firstElement}}

## 参见

- {{Jref java.util.Vector#lastElement}} —— 取最后一个元素
- {{Jref java.util.Vector#elementAt}} —— 取任意下标处的元素
- {{Jref java.util.Vector#get}} —— `List` 接口按下标取元素
- [`Vector`](../index.md) —— 这个类型的全部成员
