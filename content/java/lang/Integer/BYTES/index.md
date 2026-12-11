---
title: BYTES
compat: java.lang.Integer#BYTES
---

# BYTES

常量：一个 `int` 占用的字节数，恒为 `4`（`SIZE / 8`）。JDK 1.8 起提供，写数组长度、算缓冲大小时比手写 `4` 自觉。

```java
public static final int BYTES
```

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#field-bytes -->
```java
System.out.println("一个 int 占 " + Integer.BYTES + " 字节，正好是 SIZE / 8");
// => 一个 int 占 4 字节，正好是 SIZE / 8
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#BYTES}}
