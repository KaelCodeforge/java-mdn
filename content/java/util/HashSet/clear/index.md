---
title: clear()
compat: java.util.HashSet#clear
---

# clear()

```java
public void clear()
```

## 描述

从集合中移除所有元素。本方法返回后集合为空。

清空后集合可以继续正常使用，之前通过 `add` 加入的元素全部消失；集合对象本身和它的迭代器引用都没有被替换。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/HashSet/HashSetJob072.java#clear -->
```java
HashSet<String> cleared = new HashSet<String>(Arrays.asList("a", "b", "c"));
cleared.clear();
System.out.println("clear 后: isEmpty=" + cleared.isEmpty() + "，size=" + cleared.size());
// => clear 后: isEmpty=true，size=0
cleared.add("新");
System.out.println("清空后还能继续 add: " + sorted(cleared));
// => 清空后还能继续 add: [新]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashSet#clear}}

## 参见

- {{Jref java.util.HashSet#isEmpty}}：判断集合是否为空
- {{Jref java.util.HashSet#remove}}：只移除一个指定元素
- {{Jref java.util.HashSet#size}}：清空后 `size()` 为 0
- [`HashSet`](../index.md)：这个类型的全部成员
