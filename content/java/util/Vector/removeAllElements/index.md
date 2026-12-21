---
title: removeAllElements()
compat: java.util.Vector#removeAllElements
---

# removeAllElements()

```java
public void removeAllElements()
```

## 描述

删除这个 `Vector` 中的所有元素，并把 `size` 置为 `0`。

它与 `List` 的 `clear()` 方法功能相同。清空的是元素引用，底层数组容量通常保留，后续再添加元素时不必立刻扩容。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Vector/VectorOps.java#removeAllElements-basic -->
```java
Vector<String> v11 = new Vector<>(Arrays.asList("a", "b", "c"));
v11.removeAllElements();
System.out.println("清空后 size: " + v11.size() + "，内容: " + v11);
// => 清空后 size: 0，内容: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#removeAllElements}}

## 参见

- {{Jref java.util.Vector#clear}} —— `List` 接口上的等价方法
- {{Jref java.util.Vector#isEmpty}} —— 清空后判断是否为空
- {{Jref java.util.Vector#setSize}} —— 把大小调整到指定值，而不是直接清零
- [`Vector`](../index.md) —— 这个类型的全部成员
