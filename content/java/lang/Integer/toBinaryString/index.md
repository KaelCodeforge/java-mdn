---
title: toBinaryString()
compat: java.lang.Integer#toBinaryString
---

# toBinaryString()

静态工具：转**二进制字符串**，不带前缀、不看符号——负数直接是 32 位补码全貌。JDK 1.0.2 起。

```java
public static String toBinaryString(int i)
```

## 返回值

无符号二进制文本，最高位的 0 略去（正数通常不满 32 位）。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#binary-string -->
```java
System.out.println("5 的二进制：" + Integer.toBinaryString(5));
// => 5 的二进制：101
System.out.println("-1 的二进制正好 32 位：" + Integer.toBinaryString(-1).length());
// => -1 的二进制正好 32 位：32
```
<!-- /doctest -->

**参见**：[toHexString()](../toHexString/) / [toOctalString()](../toOctalString/) —— 同族，进制不同；[toString(int, int)](../toString/) —— 要符号时用它

## 版本兼容性

{{Compat java.lang.Integer#toBinaryString}}
