---
title: hasMoreElements()
compat: java.util.Enumeration#hasMoreElements
---

# hasMoreElements()

```java
public abstract boolean hasMoreElements()
```

## 描述

测试这个枚举中是否还有元素可以取出。它只查询、不消耗元素，常与 `nextElement()` 配合构成遍历循环。

## 返回值

当且仅当这个枚举对象至少还能提供一个元素时返回 `true`，否则返回 `false`。调用它不会移动枚举位置，可以反复调用；每次调用 `nextElement()` 消耗掉一个元素后，再问一次才知道是否取完。

## 示例

观察游标推进过程中返回值的变化：开始为 `true`，每取走一个仍可能为 `true`，全部取完后变为 `false`；空枚举一开始就是 `false`。

<!-- doctest java/util/Enumeration/EnumerationBasics.java#hasMoreElements-basic -->
```java
Vector<String> items = new Vector<String>();
items.add("first");
items.add("second");
Enumeration<String> it = items.elements();
System.out.println("刚取得时有更多元素: " + it.hasMoreElements());
// => 刚取得时有更多元素: true
it.nextElement();
System.out.println("取走一个后仍有: " + it.hasMoreElements());
// => 取走一个后仍有: true
it.nextElement();
System.out.println("全部取完后: " + it.hasMoreElements());
// => 全部取完后: false
Vector<String> empty = new Vector<String>();
System.out.println("空 Vector 一开始就是 false: " + empty.elements().hasMoreElements());
// => 空 Vector 一开始就是 false: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Enumeration#hasMoreElements}}

## 参见

- {{Jref java.util.Enumeration#nextElement}} —— 同类的方法，放在一起看更清楚
- [`Enumeration`](../index.md) —— 这个类型的全部成员
