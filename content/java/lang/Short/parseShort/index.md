---
title: parseShort()
compat: java.lang.Short#parseShort
---

# parseShort()

```java
public static short parseShort(String string)
public static short parseShort(String string, int radix)
```

## 描述

`Short` 的静态方法 **`parseShort`** 把字符串解析为有符号的 `short`：单参数版本按十进制，双参数版本按指定进制；单参数版本等价于以进制 10 调用双参数版本。

字符串除第一个字符可以是 ASCII 的 `-` 或 `+`（且此时字符串长度必须大于 1）外，其余字符都必须是该进制下的有效数字，否则抛出 `NumberFormatException`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>包含 <code>short</code> 文本表示的字符串。</dd>
<dt><code>radix</code></dt>
<dd>解析 <code>string</code> 时使用的进制，合法范围为 <code>Character.MIN_RADIX</code>（2）到 <code>Character.MAX_RADIX</code>（36），仅双参数重载使用。</dd>
</dl>

## 返回值

返回解析得到的 `short` 值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 为 `null` 或长度为 0 | `NumberFormatException` |
| `radix` 小于 `Character.MIN_RADIX` 或大于 `Character.MAX_RADIX` | `NumberFormatException` |
| `string` 含非该进制的数字字符（仅首字符可为 `+` 或 `-`） | `NumberFormatException` |
| 字符串表示的数值超出 `short` 范围（`-32768` 到 `32767`） | `NumberFormatException` |

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#parseShort-basic -->
```java
System.out.println("parseShort(\"123\") = " + Short.parseShort("123"));
// => parseShort("123") = 123
System.out.println("parseShort(\"-32768\") = " + Short.parseShort("-32768"));
// => parseShort("-32768") = -32768
System.out.println("parseShort(\"+12\") = " + Short.parseShort("+12"));
// => parseShort("+12") = 12
System.out.println("parseShort(\"7fff\", 16) = " + Short.parseShort("7fff", 16));
// => parseShort("7fff", 16) = 32767
System.out.println("parseShort(\"77777\", 8) = " + Short.parseShort("77777", 8));
// => parseShort("77777", 8) = 32767
System.out.println("parseShort(\"1010\", 2) = " + Short.parseShort("1010", 2));
// => parseShort("1010", 2) = 10
try {
    Short.parseShort("32768");
} catch (NumberFormatException e) {
    System.out.println("parseShort(\"32768\") -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => parseShort("32768") -> NumberFormatException: Value out of range. Value:"32768" Radix:10
}
try {
    Short.parseShort("12a");
} catch (NumberFormatException e) {
    System.out.println("parseShort(\"12a\") -> " + e.getClass().getSimpleName());
// => parseShort("12a") -> NumberFormatException
}
try {
    Short.parseShort("");
} catch (NumberFormatException e) {
    System.out.println("parseShort(\"\") -> " + e.getClass().getSimpleName());
// => parseShort("") -> NumberFormatException
}
try {
    Short.parseShort("10", 1);
} catch (NumberFormatException e) {
    System.out.println("parseShort(\"10\", 1) -> " + e.getClass().getSimpleName());
// => parseShort("10", 1) -> NumberFormatException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#parseShort-String, java.lang.Short#parseShort-String-int}}

## 参见

- {{Jref java.lang.Short#decode}} —— 自动识别进制前缀并返回 `Short` 对象
- {{Jref java.lang.Short#valueOf}} —— 解析并装箱的入口
- {{Jref java.lang.Short#toString}} —— 反向转换
- [`Short`](../index.md) —— 这个类型的全部成员
