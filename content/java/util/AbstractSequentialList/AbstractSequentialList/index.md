---
title: AbstractSequentialList(...)
compat: java.util.AbstractSequentialList#AbstractSequentialList
---

# AbstractSequentialList(...)

唯一的构造器，声明为 `protected`，只供子类构造器调用（通常由子类构造器隐式地调用 `super()`）。

```java
protected AbstractSequentialList()
```

## 返回值

没有返回值。

## 说明

它是「唯一构造器（sole constructor）」。由于类是抽象的，不能在外部直接 `new AbstractSequentialList()`，但可以在匿名子类或继承它的类里使用；子类构造器第一行不写 `super(...)` 时会自动调用它。

`protected` 的构造器意味着只用这个类本身的方法无法创建实例：必须先写一个子类（至少要给出 `listIterator(int)` 与 `size()` 的实现，见类页的说明），再通过子类来构造列表。

## 示例

**子类隐式调用 `protected` 构造器**

<!-- doctest java/util/AbstractSequentialList/AbstractSequentialListJob078.java#constructor-anon -->
```java
AbstractSequentialList<String> viaAnon = new AbstractSequentialList<String>() {
    private final LinkedList<String> data = new LinkedList<String>(Arrays.asList("x", "y"));

    @Override
    public int size() {
        return data.size();
    }

    @Override
    public ListIterator<String> listIterator(int index) {
        return data.listIterator(index);
    }
};
System.out.println("匿名子类初始内容: " + viaAnon);
// => 匿名子类初始内容: [x, y]
viaAnon.add("z");
System.out.println("add 之后: " + viaAnon);
// => add 之后: [x, y, z]
```
<!-- /doctest -->

匿名子类没有写任何 `super(...)`，编译器自动插入了对 `AbstractSequentialList()` 的调用；子类补上 `size()` 和 `listIterator(int)` 之后，继承来的 `add` 等方法就能直接使用。

## 版本兼容性

{{Compat java.util.AbstractSequentialList#AbstractSequentialList}}

## 参见

- [`AbstractSequentialList`](../index.md) ：这个类型的全部成员
- {{Jref java.util.AbstractSequentialList#listIterator}} ：子类必须实现的核心方法
- {{Jref java.util.AbstractSequentialList#add}} ：构造出的列表就能使用的位置访问方法之一
