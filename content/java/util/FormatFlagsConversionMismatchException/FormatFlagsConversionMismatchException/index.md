---
title: FormatFlagsConversionMismatchException(...)
compat: java.util.FormatFlagsConversionMismatchException#FormatFlagsConversionMismatchException
---

# FormatFlagsConversionMismatchException(...)

```java
public FormatFlagsConversionMismatchException(String string, char character)
```

## 描述

用指定的标志字符串和转换符构造一个异常实例。通常不需要自己构造：向 `String.format` 或 `Formatter` 传入不匹配的标志与转换符时，格式化器会自动抛出携带这两个信息的异常。

构造器把两个参数原样保存：`string` 存作标志，`character` 存作转换符，之后分别由 `getFlags()` 和 `getConversion()` 返回。`string` 为 `null` 时构造器直接抛出 `NullPointerException`；`getMessage()` 则会把两者拼成 `Conversion = 转换符, Flags = 标志` 的形式。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>不兼容的标志（flag）字符串，例如 <code>"+"</code>、<code>"#"</code>、<code>"0"</code>、<code>","</code> 或空格 <code>" "</code>。不能为 <code>null</code>。</dd>
<dt><code>character</code></dt>
<dd>与上述标志不兼容的转换符，例如 <code>'s'</code>、<code>'d'</code>、<code>'x'</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 标志字符串 `string` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/FormatFlagsConversionMismatchException/FormatFlagsBasics.java#FormatFlagsConversionMismatchException-ctor -->
```java
String flags = new String("+");
FormatFlagsConversionMismatchException ctorEx = new FormatFlagsConversionMismatchException(flags, 's');
System.out.println("构造后读取 flags=" + ctorEx.getFlags() + "，conversion=" + ctorEx.getConversion());
// => 构造后读取 flags=+，conversion=s
System.out.println("getMessage(): " + ctorEx.getMessage());
// => getMessage(): Conversion = s, Flags = +
try {
    new FormatFlagsConversionMismatchException(null, 's');
} catch (NullPointerException npe) {
    System.out.println("标志为 null 抛: " + npe.getClass().getSimpleName());
// => 标志为 null 抛: NullPointerException
}
```
<!-- /doctest -->

构造后 `getFlags()` 与 `getConversion()` 返回的正是传入的标志 `+` 和转换符 `s`，`getMessage()` 立刻可以给出 `Conversion = s, Flags = +`；传入 `null` 标志则触发 `NullPointerException`。

## 版本兼容性

{{Compat java.util.FormatFlagsConversionMismatchException#FormatFlagsConversionMismatchException}}

## 参见

- {{Jref java.util.FormatFlagsConversionMismatchException#getFlags}} —— 读取构造时传入的标志
- {{Jref java.util.FormatFlagsConversionMismatchException#getConversion}} —— 读取构造时传入的转换符
- {{Jref java.util.FormatFlagsConversionMismatchException#getMessage}} —— 把两者拼成诊断消息
- [`FormatFlagsConversionMismatchException`](../index.md) —— 这个类型的全部成员
