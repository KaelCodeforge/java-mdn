---
title: Boolean(...)
compat: java.lang.Boolean#constructors
---

# Boolean(...)

```java
public Boolean(String string)
public Boolean(boolean value)
```

## 描述

`Boolean` 有两个公开构造器：

- `Boolean(boolean value)`：把基本类型 `boolean` 值包装成一个对象。
- `Boolean(String string)`：先用 `parseBoolean` 的规则解析字符串，再把结果包装成对象。

官方 javadoc 提醒：除非确实需要一个全新的实例，否则应优先使用静态工厂 `valueOf`，它通常能带来显著更好的时间和空间性能。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要转换成 <code>Boolean</code> 的字符串。仅当它非 <code>null</code> 且忽略大小写等于 <code>"true"</code> 时得到 <code>true</code>，其余情况（包括 <code>null</code> 和 <code>"yes"</code>）都得到 <code>false</code>。</dd>
<dt><code>value</code></dt>
<dd>要包装的 <code>boolean</code> 值。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**用字符串构造**

`new Boolean("True")` 得到表示 `true` 的对象，`new Boolean("yes")` 和 `new Boolean((String) null)` 得到表示 `false` 的对象；构造器每次都创建新对象，不会复用 `TRUE` 常量：

<!-- doctest java/lang/Boolean/BooleanJob060.java#constructors-String -->
```java
Boolean fromTrue = new Boolean("True");
System.out.println("new Boolean(\"True\") -> " + fromTrue);
// => new Boolean("True") -> true
System.out.println("new Boolean(\"yes\")  -> " + new Boolean("yes"));
// => new Boolean("yes")  -> false
System.out.println("new Boolean((String) null) -> " + new Boolean((String) null));
// => new Boolean((String) null) -> false
System.out.println("与 Boolean.TRUE 同一对象: " + (fromTrue == Boolean.TRUE));
// => 与 Boolean.TRUE 同一对象: false
System.out.println("与 Boolean.TRUE 值相等: " + fromTrue.equals(Boolean.TRUE));
// => 与 Boolean.TRUE 值相等: true
```
<!-- /doctest -->

**用基本类型构造**

<!-- doctest java/lang/Boolean/BooleanJob060.java#constructors-boolean -->
```java
Boolean fromTrue = new Boolean(true);
Boolean fromFalse = new Boolean(false);
System.out.println("new Boolean(true)  -> " + fromTrue);
// => new Boolean(true)  -> true
System.out.println("new Boolean(false) -> " + fromFalse);
// => new Boolean(false) -> false
System.out.println("与 valueOf(true) 同一对象: " + (fromTrue == Boolean.valueOf(true)));
// => 与 valueOf(true) 同一对象: false
System.out.println("与 valueOf(true) 值相等: " + fromTrue.equals(Boolean.valueOf(true)));
// => 与 valueOf(true) 值相等: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Boolean#Boolean-String, java.lang.Boolean#Boolean-boolean}}

## 参见

- {{Jref java.lang.Boolean#valueOf}}：优先使用的静态工厂，返回共享的 `TRUE` / `FALSE` 常量
- {{Jref java.lang.Boolean#parseBoolean}}：只解析字符串、不创建对象
- {{Jref java.lang.Boolean#booleanValue}}：取出包装的基本值
- [`Boolean`](../index.md)：这个类型的全部成员
