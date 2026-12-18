---
title: next()
compat: java.util.Iterator#next
---

# next()

```java
public abstract E next()
```

## 描述

返回迭代中的下一个元素，并把迭代位置向前推进一步。每调用一次就消耗一个元素，下一次 `next()` 拿到的是它后面的那个。

调用前通常先用 `hasNext()` 确认还有元素；迭代已经到头时调用 `next()` 会抛出 `NoSuchElementException`。元素按集合自己的迭代顺序返回（如果该集合规定了顺序）。

## 返回值

迭代中的下一个元素。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 迭代已经没有更多元素 | `NoSuchElementException` |

## 示例

<!-- doctest java/util/Iterator/IteratorBasics.java#next -->
```java
Iterator<String> one = Arrays.asList("only").iterator();
System.out.println("未取时: " + one.next());
// => 未取时: only
try {
    one.next();
} catch (NoSuchElementException e) {
    System.out.println("没了再取: " + e.getClass().getSimpleName());
// => 没了再取: NoSuchElementException
}
```
<!-- /doctest -->

正常取出唯一的元素；元素耗完后再调用 `next()`，捕获 `NoSuchElementException`。

## 版本兼容性

{{Compat java.util.Iterator#next}}

## 参见

- {{Jref java.util.Iterator#hasNext}} —— 先判断还有没有下一个
- {{Jref java.util.Iterator#remove}} —— 删掉刚刚 `next()` 返回的元素
- [`Iterator`](../index.md) —— 这个接口的全部成员
