---
title: String.codePointCount()
compat: java.lang.String#codePointCount
---

# String.codePointCount()

`String` 的 **`codePointCount(int, int)`** 方法数出一个下标区间里有几个 Unicode 码点，也就是"肉眼看到几个字符"。

## 语法

```java
public int codePointCount(int beginIndex, int endIndex)
```

### 参数

<dl class="api-list">
<dt><code>beginIndex</code></dt>
<dd>起始下标，包含。不能为负。</dd>
<dt><code>endIndex</code></dt>
<dd>结束下标，<strong>不包含</strong>。不能大于 <code>length()</code>，也不能小于 <code>beginIndex</code>。</dd>
</dl>

### 返回值

区间 `[beginIndex, endIndex)` 内的码点个数，类型 `int`。参数越界或 `beginIndex > endIndex` 时抛 `IndexOutOfBoundsException`。

## 描述

统计区间用左闭右开，和 {{Jref java.lang.String#substring-int-int}} 一致：`codePointCount(1, 3)` 数的正是 `substring(1, 3)` 那两个代码单元里的字符。

它和 {{Jref java.lang.String#length}} 的差别只在代理对：每个代理对占 2 个代码单元、1 个码点，所以 `codePointCount(0, s.length())` 才是字符数。`"hello"` 两者相等（都是 5），`"😀"` 是 `2` 对 `1`，`"a😀b"` 是 `4` 对 `3`。

几个边界值得实测记住：

- **空区间返回 0**：`codePointCount(2, 2)` 是 `0`，不抛异常。
- **区间切在代理对中间，两半各算 1 个**。`"a😀b"` 的 `codePointCount(1, 2)` 只覆盖高代理、`codePointCount(2, 3)` 只覆盖低代理，两次都返回 `1`——它数的是"区间里有多少个码点"，不是"完整的字符"。
- **抛的是父类异常**：参数非法时抛 `IndexOutOfBoundsException`，而不是 `StringIndexOutOfBoundsException`（`substring` 这类按单下标工作的方法抛的是后者）。
- **开销是 O(n)**。别在循环里反复调用它来计算长度，提前算一次存起来。

Java 8 里也可以用 {{Jref java.lang.String#codePoints}} 数全串：`s.codePoints().count()` 结果是 `long`，语义与 `codePointCount(0, s.length())` 相同，但要多创建一个流对象。

## 示例

### 代码单元数 vs 码点数

<!-- doctest java/lang/String/CharAccess.java#cp-count-basic -->
```java
String onlyAscii = "hello";
String onlyEmoji = "\uD83D\uDE00";
String mixed = "a" + onlyEmoji + "b";
System.out.println("hello -> length " + onlyAscii.length() + "，codePointCount " + onlyAscii.codePointCount(0, onlyAscii.length()));
// => hello -> length 5，codePointCount 5
System.out.println("emoji -> length " + onlyEmoji.length() + "，codePointCount " + onlyEmoji.codePointCount(0, onlyEmoji.length()));
// => emoji -> length 2，codePointCount 1
System.out.println("a😀b  -> length " + mixed.length() + "，codePointCount " + mixed.codePointCount(0, mixed.length()));
// => a😀b  -> length 4，codePointCount 3
```
<!-- /doctest -->

### 区间计数与边界情况

<!-- doctest java/lang/String/CharAccess.java#cp-count-range -->
```java
String range = "a\uD83D\uDE00b";
System.out.println("length() -> " + range.length() + "，codePointCount(0, 4) -> " + range.codePointCount(0, range.length()));
// => length() -> 4，codePointCount(0, 4) -> 3
System.out.println("codePointCount(1, 3) -> " + range.codePointCount(1, 3) + "（只数中间的 emoji）");
// => codePointCount(1, 3) -> 1（只数中间的 emoji）
System.out.println("codePointCount(1, 2) -> " + range.codePointCount(1, 2) + "（只覆盖高代理的一半）");
// => codePointCount(1, 2) -> 1（只覆盖高代理的一半）
System.out.println("codePointCount(2, 3) -> " + range.codePointCount(2, 3) + "（只覆盖低代理的一半）");
// => codePointCount(2, 3) -> 1（只覆盖低代理的一半）
System.out.println("codePointCount(2, 2) -> " + range.codePointCount(2, 2) + "（空区间）");
// => codePointCount(2, 2) -> 0（空区间）
try {
    range.codePointCount(2, 1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("codePointCount(2, 1) -> " + ex.getClass().getName());
// => codePointCount(2, 1) -> java.lang.IndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#codePointCount}}

## 参见

- {{Jref java.lang.String#length}} —— 代码单元个数，通常大于等于码点数
- {{Jref java.lang.String#codePoints}} —— 把码点变成流，可 `count()` 或逐个处理
- {{Jref java.lang.String#offsetByCodePoints}} —— 已知码点偏移，换算成代码单元下标
- {{Jref java.lang.String#substring-int-int}} —— 同样左闭右开的区间方法
