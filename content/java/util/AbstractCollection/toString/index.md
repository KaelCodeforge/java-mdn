---
title: toString()
compat: java.util.AbstractCollection#toString
---

# toString()

```java
public String toString()
```

## 描述

返回集合的字符串表示：按迭代器返回元素的顺序，把元素列在方括号 `[]` 里；相邻元素之间用 `", "`（逗号加一个空格）分隔；每个元素按 `String.valueOf(Object)` 转成字符串。

几个边界行为：

- 空集合返回 `"[]"`。
- 元素为 `null` 时，`String.valueOf` 把它转成 `"null"`。
- 如果集合直接包含它自己（某个元素就是 `this`），默认实现会打印 `"(this Collection)"` 而不是递归调用 `toString()`，避免无限递归。

## 返回值

返回 `String`：本集合的字符串表示，格式固定为 `[元素1, 元素2, ...]`，空集合为 `[]`。每次调用都返回新字符串；元素转字符串时委托给每个元素的 `toString()`。

## 示例

**空集合**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#toString-empty -->
```java
AbstractCollection<String> empty = new SimpleList<String>();
System.out.println("空集合: " + empty.toString());
// => 空集合: []
AbstractCollection<String> readOnlyEmpty = new ReadOnly<String>(new ArrayList<String>());
System.out.println("只读空集合: " + readOnlyEmpty.toString());
// => 只读空集合: []
```
<!-- /doctest -->

**普通元素与 `null` 元素**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#toString-elements -->
```java
AbstractCollection<String> list = new SimpleList<String>();
list.addAll(Arrays.asList("甲", "乙", "丙"));
System.out.println("三个元素: " + list.toString());
// => 三个元素: [甲, 乙, 丙]
AbstractCollection<Object> withNull = new SimpleList<Object>();
withNull.add("甲");
withNull.add(null);
System.out.println("含 null 元素: " + withNull.toString());
// => 含 null 元素: [甲, null]
```
<!-- /doctest -->

**集合包含自己**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#toString-self -->
```java
AbstractCollection<Object> self = new SimpleList<Object>();
self.add("甲");
self.add(self);
System.out.println("集合包含自己: " + self.toString());
// => 集合包含自己: [甲, (this Collection)]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractCollection#toString}}

## 参见

- {{Jref java.util.AbstractCollection#iterator}}：字符串里元素的顺序来自迭代器
- {{Jref java.util.AbstractCollection#toArray}}：另一种把集合内容取出来的方式
- [`AbstractCollection`](../index.md)：这个类型的全部成员
