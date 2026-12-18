---
title: iterator()
compat: java.util.AbstractSequentialList#iterator
---

# iterator()

按正确顺序返回遍历本列表元素的迭代器。

```java
public Iterator<E> iterator()
```

本实现只是返回一个列表迭代器：方法体就是 `return listIterator();`，等价于从下标 0 开始遍历。它是 `Collection` / `List` 的通用遍历入口，具体能做什么、修改操作是否可用，都取决于子类 [`listIterator(int)`](../listIterator/index.md) 返回的迭代器。

## 返回值

返回一个按顺序遍历本列表元素的 `Iterator<E>`。与 `listIterator()` 返回的是同一个列表迭代器对象（从列表开头开始），因此：

- `hasNext()` / `next()` 的顺序与列表下标顺序一致；
- 如果子类返回的迭代器支持 `remove`，那么通过这个迭代器删除元素也会修改列表；只读列表的迭代器则会在 `remove()` 时抛出 `UnsupportedOperationException`。

## 示例

**顺序遍历与通过迭代器删除**

<!-- doctest java/util/AbstractSequentialList/AbstractSequentialListJob078.java#iterator-sequential -->
```java
SeqList<String> iterList = modifiable("甲", "乙", "丙");
Iterator<String> it = iterList.iterator();
StringBuilder walked = new StringBuilder();
while (it.hasNext()) {
    walked.append(it.next());
    if (it.hasNext()) {
        walked.append(",");
    }
}
System.out.println("顺序遍历: " + walked);
// => 顺序遍历: 甲,乙,丙
Iterator<String> removing = iterList.iterator();
System.out.println("第一个元素: " + removing.next());
// => 第一个元素: 甲
removing.remove();
System.out.println("迭代器 remove 后: " + iterList);
// => 迭代器 remove 后: [乙, 丙]
```
<!-- /doctest -->

迭代器按 甲、乙、丙 的顺序返回元素。`remove()` 删掉的是最近一次 `next()` 返回的元素，所以遍历后列表变成了 `[乙, 丙]`。

## 版本兼容性

{{Compat java.util.AbstractSequentialList#iterator}}

## 参见

- {{Jref java.util.AbstractSequentialList#listIterator}} ：支持双向遍历和下标查询的列表迭代器，子类必须实现
- {{Jref java.util.AbstractSequentialList#get}} ：按下标随机访问；顺序访问的数据结构上连续取值用迭代器更快
- [`AbstractSequentialList`](../index.md) ：这个类型的全部成员
