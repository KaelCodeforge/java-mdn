---
title: AbstractList(...)
compat: java.util.AbstractList#AbstractList
---

# AbstractList(...)

```java
protected AbstractList()
```

## 描述

`AbstractList` 唯一的构造器，访问级别为 `protected`：它只供子类构造器调用（通常写成隐式的 `super()`），自身不做任何初始化。由于 `AbstractList` 是抽象类且构造器只对子类可见，不能在类外直接 `new` 它，正确用法是继承它并实现 `get(int)` 与 `size()`。

## 返回值

没有返回值。

## 示例

子类的无参构造器会隐式调用这个 `protected` 构造器；下面的 `ReadOnlyList` 只实现了 `get` 和 `size`，就得到了一个只读列表：

<!-- doctest java/util/AbstractList/AbstractListJob060.java#AbstractList-subclass -->
```java
ReadOnlyList<String> readOnly = new ReadOnlyList<String>(Arrays.asList("甲", "乙"));
System.out.println("只实现 get/size 的列表: " + readOnly + "，size: " + readOnly.size());
// => 只实现 get/size 的列表: [甲, 乙]，size: 2
System.out.println("是 List 实例: " + (readOnly instanceof List));
// => 是 List 实例: true
System.out.println("是 AbstractList 实例: " + (readOnly instanceof AbstractList));
// => 是 AbstractList 实例: true
ArrayBacked<String> empty = new ArrayBacked<String>();
System.out.println("无参子类构造器: size: " + empty.size() + "，isEmpty: " + empty.isEmpty());
// => 无参子类构造器: size: 0，isEmpty: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractList#AbstractList}}

## 参见

- {{Jref java.util.AbstractList#get}}: 子类必须实现的抽象方法之一
- {{Jref java.util.AbstractCollection#size}}: 子类必须实现的另一个抽象方法
- [`AbstractList`](../index.md): 这个类型的全部成员
