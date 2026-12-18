---
title: from()
compat: java.util.Date#from
---

# from()

```java
public static Date from(java.time.Instant instant)
```

## 描述

`Date.from(Instant)` 从 `Instant` 对象得到对应的 `Date` 实例。`Instant` 的精度是纳秒，而 `Date` 的精度是毫秒，所以转换会截断多余的精度信息，效果相当于把纳秒数做一次除以一百万的整数除法。`Instant` 能表示的时间线范围比 `Date` 更广，超出 `Date` 范围时会抛异常。

## 参数

<dl class="api-list">
<dt><code>instant</code></dt>
<dd>要转换的时间点，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回一个 `Date`，表示与参数 `instant` 相同的时间线位置，毫秒以下的部分被截断。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `instant` 为 `null` | `NullPointerException` |
| `instant` 超出 `Date` 能表示的毫秒范围 | `IllegalArgumentException` |

## 示例

**毫秒截断与异常**

<!-- doctest java/util/Date/DateJob035.java#from-basic -->
```java
Date converted = Date.from(Instant.ofEpochMilli(1_234_567_890_123L));
System.out.println("Date.from(1234567890123ms).getTime() -> " + converted.getTime());
// => Date.from(1234567890123ms).getTime() -> 1234567890123
Date truncated = Date.from(Instant.ofEpochSecond(1L, 123_456_789L));
System.out.println("1s + 123456789ns 截断后 -> " + truncated.getTime() + " ms");
// => 1s + 123456789ns 截断后 -> 1123 ms
Date exact = Date.from(Instant.ofEpochSecond(1L, 999_000_000L));
System.out.println("1s + 999000000ns -> " + exact.getTime() + " ms");
// => 1s + 999000000ns -> 1999 ms
try {
    Date.from(null);
} catch (NullPointerException ex) {
    System.out.println("Date.from(null) -> " + ex.getClass().getName());
// => Date.from(null) -> java.lang.NullPointerException
}
try {
    Date.from(Instant.MAX);
} catch (IllegalArgumentException ex) {
    System.out.println("Date.from(Instant.MAX) -> " + ex.getClass().getName()
            + "，原因 " + ex.getCause().getClass().getSimpleName());
// => Date.from(Instant.MAX) -> java.lang.IllegalArgumentException，原因 ArithmeticException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#from}}

## 参见

- {{Jref java.util.Date#toInstant}}：反方向转换
- {{Jref java.util.Date#getTime}}：得到相同的毫秒值
- [`Date`](../index.md)：这个类型的全部成员
