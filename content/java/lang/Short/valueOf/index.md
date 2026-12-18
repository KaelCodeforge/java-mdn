---
title: valueOf()
compat: java.lang.Short#valueOf
---

# valueOf()

`Short` 的 **`valueOf`** 有三个重载：`valueOf(String)` 把十进制字符串解析成 `Short`，`valueOf(String, int)` 按指定进制解析字符串，`valueOf(short)` 把 `short` 基本类型装箱成 `Short`。

```java
public static Short valueOf(String string)
public static Short valueOf(String string, int radix)
public static Short valueOf(short value)
```

两个字符串重载的行为与 `Short.parseShort` 完全一致：第一个参数按有符号 `short` 解析（允许前导 `+` 或 `-`），解析范围是 -32768 到 32767，越界或含有非法字符都会抛 `NumberFormatException`。按 `radix` 解析时，进制必须在 2 到 36 之间。返回值等价于 `new Short(Short.parseShort(s))` 或 `new Short(Short.parseShort(s, radix))`。

单参数的 `valueOf(short)` 是装箱的首选写法，通常应优先于构造器 `new Short(short)`：它会把 -128 到 127 之间的值缓存起来，同一个值反复装箱得到的是同一个对象，省空间也省时间。范围外的值不保证复用缓存对象，但相等性用 `equals` 判断始终成立。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要解析的字符串，表示一个有符号的 <code>short</code> 数值；允许前导的 <code>+</code> 或 <code>-</code>。</dd>
<dt><code>radix</code></dt>
<dd>解析 <code>string</code> 时使用的进制，合法范围是 2 到 36。</dd>
<dt><code>value</code></dt>
<dd>要装箱的 <code>short</code> 基本类型值。</dd>
</dl>

## 返回值

`valueOf(String)` 返回一个表示该十进制字符串数值的 `Short` 对象；`valueOf(String, int)` 返回一个表示该字符串在指定进制下数值的 `Short` 对象。两者都等价于先调用 `Short.parseShort` 再用结果构造 `Short`。

`valueOf(short)` 返回表示该 `short` 值的 `Short` 实例。值在 -128 到 127（含两端）之间时，多次调用返回缓存中的同一个对象；范围外的值不保证是同一个对象，需要比较数值时请用 `equals` 或 `compareTo`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 字符串不包含可解析的 `short`（含非法字符、越界或为 `null`） | `NumberFormatException` |
| `radix` 不在 2 到 36 之间 | `NumberFormatException` |

## 示例

**按十进制解析字符串**

<!-- doctest java/lang/Short/ShortValueOfJob047.java#valueOf-string-basic -->
```java
Short a = Short.valueOf("123");
Short b = Short.valueOf("-32768");
Short c = Short.valueOf("+45");
Short d = Short.valueOf("007");
System.out.println("Short.valueOf(\"123\")    -> " + a);
// => Short.valueOf("123")    -> 123
System.out.println("Short.valueOf(\"-32768\") -> " + b);
// => Short.valueOf("-32768") -> -32768
System.out.println("Short.valueOf(\"+45\")    -> " + c);
// => Short.valueOf("+45")    -> 45
System.out.println("Short.valueOf(\"007\")    -> " + d + "（按十进制解析，前导零不改变进制）");
// => Short.valueOf("007")    -> 7（按十进制解析，前导零不改变进制）
System.out.println("等于 new Short(\"123\")    -> " + a.equals(new Short("123")));
// => 等于 new Short("123")    -> true
```
<!-- /doctest -->

**按指定进制解析**

<!-- doctest java/lang/Short/ShortValueOfJob047.java#valueOf-radix-basic -->
```java
System.out.println("Short.valueOf(\"7fff\", 16) -> " + Short.valueOf("7fff", 16));
// => Short.valueOf("7fff", 16) -> 32767
System.out.println("Short.valueOf(\"1000\", 16) -> " + Short.valueOf("1000", 16));
// => Short.valueOf("1000", 16) -> 4096
System.out.println("Short.valueOf(\"777\", 8)   -> " + Short.valueOf("777", 8));
// => Short.valueOf("777", 8)   -> 511
System.out.println("Short.valueOf(\"-101\", 2)  -> " + Short.valueOf("-101", 2));
// => Short.valueOf("-101", 2)  -> -5
System.out.println("十六进制的 -1           -> " + Short.valueOf("-1", 16));
// => 十六进制的 -1           -> -1
```
<!-- /doctest -->

**装箱与缓存范围**

<!-- doctest java/lang/Short/ShortValueOfJob047.java#valueOf-short-cache -->
```java
Short x = Short.valueOf((short) 127);
Short y = Short.valueOf((short) 127);
Short p = Short.valueOf((short) -128);
Short q = Short.valueOf((short) -128);
Short big1 = Short.valueOf((short) 128);
Short big2 = Short.valueOf((short) 128);
System.out.println("127 两次是同一个对象     -> " + (x == y));
// => 127 两次是同一个对象     -> true
System.out.println("-128 两次是同一个对象    -> " + (p == q));
// => -128 两次是同一个对象    -> true
System.out.println("128 两次是同一个对象     -> " + (big1 == big2));
// => 128 两次是同一个对象     -> false
System.out.println("128 用 equals 比较       -> " + big1.equals(big2));
// => 128 用 equals 比较       -> true
System.out.println("与 new Short((short) 127) 是同一个对象 -> " + (x == new Short((short) 127)));
// => 与 new Short((short) 127) 是同一个对象 -> false
```
<!-- /doctest -->

**解析失败的异常**

<!-- doctest java/lang/Short/ShortValueOfJob047.java#valueOf-errors -->
```java
try {
    Short.valueOf("abc");
} catch (NumberFormatException ex) {
    System.out.println("valueOf(\"abc\")  -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => valueOf("abc")  -> NumberFormatException: For input string: "abc"
}
try {
    Short.valueOf("32768");
} catch (NumberFormatException ex) {
    System.out.println("valueOf(\"32768\") -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => valueOf("32768") -> NumberFormatException: Value out of range. Value:"32768" Radix:10
}
try {
    Short.valueOf("zz", 16);
} catch (NumberFormatException ex) {
    System.out.println("valueOf(\"zz\", 16) -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => valueOf("zz", 16) -> NumberFormatException: For input string: "zz"
}
try {
    Short.valueOf("10", 1);
} catch (NumberFormatException ex) {
    System.out.println("valueOf(\"10\", 1)  -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => valueOf("10", 1)  -> NumberFormatException: radix 1 less than Character.MIN_RADIX
}
try {
    Short.valueOf((String) null);
} catch (NumberFormatException ex) {
    System.out.println("valueOf((String) null) -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => valueOf((String) null) -> NumberFormatException: null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#valueOf-String, java.lang.Short#valueOf-String-int, java.lang.Short#valueOf-short}}

## 参见

- {{Jref java.lang.Short#parseShort}} —— 只解析成 `short` 基本类型，不装箱
- {{Jref java.lang.Short#decode}} —— 支持 `0x`、`#`、`0` 前缀的进制写法
- {{Jref java.lang.Short#shortValue}} —— 从 `Short` 对象取回 `short` 基本类型
- [`Short`](../index.md) —— 这个类型的全部成员
