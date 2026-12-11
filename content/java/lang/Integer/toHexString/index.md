---
title: toHexString()
compat: java.lang.Integer#toHexString
---

# toHexString()

静态工具：转**十六进制字符串**。负数按补码全 32 位输出（`-1` → `ffffffff`），没有负号。JDK 1.0.2 起。

```java
public static String toHexString(int i)
```

## 返回值

十六进制文本（小写、无 `0x` 前缀）；负数按补码给满 8 位，**不带负号**。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#hex-string -->
```java
System.out.println("255 的十六进制：" + Integer.toHexString(255));
// => 255 的十六进制：ff
System.out.println("-1 的十六进制是 8 位全 f：" + Integer.toHexString(-1));
// => -1 的十六进制是 8 位全 f：ffffffff
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#toHexString}}
