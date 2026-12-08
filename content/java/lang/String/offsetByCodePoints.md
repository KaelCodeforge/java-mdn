---
title: String.offsetByCodePoints()
compat: java.lang.String#offsetByCodePoints
---

# String.offsetByCodePoints()

`String` 的 **`offsetByCodePoints(int, int)`** 方法从给定下标出发，向前（或向后）走若干个**码点**，返回走完之后的下标。

## 语法

```java
public int offsetByCodePoints(int index, int codePointOffset)
```

### 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>起点下标，合法范围 <code>0</code> 到 <code>length()</code>（注意可以等于 <code>length()</code>）。</dd>
<dt><code>codePointOffset</code></dt>
<dd>要走过的码点数。正数向后、负数向前、<code>0</code> 原地不动。</dd>
</dl>

### 返回值

走完 `codePointOffset` 个码点后的下标，范围 `0` 到 `length()`。`index` 越界，或走的过程中跑出字符串两端，抛 `IndexOutOfBoundsException`。

## 描述

这是"码点坐标"和"代码单元下标"之间的换算器：用来给 `charAt`、`substring` 这类按代码单元索引的方法算参数。跨越代理对时它一次跳过两个代码单元，所以结果不是简单的 `index + codePointOffset`。

以 `"a😀b"`（`length()` 是 4，码点是 3）为例：从下标 0 走 1 个码点得到 `1`（`'a'` 之后），走 2 个码点得到 `3`（emoji 之后，跳过了两个代码单元），走 3 个码点得到 `4`（末尾）。

两点容易翻车：

- **它可以返回 `length()`**，因为这个方法是给"下一个字符的起点"用的，末尾是合法位置；但拿这个结果去调 `charAt` 就会抛异常，需要改用 `codePointAt` 或先判断。
- **走过头不"夹到边界"，而是抛异常**。`"a😀".offsetByCodePoints(0, 3)` 抛 `IndexOutOfBoundsException`，负方向同理。

按字符安全截取就是先换算再 `substring`：`s.substring(s.offsetByCodePoints(0, 1), s.offsetByCodePoints(0, 3))`。码点总数先用 {{Jref java.lang.String#codePointCount}} 算出来，可以避免越界。

## 示例

### 纯 ASCII：等价于下标加减

<!-- doctest java/lang/String/CharAccess.java#offset-basic -->
```java
String plain = "abc";
System.out.println("plain.offsetByCodePoints(0, 2)  -> " + plain.offsetByCodePoints(0, 2));
// => plain.offsetByCodePoints(0, 2)  -> 2
System.out.println("plain.offsetByCodePoints(0, 3)  -> " + plain.offsetByCodePoints(0, 3) + "（等于 length()）");
// => plain.offsetByCodePoints(0, 3)  -> 3（等于 length()）
System.out.println("plain.offsetByCodePoints(2, -1) -> " + plain.offsetByCodePoints(2, -1));
// => plain.offsetByCodePoints(2, -1) -> 1
System.out.println("plain.offsetByCodePoints(0, 0)  -> " + plain.offsetByCodePoints(0, 0));
// => plain.offsetByCodePoints(0, 0)  -> 0
```
<!-- /doctest -->

### 跨越代理对时一次跳两个代码单元

<!-- doctest java/lang/String/CharAccess.java#offset-surrogate -->
```java
String s2 = "a\uD83D\uDE00b";
System.out.println("s = " + s2 + "，length() -> " + s2.length() + "，codePointCount -> " + s2.codePointCount(0, s2.length()));
// => s = a😀b，length() -> 4，codePointCount -> 3
System.out.println("offsetByCodePoints(0, 1) -> " + s2.offsetByCodePoints(0, 1) + "（'a' 之后）");
// => offsetByCodePoints(0, 1) -> 1（'a' 之后）
System.out.println("offsetByCodePoints(0, 2) -> " + s2.offsetByCodePoints(0, 2) + "（emoji 之后，整个代理对跳过去了）");
// => offsetByCodePoints(0, 2) -> 3（emoji 之后，整个代理对跳过去了）
System.out.println("offsetByCodePoints(0, 3) -> " + s2.offsetByCodePoints(0, 3) + "（末尾）");
// => offsetByCodePoints(0, 3) -> 4（末尾）
System.out.println("charAt(offsetByCodePoints(0, 2)) -> " + s2.charAt(s2.offsetByCodePoints(0, 2)));
// => charAt(offsetByCodePoints(0, 2)) -> b
```
<!-- /doctest -->

### 越界抛 IndexOutOfBoundsException

<!-- doctest java/lang/String/CharAccess.java#offset-oob -->
```java
String tail = "a\uD83D\uDE00";
try {
    tail.offsetByCodePoints(0, 3);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("offsetByCodePoints(0, 3)  -> " + ex.getClass().getName());
// => offsetByCodePoints(0, 3)  -> java.lang.IndexOutOfBoundsException
}
try {
    tail.offsetByCodePoints(0, -1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("offsetByCodePoints(0, -1) -> " + ex.getClass().getName());
// => offsetByCodePoints(0, -1) -> java.lang.IndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#offsetByCodePoints}}

## 参见

- {{Jref java.lang.String#codePointCount}} —— 先知道有几个码点，才好定偏移量
- {{Jref java.lang.String#codePointAt}} —— 拿到偏移结果后按码点取字符
- {{Jref java.lang.String#substring-int-int}} —— 用算出来的下标安全截取
- {{Jref java.lang.String#length}} —— 代码单元总数，也就是下标上限
