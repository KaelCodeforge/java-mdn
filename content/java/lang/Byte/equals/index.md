---
title: equals()
compat: java.lang.Byte#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`Byte` 的实例方法 **`equals(Object)`** 比较当前对象与指定对象是否相等：当且仅当参数不为 `null`、是 `Byte` 对象且包装的 `byte` 值相同时返回 `true`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要比较的另一个对象。</dd>
</dl>

## 返回值

返回 `boolean`：参数是数值相同的 `Byte` 时返回 `true`，否则返回 `false`。参数为 `null` 或不是 `Byte`（即使数值相同，如 `Short`、`Integer`、字符串）都返回 `false`，不会抛异常。比较两个包装对象请用 `equals`，不要用 `==`。

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#equals-basic -->
```java
Byte a = new Byte((byte) 5);
Byte b = new Byte((byte) 5);
Byte c = new Byte((byte) 6);
System.out.println("a.equals(b) = " + a.equals(b));
// => a.equals(b) = true
System.out.println("a.equals(c) = " + a.equals(c));
// => a.equals(c) = false
System.out.println("a.equals(null) = " + a.equals(null));
// => a.equals(null) = false
System.out.println("a.equals(Short.valueOf((short) 5)) = " + a.equals(Short.valueOf((short) 5)));
// => a.equals(Short.valueOf((short) 5)) = false
System.out.println("a.equals(\"5\") = " + a.equals("5"));
// => a.equals("5") = false
System.out.println("a == b: " + (a == b));
// => a == b: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#equals}}

## 参见

- {{Jref java.lang.Byte#hashCode}} —— 与 `equals` 配套的哈希值
- {{Jref java.lang.Byte#compare}} —— 比较大小
- [`Byte`](../index.md) —— 这个类型的全部成员
