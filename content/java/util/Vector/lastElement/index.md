---
title: lastElement()
compat: java.util.Vector#lastElement
---

# lastElement()

```java
public E lastElement()
```

## 描述

返回这个 `Vector` 的最后一个元素，即下标 `size() - 1` 处的元素。

它与 `elementAt(size() - 1)` 等价，但向量为空时会直接抛出异常，不需要先判断长度。

## 返回值

返回 `E`，即下标 `size() - 1` 处的元素引用，不会复制或包装对象。若向量为空，没有可返回的元素，抛出 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 向量为空（`size() == 0`） | `NoSuchElementException` |

## 示例

<!-- doctest java/util/Vector/VectorOps.java#lastElement-basic -->
```java
Vector<String> v4 = new Vector<>(Arrays.asList("first", "middle", "last"));
System.out.println("最后一个: " + v4.lastElement());
// => 最后一个: last
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#lastElement-empty -->
```java
try {
    new Vector<String>().lastElement();
} catch (java.util.NoSuchElementException e) {
    System.out.println("空向量抛: " + e.getClass().getSimpleName());
// => 空向量抛: NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#lastElement}}

## 参见

- {{Jref java.util.Vector#firstElement}} —— 取第一个元素
- {{Jref java.util.Vector#elementAt}} —— 按下标访问任意元素
- [`Vector`](../index.md) —— 这个类型的全部成员
