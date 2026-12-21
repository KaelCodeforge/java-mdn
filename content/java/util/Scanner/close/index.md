---
title: close()
compat: java.util.Scanner#close
---

# close()

```java
public void close()
```

## 描述

`Scanner` 的 **`close`** 关闭这个扫描器；如果它底层的可读来源同时实现了 `Closeable`，会一并调用该来源的 `close`。

如果扫描器已经关闭，再次调用没有任何效果。关闭之后不能再执行查找或扫描操作，否则会抛出 `IllegalStateException`。关闭时底层来源关闭失败产生的 `IOException` 会被记录下来，可通过 `ioException()` 查询。

## 返回值

没有返回值。

## 示例

**关闭底层来源、重复关闭与关闭后的操作**

<!-- doctest java/util/Scanner/ScannerJob027.java#close-basic -->
```java
CountingStringReader reader = new CountingStringReader("a b");
Scanner closable = new Scanner(reader);
System.out.println("关闭前 next: " + closable.next());
// => 关闭前 next: a
closable.close();
System.out.println("底层 close 次数: " + reader.closes);
// => 底层 close 次数: 1
closable.close();
System.out.println("再次 close 后底层次数: " + reader.closes);
// => 再次 close 后底层次数: 1
try {
    closable.hasNext();
} catch (IllegalStateException e) {
    System.out.println("关闭后 hasNext: " + e.getClass().getSimpleName());
// => 关闭后 hasNext: IllegalStateException
}
try {
    closable.next();
} catch (IllegalStateException e) {
    System.out.println("关闭后 next: " + e.getClass().getSimpleName());
// => 关闭后 next: IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#close}}

## 参见

- {{Jref java.util.Scanner#ioException}} —— 查询底层来源抛出的异常
- {{Jref java.util.Scanner#next}} —— 关闭后调用会抛异常
- {{Jref java.util.Scanner#hasNext}} —— 关闭后调用会抛异常
- [`Scanner`](../index.md) —— 这个类型的全部成员
