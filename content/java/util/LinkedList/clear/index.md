---
title: clear()
compat: java.util.LinkedList#clear
---

# clear()

```java
public void clear()
```

## 描述

`LinkedList.clear` 移除链表中的全部元素。方法返回后链表为空，`size()` 为 `0`；链表对象本身仍然可以继续使用。

它清除的是链表持有的所有元素引用，而不是对元素对象做任何修改。如果链表本来就是空的，调用它是空操作。

## 返回值

没有返回值。

## 示例

**清空后 `size()` 为 `0`、`isEmpty()` 为 `true`**

<!-- doctest java/util/LinkedList/LinkedListJob030.java#clear -->
```java
LinkedList<String> toClear = new LinkedList<String>(Arrays.asList("甲", "乙"));
toClear.clear();
System.out.println("clear 后: " + toClear + "，size=" + toClear.size() + "，isEmpty=" + toClear.isEmpty());
// => clear 后: []，size=0，isEmpty=true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedList#clear}}

## 参见

- {{Jref java.util.LinkedList#remove}}：移除单个元素，有按值、按下标和去头几种形式
- {{Jref java.util.LinkedList#size}}：返回当前元素个数
- {{Jref java.util.LinkedList#add-T}}：向链表添加元素
- [`LinkedList`](../index.md)：这个类型的全部成员
