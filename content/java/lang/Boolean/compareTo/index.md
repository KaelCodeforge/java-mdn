---
title: compareTo()
compat: java.lang.Boolean#compareTo
---

# compareTo()

```java
public int compareTo(Boolean value)
```

## 描述

`compareTo(Boolean)` 把当前 `Boolean` 实例与另一个 `Boolean` 实例比较大小，是 `Comparable<Boolean>` 接口的实现，约定 `false` 小于 `true`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要与之比较的 <code>Boolean</code> 实例，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `int`：

- 两个对象表示相同的布尔值时返回 `0`；
- 当前对象为 `true`、参数为 `false` 时返回正数（`1`）；
- 当前对象为 `false`、参数为 `true` 时返回负数（`-1`）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 参数为 `null` | `NullPointerException` |

## 示例

**比较结果**

<!-- doctest java/lang/Boolean/BooleanJob060.java#compareTo-cases -->
```java
System.out.println("TRUE.compareTo(TRUE)    -> " + Boolean.TRUE.compareTo(Boolean.TRUE));
// => TRUE.compareTo(TRUE)    -> 0
System.out.println("FALSE.compareTo(FALSE)  -> " + Boolean.FALSE.compareTo(Boolean.FALSE));
// => FALSE.compareTo(FALSE)  -> 0
System.out.println("TRUE.compareTo(FALSE)   -> " + Boolean.TRUE.compareTo(Boolean.FALSE));
// => TRUE.compareTo(FALSE)   -> 1
System.out.println("FALSE.compareTo(TRUE)   -> " + Boolean.FALSE.compareTo(Boolean.TRUE));
// => FALSE.compareTo(TRUE)   -> -1
```
<!-- /doctest -->

**参数为 null**

<!-- doctest java/lang/Boolean/BooleanJob060.java#compareTo-null -->
```java
try {
    Boolean.TRUE.compareTo(null);
} catch (NullPointerException e) {
    System.out.println("compareTo(null) 抛: " + e.getClass().getSimpleName());
// => compareTo(null) 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Boolean#compareTo}}

## 参见

- {{Jref java.lang.Boolean#compare}}: 比较两个基本类型 `boolean` 的静态方法
- {{Jref java.lang.Boolean#equals}}: 判断两个 `Boolean` 是否表示相同值
- [`Boolean`](../index.md): 这个类型的全部成员
