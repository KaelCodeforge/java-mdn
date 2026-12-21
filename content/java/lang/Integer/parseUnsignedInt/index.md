---
title: parseUnsignedInt()
compat: java.lang.Integer#parseUnsignedInt
---

# parseUnsignedInt()

```java
public static int parseUnsignedInt(String string) throws NumberFormatException
public static int parseUnsignedInt(String string, int radix) throws NumberFormatException
```

## 描述

把字符串**当 32 位无符号数**解析，两个重载。文本范围因此扩到 `4294967295`，返回值仍是普通 `int`；`4294967295` 的位模式正好就是 `-1`。超出无符号范围抛 `NumberFormatException`。

## 返回值

解析出的 `int`——按无符号解释，`4294967295` 的返回值和 `-1` 位模式相同。

## 示例

<!-- doctest java/lang/Integer/IntegerParse.java#parse-unsigned -->
```java
System.out.println("parseUnsignedInt(\"4294967295\") = " + Integer.parseUnsignedInt("4294967295"));
// => parseUnsignedInt("4294967295") = -1
System.out.println("它的位模式和 -1 完全一样：" + (Integer.parseUnsignedInt("4294967295") == -1));
// => 它的位模式和 -1 完全一样：true
System.out.println("按 16 进制解析 ffffffff = " + Integer.parseUnsignedInt("ffffffff", 16));
// => 按 16 进制解析 ffffffff = -1
try {
    Integer.parseUnsignedInt("4294967296");
} catch (NumberFormatException e) {
    System.out.println("4294967296 超出 32 位无符号范围，抛 NumberFormatException");
// => 4294967296 超出 32 位无符号范围，抛 NumberFormatException
}
```
<!-- /doctest -->

**参见**：[toUnsignedLong()](../toUnsignedLong/) —— 要「看到」真正的无符号值，先转 `long`

## 版本兼容性

{{Compat java.lang.Integer#parseUnsignedInt-String, java.lang.Integer#parseUnsignedInt-String-int}}
