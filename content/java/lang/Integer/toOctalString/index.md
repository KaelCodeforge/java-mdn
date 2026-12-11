---
title: toOctalString()
compat: java.lang.Integer#toOctalString
---

# toOctalString()

静态工具：转**八进制字符串**。负数同样按补码全 32 位输出（`-1` → 37777777777）。JDK 1.0.2 起。

```java
public static String toOctalString(int i)
```

## 返回值

八进制文本；负数按补码给满 11 位，**不带负号**。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#octal-string -->
```java
System.out.println("255 的八进制：" + Integer.toOctalString(255));
// => 255 的八进制：377
System.out.println("-1 的八进制：" + Integer.toOctalString(-1));
// => -1 的八进制：37777777777
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#toOctalString}}
