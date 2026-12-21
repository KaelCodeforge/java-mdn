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

`Integer` 把字符串**当 32 位无符号数**解析，两个重载。

单参数重载把字符串参数解析为无符号十进制整数。字符串中的字符必须全部是十进制数字，但第一个字符可以是 ASCII 加号 `'+'`（`\u005Cu002B`）。得到的整数值与把该参数和基数 10 作为参数传给双参数重载 `parseUnsignedInt(String, int)` 时完全相同。

双参数重载按第二个参数指定的基数把字符串参数解析为无符号整数。无符号整数会把通常与负数关联的值映射为大于 `MAX_VALUE` 的正数。字符串中的字符必须全部是指定基数的数字（由 `Character.digit(char, int)` 是否返回非负值决定），但第一个字符可以是 ASCII 加号 `'+'`（`\u005Cu002B`）。

两个重载的文本范围因此扩到 `4294967295`，返回值仍是普通 `int`；`4294967295` 的位模式正好就是 `-1`。超出无符号范围抛 `NumberFormatException`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要解析的 <code>String</code>：单参数重载为十进制无符号 <code>int</code> 的表示，双参数重载为指定基数下的无符号整数表示。</dd>
<dt><code>radix</code></dt>
<dd>解析 <code>string</code> 时使用的基数。</dd>
</dl>

## 返回值

返回解析出的 `int`：单参数重载返回参数按十进制表示的无符号整数值；双参数重载返回字符串参数按指定基数表示的整数。按无符号解释时，`4294967295` 的返回值和 `-1` 位模式相同。

## 异常

以下任一情况会抛出 `NumberFormatException`：

- 第一个参数 `string` 为 `null`，或是长度为零的字符串；
- 基数 `radix` 小于 `Character.MIN_RADIX` 或大于 `Character.MAX_RADIX`；
- 字符串中的任一字符不是指定基数的数字，但首字符可以是加号 `'+'`，前提是字符串长度大于 1；
- 字符串表示的值大于最大的无符号 `int`，即 2<sup>32</sup>-1；
- 单参数重载中，字符串不包含可解析的无符号整数。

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
