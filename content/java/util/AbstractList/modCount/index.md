---
title: modCount
compat: java.util.AbstractList#modCount
---

# modCount

```java
protected int modCount
```

## 描述

`modCount` 记录此列表被**结构性修改**的次数。结构性修改是指改变列表大小，或者以其他方式扰动列表、使正在进行的迭代可能产生错误结果的操作。`iterator()` 和 `listIterator()` 返回的迭代器用它实现 fail-fast：迭代器创建时记下当时的 `modCount` 作为期望值，此后在 `next`、`remove`、`previous`、`set`、`add` 操作中若发现实际值与期望值不同，就抛 `ConcurrentModificationException`。

## 字段值

类型 `int`，访问级别 `protected`，并被 `transient` 修饰，初始值为 `0`。

子类对它的使用是可选的：

- 如果想提供 fail-fast 迭代器，子类需要在 `add(int, E)`、`remove(int)` 以及其他会结构性修改列表的重写方法中递增该字段；单次 `add(int, E)` 或 `remove(int)` 调用最多只能让它加 1，否则迭代器会抛出毫无根据的 `ConcurrentModificationException`。
- 如果子类不打算提供 fail-fast 迭代器，可以完全忽略这个字段。

## 示例

`ArrayBacked` 在重写 `add(int, E)` 与 `remove(int)` 时递增 `modCount`，因此遍历中途修改列表会让旧迭代器的下一次操作抛出 `ConcurrentModificationException`：

<!-- doctest java/util/AbstractList/AbstractListJob060.java#modCount-fail-fast -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("甲", "乙"));
System.out.println("初始 modCount: " + list.modCountValue());
// => 初始 modCount: 0
Iterator<String> it = list.iterator();
it.next();
list.add("丙");
System.out.println("add 后 modCount: " + list.modCountValue());
// => add 后 modCount: 1
try {
    it.next();
} catch (ConcurrentModificationException e) {
    System.out.println("modCount 变化后 next 抛: " + e.getClass().getSimpleName());
// => modCount 变化后 next 抛: ConcurrentModificationException
}
ArrayBacked<String> list2 = new ArrayBacked<String>(Arrays.asList("甲", "乙"));
ListIterator<String> it2 = list2.listIterator();
it2.next();
list2.remove(0);
System.out.println("remove 后 modCount: " + list2.modCountValue());
// => remove 后 modCount: 1
try {
    it2.next();
} catch (ConcurrentModificationException e) {
    System.out.println("remove 后 listIterator.next 抛: " + e.getClass().getSimpleName());
// => remove 后 listIterator.next 抛: ConcurrentModificationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractList#modCount}}

## 参见

- {{Jref java.util.AbstractList#iterator}}: 读取 `modCount` 实现 fail-fast 的默认迭代器
- {{Jref java.util.AbstractList#listIterator}}: 同样检查 `modCount`
- {{Jref java.util.AbstractList#subList}}: 子列表视图也通过 `modCount` 检测底层列表的修改
- [`AbstractList`](../index.md): 这个类型的全部成员
