---
title: ioException()
compat: java.util.Scanner#ioException
---

# ioException()

```java
public IOException ioException()
```

## 描述

`Scanner` 的 **`ioException`** 返回底层 `Readable` 最近一次抛出的 `IOException`；如果从未抛出过，则返回 `null`。

当底层可读来源的 `read` 方法抛出 `IOException` 时，扫描器会认为输入已经结束（不再继续读取），并把该异常保存下来供此方法返回。关闭扫描器时，如果底层来源的 `close` 抛出 `IOException`，同样会记录在这里。

## 返回值

返回最近一次由底层来源抛出的 `IOException`；没有这样的异常时返回 `null`。返回的是异常对象本身，可以通过 `getMessage()` 等查看详情。

## 示例

**正常来源与读取失败的来源**

<!-- doctest java/util/Scanner/ScannerJob027.java#ioException-basic -->
```java
Scanner ok = new Scanner("ok");
System.out.println("正常输入无异常: " + ok.ioException());
// => 正常输入无异常: null
ok.close();
Scanner broken = new Scanner(new FailingReadable());
System.out.println("读取失败后 hasNext: " + broken.hasNext());
// => 读取失败后 hasNext: false
IOException failure = broken.ioException();
System.out.println("ioException 消息: " + (failure == null ? "null" : failure.getMessage()));
// => ioException 消息: 模拟读取失败
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#ioException}}

## 参见

- {{Jref java.util.Scanner#close}} —— 关闭时底层异常也会记录到这里
- {{Jref java.util.Scanner#next}} —— 底层读取失败会被视为输入结束
- {{Jref java.util.Scanner#hasNext}} —— 底层读取失败后返回 `false`
- [`Scanner`](../index.md) —— 这个类型的全部成员
