---
title: iterator()
compat: java.util.AbstractCollection#iterator
---

# iterator()

```java
public abstract Iterator<E> iterator()
```

## 描述

返回一个遍历本集合元素的迭代器。这是 `AbstractCollection` 的**抽象方法**：子类必须实现它，否则子类本身也得声明为 `abstract`。

`AbstractCollection` 的其余默认实现几乎全靠这个迭代器工作：`contains`、`remove`、`clear`、`removeAll`、`retainAll`、`toArray`、`toString` 都在内部调用 `iterator()`。实现只读集合时，这个迭代器必须实现 `hasNext` 和 `next`；实现可修改集合时，迭代器还必须实现 `remove`，否则 `clear`、`remove` 等默认方法在真正需要删除元素时会抛 `UnsupportedOperationException`。

## 返回值

返回 `Iterator<E>`：遍历本集合元素的迭代器。除非子类的文档另有说明，迭代器返回元素的顺序没有任何保证。

## 示例

**遍历元素**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#iterator-basic -->
```java
SimpleList<String> list = new SimpleList<String>();
list.addAll(Arrays.asList("甲", "乙", "丙"));
Iterator<String> it = list.iterator();
while (it.hasNext()) {
    System.out.println("next: " + it.next());
// => next: 甲
}
for (String s : list) {
    System.out.println("for-each: " + s);
// => next: 乙
// => next: 丙
// => for-each: 甲
// => for-each: 乙
// => for-each: 丙
}
```
<!-- /doctest -->

**迭代器不支持 `remove` 的情况**

`ReadOnly` 返回的迭代器只实现了 `hasNext` 和 `next`，调用 `remove` 会抛 `UnsupportedOperationException`（默认实现在真正需要删除元素时也会因此失败）：

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#iterator-remove -->
```java
ReadOnly<String> readOnly = new ReadOnly<String>(Arrays.asList("甲", "乙"));
Iterator<String> unsupported = readOnly.iterator();
unsupported.next();
try {
    unsupported.remove();
} catch (UnsupportedOperationException e) {
    System.out.println("只读迭代器 remove 抛: " + e.getClass().getSimpleName());
// => 只读迭代器 remove 抛: UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractCollection#iterator}}

## 参见

- {{Jref java.util.AbstractCollection#size}}：另一个必须由子类实现的抽象方法
- {{Jref java.util.AbstractCollection#toArray}}：默认实现通过迭代器收集元素
- {{Jref java.util.AbstractCollection#toString}}：默认实现通过迭代器拼接字符串
- [`AbstractCollection`](../index.md)：这个类型的全部成员
