---
title: AbstractCollection(...)
compat: java.util.AbstractCollection#AbstractCollection
---

# AbstractCollection(...)

```java
protected AbstractCollection()
```

## 描述

`AbstractCollection` 的唯一构造器，`protected` 可见性，只供子类构造器调用 `super()`（通常是隐式调用）。它本身不做任何初始化，子类负责实现 `iterator()` 与 `size()`。

因为构造器是 `protected`，不能在别的包外直接 `new AbstractCollection()`；能实例化的方式只有两种：写一个继承它的子类，或者写匿名子类 `new AbstractCollection<...>() { ... }` 并在匿名类体里实现两个抽象方法。

## 返回值

没有返回值。

## 示例

`SimpleList` 与 `ReadOnly` 都是在示例文件里继承 `AbstractCollection` 的最小实现，它们的构造器会隐式调用这里的 `protected AbstractCollection()`；匿名子类同理。

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#AbstractCollection-subclass -->
```java
AbstractCollection<String> simple = new SimpleList<String>();
simple.add("甲");
System.out.println("可改集合 size: " + simple.size() + "，toString: " + simple);
// => 可改集合 size: 1，toString: [甲]
ReadOnly<String> readOnly = new ReadOnly<String>(Arrays.asList("乙", "丙"));
System.out.println("只读集合 size: " + readOnly.size() + "，toString: " + readOnly);
// => 只读集合 size: 2，toString: [乙, 丙]
AbstractCollection<String> anonymous = new AbstractCollection<String>() {
    public Iterator<String> iterator() {
        return Collections.<String>emptyList().iterator();
    }

    public int size() {
        return 0;
    }
};
System.out.println("匿名子类 isEmpty: " + anonymous.isEmpty() + "，toString: " + anonymous);
// => 匿名子类 isEmpty: true，toString: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractCollection#AbstractCollection}}

## 参见

- {{Jref java.util.AbstractCollection#iterator}}：必须由子类实现的抽象方法之一
- {{Jref java.util.AbstractCollection#size}}：必须由子类实现的另一个抽象方法
- [`AbstractCollection`](../index.md)：这个类型的全部成员
