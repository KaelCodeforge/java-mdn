---
title: remove()
compat: java.util.Iterator#remove
---

# remove()

```java
public void remove()
```

## 描述

从底层集合中删除**上一次 `next()` 返回的那个元素**。它让「边遍历边删」有了明确语义：遍历途中想删元素时，不能直接改集合，而要通过迭代器调用这个方法。

这是**可选操作**，并不是每个迭代器都支持。每调用一次 `next()`，`remove()` 最多只能跟着调用一次；想删第二个元素，必须再调用一次 `next()`。如果遍历过程中通过别的途径修改了底层集合，迭代器的行为是未定义的。

默认实现不提供实际删除，直接抛出 `UnsupportedOperationException`（消息为 `"remove"`）。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 该迭代器不支持 `remove` 操作 | `UnsupportedOperationException` |
| 还没有调用过 `next()`，或者在上一次 `next()` 之后已经调用过一次 `remove()` | `IllegalStateException` |

## 示例

<!-- doctest java/util/Iterator/IteratorBasics.java#remove -->
```java
List<String> numbers = new ArrayList<String>(Arrays.asList("1", "2", "3", "4"));
for (Iterator<String> i = numbers.iterator(); i.hasNext();) {
    if (Integer.parseInt(i.next()) % 2 == 0) {
        i.remove();
    }
}
System.out.println("删掉偶数后: " + numbers);
// => 删掉偶数后: [1, 3]
Iterator<String> fresh = new ArrayList<String>(Arrays.asList("x")).iterator();
try {
    fresh.remove();
} catch (IllegalStateException e) {
    System.out.println("还没 next 就 remove: " + e.getClass().getSimpleName());
// => 还没 next 就 remove: IllegalStateException
}
Iterator<String> twice = new ArrayList<String>(Arrays.asList("x", "y")).iterator();
twice.next();
twice.remove();
try {
    twice.remove();
} catch (IllegalStateException e) {
    System.out.println("对同一个元素 remove 两次: " + e.getClass().getSimpleName());
// => 对同一个元素 remove 两次: IllegalStateException
}
Iterator<String> fixed = Arrays.asList("u", "v").iterator();
fixed.next();
try {
    fixed.remove();
} catch (UnsupportedOperationException e) {
    System.out.println("不支持删除的迭代器: " + e.getClass().getSimpleName());
// => 不支持删除的迭代器: UnsupportedOperationException
}
```
<!-- /doctest -->

用迭代器删除 `ArrayList` 里的偶数，集合本身没有被遍历过程中直接修改；随后分别演示没 `next` 就删除、对同一个元素删两次，以及固定大小列表（不支持删除）各自抛出的异常。

## 版本兼容性

{{Compat java.util.Iterator#remove}}

## 参见

- {{Jref java.util.Iterator#next}} —— `remove()` 删的就是它上一次返回的元素
- {{Jref java.util.Iterator#hasNext}} —— 判断是否继续遍历
- [`Iterator`](../index.md) —— 这个接口的全部成员
