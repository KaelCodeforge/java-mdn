---
title: valueOf()
compat: java.lang.Boolean#valueOf
---

# valueOf()

```java
public static Boolean valueOf(String string)
public static Boolean valueOf(boolean value)
```

## 描述

`valueOf` 返回表示指定值的 `Boolean` 实例。`valueOf(boolean)` 在参数为 `true` 时返回 `Boolean.TRUE`，为 `false` 时返回 `Boolean.FALSE`；`valueOf(String)` 按 `parseBoolean` 的规则（非 `null` 且忽略大小写等于 `"true"`）解析字符串，然后同样返回这两个常量之一。官方建议：不需要全新实例时优先使用 `valueOf` 而不是构造器，因为它在时间和空间上通常更高效。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>字符串；仅当非 <code>null</code> 且忽略大小写等于 <code>"true"</code> 时得到 <code>Boolean.TRUE</code>，其余（含 <code>null</code>）得到 <code>Boolean.FALSE</code>。仅 <code>valueOf(String)</code> 接收此参数。</dd>
<dt><code>value</code></dt>
<dd>一个 <code>boolean</code> 值，仅 <code>valueOf(boolean)</code> 接收此参数。</dd>
</dl>

## 返回值

返回 `Boolean`，两个重载都返回共享的常量对象而不是新实例：

- `valueOf(boolean)`：参数为 `true` 时返回 `Boolean.TRUE`，为 `false` 时返回 `Boolean.FALSE`。
- `valueOf(String)`：解析为 `true` 时返回 `Boolean.TRUE`，其余情况（解析失败，包括 `null`）返回 `Boolean.FALSE`，不抛异常。

因此 `Boolean.valueOf(true) == Boolean.TRUE`、`Boolean.valueOf(false) == Boolean.FALSE` 均为 `true`。

## 示例

**包装基本值：返回共享常量**

<!-- doctest java/lang/Boolean/BooleanJob060.java#valueOf-boolean -->
```java
Boolean t = Boolean.valueOf(true);
Boolean f = Boolean.valueOf(false);
System.out.println("valueOf(true)  == Boolean.TRUE:  " + (t == Boolean.TRUE));
// => valueOf(true)  == Boolean.TRUE:  true
System.out.println("valueOf(false) == Boolean.FALSE: " + (f == Boolean.FALSE));
// => valueOf(false) == Boolean.FALSE: true
System.out.println("valueOf(true) 值: " + t + "，valueOf(false) 值: " + f);
// => valueOf(true) 值: true，valueOf(false) 值: false
```
<!-- /doctest -->

**解析字符串：同样返回共享常量**

<!-- doctest java/lang/Boolean/BooleanJob060.java#valueOf-String -->
```java
Boolean t = Boolean.valueOf("true");
Boolean mixed = Boolean.valueOf("TrUe");
Boolean other = Boolean.valueOf("yes");
System.out.println("valueOf(\"true\") == Boolean.TRUE:  " + (t == Boolean.TRUE));
// => valueOf("true") == Boolean.TRUE:  true
System.out.println("valueOf(\"TrUe\") == Boolean.TRUE:  " + (mixed == Boolean.TRUE));
// => valueOf("TrUe") == Boolean.TRUE:  true
System.out.println("valueOf(\"yes\")  == Boolean.FALSE: " + (other == Boolean.FALSE));
// => valueOf("yes")  == Boolean.FALSE: true
System.out.println("valueOf((String) null) == Boolean.FALSE: " + (Boolean.valueOf((String) null) == Boolean.FALSE));
// => valueOf((String) null) == Boolean.FALSE: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Boolean#valueOf-String, java.lang.Boolean#valueOf-boolean}}

## 参见

- {{Jref java.lang.Boolean#parseBoolean}}: 只返回基本类型 `boolean`
- {{Jref java.lang.Boolean#TRUE}}: `true` 的共享实例
- {{Jref java.lang.Boolean#FALSE}}: `false` 的共享实例
- [`Boolean(...)`](../constructors/index.md): 总会创建新对象的构造器
- [`Boolean`](../index.md): 这个类型的全部成员
