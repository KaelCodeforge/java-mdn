---
title: SIZE
compat: java.lang.Integer#SIZE
---

# SIZE

常量：`int` 的二进制位数，恒为 `32`。JDK 1.5 起提供，比 `BYTES` 早一个版本。

```java
public static final int SIZE
```

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#field-size -->
```java
System.out.println("SIZE = " + Integer.SIZE);
// => SIZE = 32
System.out.println("MAX_VALUE 的二进制正好 31 位：" + Integer.toBinaryString(Integer.MAX_VALUE).length());
// => MAX_VALUE 的二进制正好 31 位：31
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#SIZE}}
