---
title: String.equals()
compat: java.lang.String#equals
---

# String.equals()

`String` 的 **`equals()`** 方法比较本字符串与指定对象的**内容**是否完全相同：大小写敏感，逐字符一致才返回 `true`。

## 语法

```java
public boolean equals(Object anObject)
```

### 参数

<dl class="api-list">
<dt><code>anObject</code></dt>
<dd>与本字符串比较的对象。可以为 <code>null</code>，也可以是任意类型——不是 <code>String</code> 一律返回 <code>false</code>。</dd>
</dl>

### 返回值

内容完全相同返回 `true`，否则返回 `false`。方法不抛任何异常，任何参数都能安全传入。

## 描述

`equals` 与 `==` 是两件事：`==` 比较引用地址，两个内容一样的字符串只要不是同一个对象就是 `false`；`equals` 比较字符序列。**字符串比较永远用 `equals`**，唯一例外是你确实想问"是不是同一个对象"（比如判断有没有走字符串池）。

几个容易踩的点：

- **大小写敏感**。`"abc".equals("ABC")` 是 `false`，忽略大小写用 {{Jref java.lang.String#equalsIgnoreCase}}。
- **参数类型是 `Object`**。可以拿任意对象来比，非字符串不会抛 `ClassCastException`，直接 `false`。
- **不要用 `equals` 排序**。需要比大小（放进 `TreeMap`、排序）用 {{Jref java.lang.String#compareTo}}，它返回差值而不是布尔。
- **和 `hashCode` 的契约**。重写 `equals` 就必须重写 `hashCode`，`String` 是标准示范：内容相同的两个实例哈希值一定相同，所以能安全地当 `HashMap` 的键。

## 示例

### 基本比较，以及和 == 的区别

<!-- doctest java/lang/String/Equals.java#basic -->
```java
String a = "hello";
String b = "hel" + "lo";
System.out.println("a == b            -> " + (a == b));
// => a == b            -> true
System.out.println("a.equals(b)       -> " + a.equals(b));
// => a.equals(b)       -> true
System.out.println("a.equals(\"HELLO\") -> " + a.equals("HELLO"));
// => a.equals("HELLO") -> false
```
<!-- /doctest -->

### 与非字符串对象比较

<!-- doctest java/lang/String/Equals.java#not-a-string -->
```java
String c = new StringBuilder("hel").append("lo").toString();
System.out.println("c == a            -> " + (c == a));
// => c == a            -> false
System.out.println("c.equals(a)       -> " + c.equals(a));
// => c.equals(a)       -> true
```
<!-- /doctest -->

### 参数为 null

<!-- doctest java/lang/String/Equals.java#null -->
```java
System.out.println("a.equals(null)    -> " + a.equals(null));
// => a.equals(null)    -> false
System.out.println("Objects.equals(null, \"x\") -> " + java.util.Objects.equals(null, "x"));
// => Objects.equals(null, "x") -> false
```
<!-- /doctest -->

### 与 equalsIgnoreCase 对比

<!-- doctest java/lang/String/Equals.java#ignore-case -->
```java
System.out.println("\"Hello\".equalsIgnoreCase(\"HELLO\") -> "
// => "Hello".equalsIgnoreCase("HELLO") -> true
        + "Hello".equalsIgnoreCase("HELLO"));
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#equals}}

## 参见

- {{Jref java.lang.String#equalsIgnoreCase}} —— 不区分大小写的版本
- {{Jref java.lang.String#compareTo}} —— 排序、比较大小
- {{Jref java.lang.String#hashCode}} —— 与 `equals` 配套的哈希
- {{Jref java.lang.String#intern}} —— 想用 `==` 比较时的前提
