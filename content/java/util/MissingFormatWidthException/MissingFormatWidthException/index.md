---
title: MissingFormatWidthException(...)
compat: java.util.MissingFormatWidthException#MissingFormatWidthException
---

# MissingFormatWidthException(...)

```java
public MissingFormatWidthException(String string)
```

## 描述

用缺少宽度的格式说明符构造异常实例。通常由格式化器在格式说明符校验失败时自动创建，也可以自行构造。

构造器保存传入的格式说明符字符串（例如 `%-d`），之后由 `getFormatSpecifier()` 与 `getMessage()` 原样返回；传入 `null` 时构造器直接抛出 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>缺少宽度的格式说明符，例如 <code>%-d</code>、<code>%0d</code>。不能为 <code>null</code>，否则抛出 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/MissingFormatWidthException/MissingFormatWidthExceptionBasics.java#MissingFormatWidthException-ctor -->
```java
String specifier = new String("%-d");
MissingFormatWidthException ctorEx = new MissingFormatWidthException(specifier);
System.out.println("构造后 getFormatSpecifier(): " + ctorEx.getFormatSpecifier());
// => 构造后 getFormatSpecifier(): %-d
System.out.println("构造后 getMessage(): " + ctorEx.getMessage());
// => 构造后 getMessage(): %-d
try {
    new MissingFormatWidthException(null);
} catch (NullPointerException npe) {
    System.out.println("格式说明符为 null 抛: " + npe.getClass().getSimpleName() + "，消息: " + npe.getMessage());
// => 格式说明符为 null 抛: NullPointerException，消息: null
}
```
<!-- /doctest -->

构造时传入一个新建的 `"%-d"` 字符串，`getFormatSpecifier()` 和 `getMessage()` 都返回同样的内容；传 `null` 则被构造器拒绝，抛出 `NullPointerException`。

## 版本兼容性

{{Compat java.util.MissingFormatWidthException#MissingFormatWidthException}}

## 参见

- {{Jref java.util.MissingFormatWidthException#getFormatSpecifier}} —— 读取构造时传入的格式说明符
- {{Jref java.util.MissingFormatWidthException#getMessage}} —— 返回同一个格式说明符作为消息
- [`MissingFormatWidthException`](../index.md) —— 这个类型的全部成员
