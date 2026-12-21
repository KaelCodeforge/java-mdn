---
title: nextElement()
compat: java.util.Enumeration#nextElement
---

# nextElement()

```java
public abstract E nextElement()
```

## 描述

如果这个枚举对象至少还有一个元素，就返回它的下一个元素；每调用一次，枚举位置向前推进一步。

## 返回值

返回枚举序列中的下一个元素，类型为 `E`。每次成功调用消耗一个元素，下一次调用返回序列中的再下一个；如果已经没有更多元素，则抛出 `NoSuchElementException`。调用前通常应先用 `hasMoreElements()` 判断。

## 异常

| 情况 | 异常类型 |
|---|---|
| 枚举中已经没有更多元素（`hasMoreElements()` 返回 `false`） | `NoSuchElementException` |

## 示例

依次取出 `Vector` 枚举中的元素，并在取完后不先判断就直接调用，观察抛出的异常。

<!-- doctest java/util/Enumeration/EnumerationBasics.java#nextElement-basic -->
```java
Vector<Integer> nums = new Vector<Integer>();
nums.add(10);
nums.add(20);
Enumeration<Integer> en = nums.elements();
System.out.println("第一个: " + en.nextElement());
// => 第一个: 10
System.out.println("第二个: " + en.nextElement());
// => 第二个: 20
System.out.println("还有元素吗: " + en.hasMoreElements());
// => 还有元素吗: false
try {
    en.nextElement();
} catch (NoSuchElementException ex) {
    System.out.println("没有更多元素时抛: " + ex.getClass().getName());
// => 没有更多元素时抛: java.util.NoSuchElementException
    System.out.println("消息: " + ex.getMessage());
// => 消息: Vector Enumeration
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Enumeration#nextElement}}

## 参见

- {{Jref java.util.Enumeration#hasMoreElements}} —— 同类的方法，放在一起看更清楚
- [`Enumeration`](../index.md) —— 这个类型的全部成员
