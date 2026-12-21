---
title: valueOf()
compat: java.lang.Long#valueOf
---

# valueOf()

```java
public static Long valueOf(String string)
public static Long valueOf(String string, int radix)
public static Long valueOf(long value)
```

## 描述

返回表示给定值的 `Long` 对象，共 3 个重载：两个把字符串解析后装箱，一个把 `long` 装箱。

两个字符串重载都是按**有符号** `long` 解析：单参版等价于 `new Long(Long.parseLong(string))`，双参版等价于 `new Long(Long.parseLong(string, radix))`，解析规则和异常与 `parseLong` 完全一致。`valueOf(long)` 是装箱的推荐入口：不需要新实例时应当优先于构造器 `new Long(long)`，因为它会缓存常用值，空间和时间性能都更好。

规范只说明 `valueOf(long)` “可能”通过缓存改善性能，并特别注明它**不要求**像 `Integer.valueOf` 那样缓存特定范围内的值。实现上常用的小值（-128 到 127）确实会复用同一个对象，但不要把 `==` 当成数值比较，对象之间比较请用 `equals` 或先取出 `long`。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>待解析的字符串，按有符号 <code>long</code> 解释，可带前导 <code>-</code> 或 <code>+</code>，不能为 <code>null</code> 或空串。只有两个字符串重载有这一项。</dd>
<dt><code>radix</code></dt>
<dd>解析 <code>string</code> 时使用的进制，必须在 2 到 36 之间。只有 <code>valueOf(String, int)</code> 有这一项。</dd>
<dt><code>value</code></dt>
<dd>要装箱的 <code>long</code> 值。只有 <code>valueOf(long)</code> 有这一项。</dd>
</dl>

## 返回值

三个重载都返回 `Long` 对象：

- `valueOf(String string)`：持有 `string` 所表示的十进制 `long` 值的 `Long` 对象。
- `valueOf(String string, int radix)`：持有 `string` 在指定进制下所表示的有符号 `long` 值的 `Long` 对象。
- `valueOf(long value)`：表示 `value` 的 `Long` 实例；对于常见的小值可能返回缓存中的现有实例，规范不保证具体缓存范围。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 为 `null` 或不含可解析的 `long`（空串、非法字符、越界等） | `NumberFormatException` |
| `radix` 小于 `Character.MIN_RADIX` 或大于 `Character.MAX_RADIX` | `NumberFormatException` |

`valueOf(long)` 不会抛异常。

## 示例

**从十进制字符串装箱**

<!-- doctest java/lang/Long/LongExtrasParse.java#value-of-string -->
```java
Long parsed = Long.valueOf("42");
System.out.println("valueOf(\"42\") = " + parsed);
// => valueOf("42") = 42
System.out.println("与 valueOf(42L) 相等：" + parsed.equals(Long.valueOf(42L)));
// => 与 valueOf(42L) 相等：true
// => NumberFormatException: For input string: "9223372036854775808"
showError(() -> Long.valueOf("9223372036854775808"));
```
<!-- /doctest -->

**从指定进制字符串装箱**

<!-- doctest java/lang/Long/LongExtrasParse.java#value-of-string-radix -->
```java
System.out.println("valueOf(\"ff\", 16) = " + Long.valueOf("ff", 16));
// => valueOf("ff", 16) = 255
System.out.println("valueOf(\"-FF\", 16) = " + Long.valueOf("-FF", 16));
// => valueOf("-FF", 16) = -255
System.out.println("valueOf(\"zz\", 36) = " + Long.valueOf("zz", 36));
// => valueOf("zz", 36) = 1295
// => NumberFormatException: For input string: "zz"
showError(() -> Long.valueOf("zz", 10));
```
<!-- /doctest -->

**从 long 装箱与缓存**

<!-- doctest java/lang/Long/LongExtrasParse.java#value-of-long -->
```java
System.out.println("valueOf(99L) 的类型：" + Long.valueOf(99L).getClass().getSimpleName());
// => valueOf(99L) 的类型：Long
System.out.println("小数值命中缓存（实现行为）：" + (Long.valueOf(42L) == Long.valueOf(42L)));
// => 小数值命中缓存（实现行为）：true
System.out.println("超出缓存的 1000 是不同对象：" + (Long.valueOf(1000L) == Long.valueOf(1000L)));
// => 超出缓存的 1000 是不同对象：false
System.out.println("数值比较用 equals：" + Long.valueOf(1000L).equals(Long.valueOf(1000L)));
// => 数值比较用 equals：true
System.out.println("valueOf(Long.MAX_VALUE) = " + Long.valueOf(Long.MAX_VALUE));
// => valueOf(Long.MAX_VALUE) = 9223372036854775807
```
<!-- /doctest -->

示例里小值返回同一对象、1000 返回不同对象，是 HotSpot 实现缓存 -128 到 127 的表现；判断数值是否相等仍应使用 `equals`。

## 版本兼容性

{{Compat java.lang.Long#valueOf-String, java.lang.Long#valueOf-String-int, java.lang.Long#valueOf-long}}

## 参见

- {{Jref java.lang.Long#parseLong}}：只解析成基本类型，不装箱
- {{Jref java.lang.Long#decode}}：识别 `0x`、`#`、前导 `0` 等进制记号后装箱
- {{Jref java.lang.Long#toString}}：装箱对象的反向转换
- [`Long`](../constructors/)：构造器已不推荐用于装箱
- [`Long`](../index.md) —— 这个类型的全部成员
