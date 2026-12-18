---
title: hasNext()
compat: java.util.Iterator#hasNext
---

# hasNext()

```java
public abstract boolean hasNext()
```

## 描述

判断迭代是否还有更多元素：还有下一个时返回 `true`，否则返回 `false`。换个说法，它回答的是「现在调用 `next()` 会拿到一个元素，而不是抛异常吗」。

典型用法是作为 `while` 循环（或 `for` 循环的步进条件），每次取元素前先问一句：

```java
while (it.hasNext()) {
    E e = it.next();
}
```

`hasNext()` 不改变迭代位置，可以连续调用多次，结果一样。

## 返回值

还有元素时返回 `true`；迭代已经到末尾时返回 `false`（此时 `next()` 会抛 `NoSuchElementException`）。

## 示例

<!-- doctest java/util/Iterator/IteratorBasics.java#has-next -->
```java
Iterator<String> it = Arrays.asList("a", "b").iterator();
System.out.println("刚拿到时: " + it.hasNext());
// => 刚拿到时: true
it.next();
System.out.println("取过一个后: " + it.hasNext());
// => 取过一个后: true
it.next();
System.out.println("全部取完: " + it.hasNext());
// => 全部取完: false
```
<!-- /doctest -->

刚拿到迭代器时还有元素，返回 `true`；逐个 `next()` 取完后返回 `false`。

## 版本兼容性

{{Compat java.util.Iterator#hasNext}}

## 参见

- {{Jref java.util.Iterator#next}} —— 取下一个元素
- {{Jref java.util.Iterator#forEachRemaining}} —— 把剩余元素一次性处理掉
- [`Iterator`](../index.md) —— 这个接口的全部成员
