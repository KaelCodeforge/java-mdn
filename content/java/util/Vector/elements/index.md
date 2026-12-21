---
title: elements()
compat: java.util.Vector#elements
---

# elements()

```java
public Enumeration<E> elements()
```

## 描述

`Vector.elements()` 返回这个 `Vector` 各元素的枚举（`Enumeration`）。返回的枚举对象会依次生成表中的全部元素：先生成下标 0 的元素，然后下标 1，以此类推。

`Enumeration` 是集合框架之前的老式遍历接口，只有 `hasMoreElements()` 和 `nextElement()` 两个方法。它与 `Vector` 的迭代器有一个重要区别：`elements()` 返回的 `Enumeration` **不是 fail-fast** 的。新代码遍历通常用 `iterator()` 或增强 `for` 循环。

## 返回值

返回 `Enumeration<E>`：按从下标 0 到 `size() - 1` 的顺序生成元素的枚举。遍历完后再调用 `nextElement()` 会抛 `NoSuchElementException`。

## 示例

<!-- doctest java/util/Vector/VectorJob017.java#elements -->
```java
Vector<String> enumerated = new Vector<String>(Arrays.asList("甲", "乙", "丙"));
Enumeration<String> e = enumerated.elements();
StringBuilder order = new StringBuilder();
while (e.hasMoreElements()) {
    order.append(e.nextElement()).append(" ");
}
System.out.println("按顺序取出: " + order.toString().trim());
// => 按顺序取出: 甲 乙 丙
System.out.println("取完后 hasMoreElements: " + e.hasMoreElements());
// => 取完后 hasMoreElements: false
try {
    e.nextElement();
} catch (NoSuchElementException ex) {
    System.out.println("取完后 nextElement: " + ex.getClass().getSimpleName());
// => 取完后 nextElement: NoSuchElementException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#elements}}

## 参见

- {{Jref java.util.Vector#iterator}} —— 现代迭代器，结构与修改检查更强
- {{Jref java.util.Vector#listIterator}} —— 可以双向移动并就地修改的迭代器
- {{Jref java.util.Vector#size}} —— 元素总数
- [`Vector`](../index.md) —— 这个类型的全部成员
