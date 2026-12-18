---
title: IllegalFormatFlagsException(...)
compat: java.util.IllegalFormatFlagsException#IllegalFormatFlagsException
---

# IllegalFormatFlagsException(...)

```java
public IllegalFormatFlagsException(String string)
```

## 描述

用包含非法组合的格式标志集合构造异常实例。通常由格式化器在解析格式说明符失败时自动创建，也可以直接构造用来携带一组非法的标志。

构造器保存标志字符串，由 `getFlags()` 原样返回；`getMessage()` 把它拼成 `Flags = '<标志>'` 的消息。传入 `null` 时构造器立即抛出 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>包含非法组合的格式标志集合，例如 <code>"+ "</code>、<code>"-0"</code> 或 <code>"#"</code>。不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/IllegalFormatFlagsException/IllegalFormatFlagsBasics.java#IllegalFormatFlagsException-ctor -->
```java
IllegalFormatFlagsException ctorEx = new IllegalFormatFlagsException("+ ");
System.out.println("构造后读取 flags=" + ctorEx.getFlags());
// => 构造后读取 flags=+ 
System.out.println("getMessage(): " + ctorEx.getMessage());
// => getMessage(): Flags = '+ '
try {
    new IllegalFormatFlagsException(null);
} catch (NullPointerException npe) {
    System.out.println("flags 为 null 抛: " + npe.getClass().getSimpleName());
// => flags 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

构造后 `getFlags()` 返回 `+ `，`getMessage()` 返回 `Flags = '+ '`；传入 `null` 抛出 `NullPointerException`。

## 版本兼容性

{{Compat java.util.IllegalFormatFlagsException#IllegalFormatFlagsException}}

## 参见

- {{Jref java.util.IllegalFormatFlagsException#getFlags}} —— 读取构造时传入的标志集合
- {{Jref java.util.IllegalFormatFlagsException#getMessage}} —— 把标志集合拼成诊断消息
- [`IllegalFormatFlagsException`](../index.md) —— 这个类型的全部成员
