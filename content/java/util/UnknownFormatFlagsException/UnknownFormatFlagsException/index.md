---
title: UnknownFormatFlagsException(...)
compat: java.util.UnknownFormatFlagsException#UnknownFormatFlagsException
---

# UnknownFormatFlagsException(...)

```java
public UnknownFormatFlagsException(String string)
```

## 描述

用含有未知标志的标志字符串构造异常实例。

构造器保存传入的标志字符串，之后由 `getFlags()` 原样返回；`getMessage()` 返回 `Flags = <标志>`。传入 `null` 时构造器直接抛出 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>包含未知标志的格式标志集合，例如 <code>!</code> 或 <code>!?</code>。不能为 <code>null</code>，否则抛出 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/UnknownFormatFlagsException/UnknownFormatFlagsBasics.java#UnknownFormatFlagsException-ctor -->
```java
String flags = new String("!?");
UnknownFormatFlagsException ctorEx = new UnknownFormatFlagsException(flags);
System.out.println("构造后 getFlags(): [" + ctorEx.getFlags() + "]");
// => 构造后 getFlags(): [!?]
System.out.println("构造后 getMessage(): " + ctorEx.getMessage());
// => 构造后 getMessage(): Flags = !?
try {
    new UnknownFormatFlagsException(null);
} catch (NullPointerException npe) {
    System.out.println("标志为 null 抛: " + npe.getClass().getSimpleName() + "，消息: " + npe.getMessage());
// => 标志为 null 抛: NullPointerException，消息: null
}
```
<!-- /doctest -->

构造后 `getFlags()` 返回传入的 `!?`，`getMessage()` 返回 `Flags = !?`；标志为 `null` 时构造器直接抛出 `NullPointerException`。

## 版本兼容性

{{Compat java.util.UnknownFormatFlagsException#UnknownFormatFlagsException}}

## 参见

- {{Jref java.util.UnknownFormatFlagsException#getFlags}} —— 读取标志集合
- {{Jref java.util.UnknownFormatFlagsException#getMessage}} —— 把标志拼成诊断消息
- [`UnknownFormatFlagsException`](../index.md) —— 这个类型的全部成员
