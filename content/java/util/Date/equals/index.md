---
title: equals()
compat: java.util.Date#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`Date` 的 **`equals(Object)`** 比较两个日期是否相等。当且仅当参数不为 `null`、是一个 `Date` 对象，并且表示的瞬间与本对象相同（精确到毫秒）时返回 `true`。也就是说，两个 `Date` 相等当且仅当二者的 `getTime()` 返回相同的 `long` 值。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与本对象比较的对象，可以是任意类型，也可以是 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：参数是 `Date` 且毫秒时间值与本对象相同时为 `true`；参数为 `null`、不是 `Date`、或时间值不同时为 `false`。方法不会抛出异常。

## 示例

**按毫秒时间点判等**

<!-- doctest java/util/Date/DateJob035.java#equals-basic -->
```java
Date a = new Date(123456789L);
Date b = new Date(123456789L);
Date c = new Date(123456790L);
System.out.println("a.equals(b) -> " + a.equals(b));
// => a.equals(b) -> true
System.out.println("a.equals(c) -> " + a.equals(c));
// => a.equals(c) -> false
System.out.println("a.equals(null) -> " + a.equals(null));
// => a.equals(null) -> false
System.out.println("a.equals(\"123456789\") -> " + a.equals("123456789"));
// => a.equals("123456789") -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Date#equals}}

## 参见

- {{Jref java.util.Date#hashCode}}：与 `equals` 一致的哈希值
- {{Jref java.util.Date#getTime}}：判等依据的时间值
- {{Jref java.util.Date#compareTo}}：排序比较
- [`Date`](../index.md)：这个类型的全部成员
