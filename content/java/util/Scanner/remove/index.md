---
title: remove()
compat: java.util.Scanner#remove
---

# remove()

```java
public void remove()
```

## 描述

`Scanner` 的 **`remove`** 在它实现的 `Iterator` 中不支持移除操作，调用它一定抛出 `UnsupportedOperationException`。

`Scanner` 实现了 `Iterator<String>`，但它的 `remove` 没有对应的移除语义，所以这是 `Iterator` 的可选操作中「不支持」的那一种。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 每次调用本方法 | `UnsupportedOperationException` |

## 示例

**调用 remove 总是抛异常**

<!-- doctest java/util/Scanner/ScannerJob028.java#remove-basic -->
```java
Scanner removeScanner = new Scanner("a b");
System.out.println("先读一个 token -> " + removeScanner.next());
// => 先读一个 token -> a
try {
    removeScanner.remove();
} catch (UnsupportedOperationException e) {
    System.out.println("remove() -> " + e.getClass().getSimpleName());
// => remove() -> UnsupportedOperationException
}
System.out.println("后面的 token 仍可读 -> " + removeScanner.next());
// => 后面的 token 仍可读 -> b
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#remove}}

## 参见

- {{Jref java.util.Scanner#next}} —— 读取下一个 token
- [`Scanner`](../index.md) —— 这个类型的全部成员
