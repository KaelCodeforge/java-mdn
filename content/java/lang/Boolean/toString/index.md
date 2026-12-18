---
title: toString()
compat: java.lang.Boolean#toString
---

# toString()

```java
public String toString()
public static String toString(boolean value)
```

## 描述

`toString` 返回布尔值的字符串表示：`true` 对应 `"true"`，`false` 对应 `"false"`。无参实例方法表示当前对象的值（字符串拼接时会被隐式调用），等价于 `Boolean.toString(booleanValue())`；静态重载直接转换指定的基本类型 `boolean`，同样返回 `"true"` 或 `"false"`，结果不加引号。

两个重载对同一个布尔值返回相同内容的字符串。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转换的 <code>boolean</code> 值，仅静态重载接收此参数；无参实例方法转换对象自身保存的值。</dd>
</dl>

## 返回值

返回 `String`：值为 `true` 时返回字符串 `"true"`，否则返回字符串 `"false"`。

## 示例

**实例方法**

<!-- doctest java/lang/Boolean/BooleanJob060.java#toString-instance -->
```java
Boolean t = Boolean.valueOf(true);
Boolean f = new Boolean(false);
System.out.println("t.toString() -> " + t.toString());
// => t.toString() -> true
System.out.println("f.toString() -> " + f.toString());
// => f.toString() -> false
System.out.println("字符串拼接隐式调用: " + f);
// => 字符串拼接隐式调用: false
```
<!-- /doctest -->

**静态重载**

<!-- doctest java/lang/Boolean/BooleanJob060.java#toString-static -->
```java
System.out.println("Boolean.toString(true)  -> " + Boolean.toString(true));
// => Boolean.toString(true)  -> true
System.out.println("Boolean.toString(false) -> " + Boolean.toString(false));
// => Boolean.toString(false) -> false
System.out.println("与实例方法一致: " + Boolean.toString(true).equals(Boolean.TRUE.toString()));
// => 与实例方法一致: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Boolean#toString, java.lang.Boolean#toString-boolean}}

## 参见

- {{Jref java.lang.Boolean#parseBoolean}}: 把字符串转回基本类型 `boolean`
- {{Jref java.lang.Boolean#valueOf}}: 把字符串转成 `Boolean` 对象
- [`Boolean`](../index.md): 这个类型的全部成员
