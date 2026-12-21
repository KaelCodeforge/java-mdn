---
title: substring()
compat: java.lang.StringBuffer#substring
---

# substring()

```java
public String substring(int start)
public String substring(int start, int end)
```

## 描述

`StringBuffer` 的 **`substring`** 从当前字符序列中截取一段，返回新的 `String`。单参数版从 `start` 截到末尾；双参数版截取左闭右开区间 `[start, end)`。它只读取缓冲区，不修改缓冲区本身。返回的 `String` 与缓冲区不共享存储：之后再通过 `append` 等方法修改 `StringBuffer`，已经返回的字符串不会变化。

## 参数

<dl class="api-list">
<dt><code>start</code></dt>
<dd>起始下标（含），从 0 开始。</dd>
<dt><code>end</code></dt>
<dd>结束下标（不含），范围是 <code>0</code> 到 <code>length()</code>。单参数版等价于把 <code>end</code> 取为 <code>length()</code>。</dd>
</dl>

## 返回值

返回截取出的新 `String`（类型是 `String`，不是 `StringBuffer` 本身）。区间里没有字符时（`start == end`）返回空字符串 `""`。两个重载返回值类型相同：单参数版返回从 `start` 到末尾的字符串，双参数版返回 `[start, end)` 的字符串。

## 异常

以下情况都抛 `StringIndexOutOfBoundsException`：

| 情况 | 抛出的异常 |
|---|---|
| `start < 0` | `StringIndexOutOfBoundsException` |
| 单参数版 `start > length()` | `StringIndexOutOfBoundsException` |
| 双参数版 `end < 0` 或 `end > length()` | `StringIndexOutOfBoundsException` |
| 双参数版 `start > end` | `StringIndexOutOfBoundsException` |

## 示例

**按下标截取**

<!-- doctest java/lang/StringBuffer/StringBufferJob043.java#substring-basic -->
```java
StringBuffer sb = new StringBuffer("Hello, World");
System.out.println("substring(7)    -> " + sb.substring(7));
// => substring(7)    -> World
System.out.println("substring(0, 5) -> " + sb.substring(0, 5));
// => substring(0, 5) -> Hello
System.out.println("空区间 substring(5, 5) -> [" + sb.substring(5, 5) + "]");
// => 空区间 substring(5, 5) -> []
System.out.println("substring(length()) -> [" + sb.substring(sb.length()) + "]");
// => substring(length()) -> []
System.out.println("原缓冲区不变 -> " + sb);
// => 原缓冲区不变 -> Hello, World
String cut = sb.substring(0, 5);
sb.append("!");
System.out.println("之后修改缓冲区，截取结果仍是 -> " + cut);
// => 之后修改缓冲区，截取结果仍是 -> Hello
```
<!-- /doctest -->

**越界抛 StringIndexOutOfBoundsException**

<!-- doctest java/lang/StringBuffer/StringBufferJob043.java#substring-bounds -->
```java
StringBuffer bounds = new StringBuffer("abc");
try {
    bounds.substring(-1);
} catch (StringIndexOutOfBoundsException ex) {
    System.out.println("start < 0 -> " + ex.getClass().getSimpleName());
// => start < 0 -> StringIndexOutOfBoundsException
}
try {
    bounds.substring(4);
} catch (StringIndexOutOfBoundsException ex) {
    System.out.println("start > length() -> " + ex.getClass().getSimpleName());
// => start > length() -> StringIndexOutOfBoundsException
}
try {
    bounds.substring(0, 4);
} catch (StringIndexOutOfBoundsException ex) {
    System.out.println("end > length() -> " + ex.getClass().getSimpleName());
// => end > length() -> StringIndexOutOfBoundsException
}
try {
    bounds.substring(2, 1);
} catch (StringIndexOutOfBoundsException ex) {
    System.out.println("start > end -> " + ex.getClass().getSimpleName());
// => start > end -> StringIndexOutOfBoundsException
}
try {
    bounds.substring(0, -1);
} catch (StringIndexOutOfBoundsException ex) {
    System.out.println("end < 0 -> " + ex.getClass().getSimpleName());
// => end < 0 -> StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#substring-int, java.lang.StringBuffer#substring-int-int}}

## 参见

- {{Jref java.lang.StringBuffer#subSequence}} —— 返回 `CharSequence` 视图，区间规则相同
- {{Jref java.lang.StringBuffer#length}} —— 下标上限来自它
- {{Jref java.lang.StringBuffer#toString}} —— 取整个缓冲区的字符串快照
- [`StringBuffer`](../index.md) —— 这个类型的全部成员
