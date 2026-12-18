---
title: iterator()
compat: java.util.HashSet#iterator
---

# iterator()

```java
public Iterator<E> iterator()
```

## 描述

返回遍历此集合中元素的迭代器，元素以**不保证的任意顺序**返回。

这个集合不承诺迭代顺序，也不承诺顺序随时间保持不变；需要固定顺序时可以把元素收集起来再排序，或者改用有序集合。迭代器的 `remove()` 会从集合中删除上一次 `next()` 返回的元素，这是在迭代过程中删除元素的唯一安全方式。

按类文档说明，返回的迭代器是 **fail-fast** 的：迭代器创建之后，如果集合被以除迭代器自身 `remove` 之外的任何方式修改，继续调用 `next()` 会抛出 `ConcurrentModificationException`。这种检查只是尽最大努力，不应写依赖该异常保证正确性的程序。

## 返回值

返回 `Iterator<E>`：覆盖集合全部元素的迭代器，顺序不作保证；每次调用都返回新的迭代器。

## 示例

<!-- doctest java/util/HashSet/HashSetJob072.java#iterator -->
```java
HashSet<String> iterated = new HashSet<String>(Arrays.asList("c", "a", "b"));
Iterator<String> it = iterated.iterator();
List<String> seen = new ArrayList<String>();
while (it.hasNext()) {
    String next = it.next();
    if (next.equals("a")) {
        it.remove();
    }
    seen.add(next);
}
java.util.Collections.sort(seen);
System.out.println("迭代看到(排序后): " + seen + "，共 " + seen.size() + " 个");
// => 迭代看到(排序后): [a, b, c]，共 3 个
System.out.println("用迭代器删除 a 后: " + sorted(iterated));
// => 用迭代器删除 a 后: [b, c]
HashSet<String> failFast = new HashSet<String>(Arrays.asList("a", "b"));
Iterator<String> it2 = failFast.iterator();
failFast.add("c");
try {
    it2.next();
} catch (java.util.ConcurrentModificationException ex) {
    System.out.println("创建迭代器后修改集合 -> " + ex.getClass().getSimpleName());
// => 创建迭代器后修改集合 -> ConcurrentModificationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashSet#iterator}}

## 参见

- {{Jref java.util.HashSet#spliterator}}：面向并行遍历的拆分迭代器
- {{Jref java.util.HashSet#remove}}：直接按元素删除
- {{Jref java.util.HashSet#size}}：元素个数
- [`HashSet`](../index.md)：这个类型的全部成员
