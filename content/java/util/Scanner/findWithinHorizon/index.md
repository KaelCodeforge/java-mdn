---
title: findWithinHorizon()
compat: java.util.Scanner#findWithinHorizon
---

# findWithinHorizon()

```java
public String findWithinHorizon(java.util.regex.Pattern pattern, int horizon)
public String findWithinHorizon(String pattern, int horizon)
```

## 描述

`Scanner` 的 **`findWithinHorizon`** 忽略分隔符，从当前位置起在指定范围内查找指定模式的第一次出现。

在找到模式时，扫描器越过匹配到的输入并返回匹配到的字符串；没找到时返回 `null`，位置保持不变，方法可能阻塞等待输入。扫描器最多只向后检查 `horizon` 个码点，匹配可能被这个范围截断；它把范围当作透明、非锚定的边界处理。`horizon` 为 `0` 时忽略范围限制，会一直搜索，因此可能缓冲全部输入；为负数时抛 `IllegalArgumentException`。传入字符串的重载等价于用同一范围编译该模式后调用。

## 参数

<dl class="api-list">
<dt><code>pattern</code></dt>
<dd>要查找的正则表达式，可以是 <code>Pattern</code>，也可以是可以编译成模式的字符串。</dd>
<dt><code>horizon</code></dt>
<dd>查找范围，即从当前位置起最多向后搜索的码点数；<code>0</code> 表示不限制，负数不合法。</dd>
</dl>

## 返回值

返回匹配到的文本（`String`）；在范围内没有找到时返回 `null`，扫描器位置不变。找到时扫描器前进到匹配文本之后；匹配结果可能因为范围边界而被截短。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 扫描器已经关闭 | `IllegalStateException` |
| `horizon` 为负数 | `IllegalArgumentException` |
| `pattern` 为 `null` | `NullPointerException` |

## 示例

**范围限制、不限范围与截断**

<!-- doctest java/util/Scanner/ScannerJob027.java#findWithinHorizon-basic -->
```java
Scanner horizon = new Scanner("abc 123 def 456");
System.out.println("horizon=10: " + horizon.findWithinHorizon("\\d+", 10));
// => horizon=10: 123
System.out.println("horizon=0 不限: " + horizon.findWithinHorizon("\\d+", 0));
// => horizon=0 不限: 456
System.out.println("到底后: " + horizon.findWithinHorizon("\\d+", 0));
// => 到底后: null
Scanner clipped = new Scanner("abc 123");
System.out.println("horizon=5 被截断: " + clipped.findWithinHorizon("\\d+", 5));
// => horizon=5 被截断: 1
System.out.println("horizon=4 够不着: " + new Scanner("abc 123").findWithinHorizon("\\d+", 4));
// => horizon=4 够不着: null
```
<!-- /doctest -->

**负数范围与关闭后调用**

<!-- doctest java/util/Scanner/ScannerJob027.java#findWithinHorizon-exceptions -->
```java
try {
    new Scanner("abc").findWithinHorizon("a", -1);
} catch (IllegalArgumentException e) {
    System.out.println("horizon 为负: " + e.getClass().getSimpleName());
// => horizon 为负: IllegalArgumentException
}
Scanner closedHorizon = new Scanner("abc");
closedHorizon.close();
try {
    closedHorizon.findWithinHorizon("a", 0);
} catch (IllegalStateException e) {
    System.out.println("关闭后: " + e.getClass().getSimpleName());
// => 关闭后: IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#findWithinHorizon-Pattern-int, java.util.Scanner#findWithinHorizon-String-int}}

## 参见

- {{Jref java.util.Scanner#findInLine}} —— 只在当前行内查找
- {{Jref java.util.Scanner#match}} —— 取出上一次成功匹配的结果
- {{Jref java.util.Scanner#next}} —— 按分隔符读取下一个 token
- [`Scanner`](../index.md) —— 这个类型的全部成员
