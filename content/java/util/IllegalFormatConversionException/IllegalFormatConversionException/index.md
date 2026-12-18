---
title: IllegalFormatConversionException(...)
compat: java.util.IllegalFormatConversionException#IllegalFormatConversionException
---

# IllegalFormatConversionException(...)

```java
public IllegalFormatConversionException(char character, Class<?> argumentClass)
```

## 描述

用不兼容的转换符和该参数的实际类型构造异常实例。通常由格式化器在格式化失败时自动创建，不需要自己构造。

构造器保存转换符字符 `character` 与参数类 `argumentClass`，分别由 `getConversion()`、`getArgumentClass()` 返回；`getMessage()` 会把它们拼成 `转换符 != 参数类型名` 的消息。`argumentClass` 为 `null` 时构造器直接抛出 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>不适用于该参数的转换符，例如 <code>'d'</code>、<code>'f'</code>、<code>'c'</code>。</dd>
<dt><code>argumentClass</code></dt>
<dd>与转换符不匹配的参数的实际类型（<code>Class</code> 对象），例如 <code>String.class</code>、<code>Integer.class</code>。不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `argumentClass` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/IllegalFormatConversionException/IllegalFormatConversionBasics.java#IllegalFormatConversionException-ctor -->
```java
IllegalFormatConversionException ctorEx = new IllegalFormatConversionException('d', String.class);
System.out.println("构造后读取 conversion=" + ctorEx.getConversion() + "，argumentClass=" + ctorEx.getArgumentClass().getName());
// => 构造后读取 conversion=d，argumentClass=java.lang.String
System.out.println("getMessage(): " + ctorEx.getMessage());
// => getMessage(): d != java.lang.String
try {
    new IllegalFormatConversionException('d', null);
} catch (NullPointerException npe) {
    System.out.println("argumentClass 为 null 抛: " + npe.getClass().getSimpleName());
// => argumentClass 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

构造后 `getConversion()` 返回 `d`、`getArgumentClass()` 返回 `String.class`，`getMessage()` 给出 `d != java.lang.String`；传入 `null` 作为参数类则触发 `NullPointerException`。

## 版本兼容性

{{Compat java.util.IllegalFormatConversionException#IllegalFormatConversionException}}

## 参见

- {{Jref java.util.IllegalFormatConversionException#getConversion}} —— 读取构造时传入的转换符
- {{Jref java.util.IllegalFormatConversionException#getArgumentClass}} —— 读取构造时传入的参数类
- {{Jref java.util.IllegalFormatConversionException#getMessage}} —— 把两者拼成诊断消息
- [`IllegalFormatConversionException`](../index.md) —— 这个类型的全部成员
