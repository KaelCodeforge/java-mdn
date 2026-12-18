---
title: UnknownFormatConversionException(...)
compat: java.util.UnknownFormatConversionException#UnknownFormatConversionException
---

# UnknownFormatConversionException(...)

```java
public UnknownFormatConversionException(String string)
```

## 描述

用未知的转换符构造异常实例。通常由格式化器在格式说明符含不支持的转换符时自动创建。

构造器保存传入的转换符字符串（例如 `q`、`5`、`tq`），之后由 `getConversion()` 返回，并由 `getMessage()` 拼进 `Conversion = '<转换符>'` 的诊断消息；传入 `null` 时构造器直接抛出 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>无法识别的转换符，例如 <code>q</code>；日期时间转换符后缀非法时为 <code>tq</code> 这种两字符形式。不能为 <code>null</code>，否则抛出 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/UnknownFormatConversionException/UnknownFormatConversionBasics.java#UnknownFormatConversionException-ctor -->
```java
String conversion = new String("q");
UnknownFormatConversionException ctorEx = new UnknownFormatConversionException(conversion);
System.out.println("构造后 getConversion(): " + ctorEx.getConversion());
// => 构造后 getConversion(): q
System.out.println("构造后 getMessage(): " + ctorEx.getMessage());
// => 构造后 getMessage(): Conversion = 'q'
try {
    new UnknownFormatConversionException(null);
} catch (NullPointerException npe) {
    System.out.println("转换符为 null 抛: " + npe.getClass().getSimpleName() + "，消息: " + npe.getMessage());
// => 转换符为 null 抛: NullPointerException，消息: null
}
```
<!-- /doctest -->

构造后 `getConversion()` 返回传入的 `q`，`getMessage()` 给出 `Conversion = 'q'`；转换符为 `null` 时构造器直接抛出 `NullPointerException`。

## 版本兼容性

{{Compat java.util.UnknownFormatConversionException#UnknownFormatConversionException}}

## 参见

- {{Jref java.util.UnknownFormatConversionException#getConversion}} —— 读取未知转换符
- {{Jref java.util.UnknownFormatConversionException#getMessage}} —— 把转换符拼成诊断消息
- [`UnknownFormatConversionException`](../index.md) —— 这个类型的全部成员
