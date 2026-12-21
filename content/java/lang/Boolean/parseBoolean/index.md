---
title: parseBoolean()
compat: java.lang.Boolean#parseBoolean
---

# parseBoolean()

```java
public static boolean parseBoolean(String string)
```

## 描述

`parseBoolean(String)` 把字符串参数解析成基本类型 `boolean`：当且仅当字符串非 `null` 且忽略大小写等于 `"true"` 时返回 `true`，否则返回 `false`。它从不抛异常，也不识别其他“真值”写法，例如 `"yes"`、`"1"` 或前后带空格的 `" true "` 都得到 `false`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>包含布尔值表示形式的字符串，可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回基本类型 `boolean`：字符串忽略大小写等于 `"true"` 时返回 `true`；`"false"`、`"yes"`、空串、前后带空白的字符串以及 `null` 都返回 `false`。不抛异常，也不会返回 `Boolean` 对象。

## 示例

**解析为 true**

<!-- doctest java/lang/Boolean/BooleanJob060.java#parseBoolean-true -->
```java
System.out.println("parseBoolean(\"true\")  -> " + Boolean.parseBoolean("true"));
// => parseBoolean("true")  -> true
System.out.println("parseBoolean(\"True\")  -> " + Boolean.parseBoolean("True"));
// => parseBoolean("True")  -> true
System.out.println("parseBoolean(\"TRUE\")  -> " + Boolean.parseBoolean("TRUE"));
// => parseBoolean("TRUE")  -> true
System.out.println("parseBoolean(\"tRuE\")  -> " + Boolean.parseBoolean("tRuE"));
// => parseBoolean("tRuE")  -> true
```
<!-- /doctest -->

**其余情况都解析为 false**

<!-- doctest java/lang/Boolean/BooleanJob060.java#parseBoolean-false -->
```java
System.out.println("parseBoolean(\"false\") -> " + Boolean.parseBoolean("false"));
// => parseBoolean("false") -> false
System.out.println("parseBoolean(\"yes\")   -> " + Boolean.parseBoolean("yes"));
// => parseBoolean("yes")   -> false
System.out.println("parseBoolean(\" true \") -> " + Boolean.parseBoolean(" true "));
// => parseBoolean(" true ") -> false
System.out.println("parseBoolean(null)    -> " + Boolean.parseBoolean(null));
// => parseBoolean(null)    -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Boolean#parseBoolean}}

## 参见

- {{Jref java.lang.Boolean#valueOf}}: 解析并返回 `Boolean` 常量对象
- {{Jref java.lang.Boolean#getBoolean}}: 读取系统属性，而不是解析任意字符串
- [`Boolean`](../index.md): 这个类型的全部成员
