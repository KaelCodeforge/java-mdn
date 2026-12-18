---
title: equals()
compat: java.lang.Boolean#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`equals(Object)` 判断当前 `Boolean` 对象与指定对象是否表示相同的布尔值：当且仅当参数非 `null`、是 `Boolean` 对象且两者的 `booleanValue()` 相等时返回 `true`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与之比较的对象，可以是任意类型，包括 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：

- 参数是 `Boolean` 且表示的布尔值相同，返回 `true`（不要求是同一个对象，例如 `new Boolean(true)` 与 `Boolean.TRUE` 相等）；
- 参数是 `null`、字符串 `"true"`、数字等非 `Boolean` 对象，或表示相反的布尔值，均返回 `false`，不抛异常。

## 示例

**相同值与不同值**

<!-- doctest java/lang/Boolean/BooleanJob060.java#equals-same-different -->
```java
Boolean t1 = new Boolean(true);
Boolean t2 = Boolean.valueOf(true);
System.out.println("true 与 true 相等: " + t1.equals(t2));
// => true 与 true 相等: true
System.out.println("true 与 false 相等: " + t2.equals(Boolean.FALSE));
// => true 与 false 相等: false
System.out.println("TRUE.equals(TRUE): " + Boolean.TRUE.equals(Boolean.TRUE));
// => TRUE.equals(TRUE): true
```
<!-- /doctest -->

**null 与其他类型**

<!-- doctest java/lang/Boolean/BooleanJob060.java#equals-null-other -->
```java
System.out.println("TRUE.equals(null): " + Boolean.TRUE.equals(null));
// => TRUE.equals(null): false
System.out.println("TRUE.equals(\"true\"): " + Boolean.TRUE.equals("true"));
// => TRUE.equals("true"): false
System.out.println("FALSE.equals(Boolean.valueOf(false)): " + Boolean.FALSE.equals(Boolean.valueOf(false)));
// => FALSE.equals(Boolean.valueOf(false)): true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Boolean#equals}}

## 参见

- {{Jref java.lang.Boolean#compareTo}}: 不仅判等，还能比较出 `false` 与 `true` 的先后
- {{Jref java.lang.Boolean#hashCode}}: 与 `equals` 配套的哈希值
- [`Boolean`](../index.md): 这个类型的全部成员
