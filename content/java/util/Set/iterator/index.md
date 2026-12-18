---
title: iterator()
compat: java.util.Set#iterator
---

# iterator()

```java
public abstract Iterator<E> iterator()
```

## 描述

返回一个遍历这个 set 元素的迭代器。除非这个 set 所属的类另有顺序保证，否则元素以**不特定的顺序**返回。

`Set` 本身不规定顺序，但具体实现可以给出保证：`LinkedHashSet` 按插入顺序遍历，`TreeSet` 按排序顺序遍历，`HashSet` 不保证与插入顺序或比较顺序一致。

迭代器提供 `hasNext()`、`next()` 和 `remove()`；边遍历边删除元素时应当调用迭代器的 `remove`，如果直接调用 set 的 `remove` 修改集合，迭代器通常会抛出 `ConcurrentModificationException`（这是实现选择的 fail-fast 行为，不是所有实现都必须遵守）。

## 返回值

返回遍历这个 set 元素的 `Iterator<E>`。

## 示例

<!-- doctest java/util/Set/SetJob063.java#iterator-basic -->
```java
Set<String> lettersIter = new LinkedHashSet<String>(Arrays.asList("a", "b", "c", "d"));
Iterator<String> it = lettersIter.iterator();
while (it.hasNext()) {
    String each = it.next();
    System.out.println("遍历到 -> " + each);
// => 遍历到 -> a
    if ("b".equals(each)) {
        it.remove();
    }
}
System.out.println("用迭代器删掉 b 后 -> " + lettersIter);
// => 遍历到 -> b
try {
    for (String each : lettersIter) {
        lettersIter.remove(each);
    }
} catch (ConcurrentModificationException ex) {
    System.out.println("遍历时直接改 Set -> " + ex.getClass().getSimpleName());
// => 遍历到 -> c
// => 遍历到 -> d
// => 用迭代器删掉 b 后 -> [a, c, d]
// => 遍历时直接改 Set -> ConcurrentModificationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Set#iterator}}

## 参见

- {{Jref java.util.Set#spliterator}} —— 并行的遍历方式
- {{Jref java.util.Set#remove}} —— 按值删除一个元素
- `java.util.Iterator` —— 迭代器接口本身
- [`Set`](../index.md) —— 这个接口的全部成员
