---
title: MissingFormatArgumentException(...)
compat: java.util.MissingFormatArgumentException#MissingFormatArgumentException
---

# MissingFormatArgumentException(...)

```java
public MissingFormatArgumentException(String string)
```

## 描述

用未被匹配的格式说明符构造异常实例。通常由格式化器在找不到与格式说明符对应的参数时自动创建，也可以直接构造用来携带一个缺失参数的说明符。

构造器保存格式说明符字符串，由 `getFormatSpecifier()` 原样返回；`getMessage()` 把它拼成 `Format specifier '<说明符>'` 的消息。传入 `null` 时构造器立即抛出 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>没有对应参数的格式说明符，例如 <code>"%s"</code> 或带索引的 <code>"%2$s"</code>。不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/MissingFormatArgumentException/MissingFormatArgumentBasics.java#MissingFormatArgumentException-ctor -->
```java
MissingFormatArgumentException ctorEx = new MissingFormatArgumentException("%d");
System.out.println("构造后读取 formatSpecifier=" + ctorEx.getFormatSpecifier());
// => 构造后读取 formatSpecifier=%d
System.out.println("getMessage(): " + ctorEx.getMessage());
// => getMessage(): Format specifier '%d'
try {
    new MissingFormatArgumentException(null);
} catch (NullPointerException npe) {
    System.out.println("formatSpecifier 为 null 抛: " + npe.getClass().getSimpleName());
// => formatSpecifier 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

构造后 `getFormatSpecifier()` 返回 `%d`，`getMessage()` 返回 `Format specifier '%d'`；传入 `null` 抛出 `NullPointerException`。

## 版本兼容性

{{Compat java.util.MissingFormatArgumentException#MissingFormatArgumentException}}

## 参见

- {{Jref java.util.MissingFormatArgumentException#getFormatSpecifier}} —— 读取构造时传入的格式说明符
- {{Jref java.util.MissingFormatArgumentException#getMessage}} —— 把说明符拼成诊断消息
- [`MissingFormatArgumentException`](../index.md) —— 这个类型的全部成员
