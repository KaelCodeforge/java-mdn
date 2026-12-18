---
title: hasNext()
compat: java.util.Scanner#hasNext
---

# hasNext()

```java
public boolean hasNext()
public boolean hasNext(java.util.regex.Pattern pattern)
public boolean hasNext(String pattern)
```

## 描述

`Scanner` 的 **`hasNext`** 判断扫描器后面是否还有下一个 token；带模式的重载还可以判断下一个 token 是否匹配指定模式。

无参版本在输入中还有另一个 token 时返回 `true`，方法可能阻塞等待输入，且**不会前进**越过任何输入。带模式的两个版本要求下一个完整 token 匹配给定模式（完整 token 的前后都由分隔符模式包围），同样不会前进，也可能阻塞；传入字符串的重载等价于 `hasNext(Pattern.compile(pattern))`。`hasNext` 是否阻塞与随后的 `next` 是否阻塞没有必然联系。

## 参数

<dl class="api-list">
<dt><code>pattern</code></dt>
<dd>用于判断下一个 token 是否匹配的模式，可以是 <code>Pattern</code>，也可以是可以编译成模式的字符串。</dd>
</dl>

## 返回值

返回 `boolean`：无参版本在还有下一个 token 时为 `true`，否则为 `false`；带模式版本在下一个 token 匹配指定模式时为 `true`，否则为 `false`。调用不会消费输入。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 扫描器已经关闭 | `IllegalStateException` |
| `pattern` 为 `null`（带模式的重载） | `NullPointerException` |

## 示例

**判断是否有下一个 token，且不前进**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNext-basic -->
```java
Scanner has = new Scanner("one two");
System.out.println("hasNext: " + has.hasNext());
// => hasNext: true
System.out.println("再调仍不前进: " + has.hasNext());
// => 再调仍不前进: true
System.out.println("next: " + has.next());
// => next: one
System.out.println("hasNext: " + has.hasNext());
// => hasNext: true
System.out.println("next: " + has.next());
// => next: two
System.out.println("结束 hasNext: " + has.hasNext());
// => 结束 hasNext: false
```
<!-- /doctest -->

**按模式判断下一个 token**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNext-pattern -->
```java
Scanner pattern = new Scanner("abc 123");
System.out.println("hasNext(\"[a-z]+\"): " + pattern.hasNext("[a-z]+"));
// => hasNext("[a-z]+"): true
System.out.println("next: " + pattern.next());
// => next: abc
System.out.println("hasNext(\"[a-z]+\"): " + pattern.hasNext("[a-z]+"));
// => hasNext("[a-z]+"): false
System.out.println("hasNext(\"\\\\d+\"): " + pattern.hasNext("\\d+"));
// => hasNext("\\d+"): true
System.out.println("hasNext(Pattern): " + pattern.hasNext(Pattern.compile("\\d+")));
// => hasNext(Pattern): true
System.out.println("next: " + pattern.next());
// => next: 123
```
<!-- /doctest -->

**关闭后调用**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNext-closed -->
```java
Scanner closedHasNext = new Scanner("x");
closedHasNext.close();
try {
    closedHasNext.hasNext();
} catch (IllegalStateException e) {
    System.out.println("关闭后 hasNext: " + e.getClass().getSimpleName());
// => 关闭后 hasNext: IllegalStateException
}
try {
    closedHasNext.hasNext("x");
} catch (IllegalStateException e) {
    System.out.println("关闭后 hasNext(String): " + e.getClass().getSimpleName());
// => 关闭后 hasNext(String): IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#hasNext, java.util.Scanner#hasNext-Pattern, java.util.Scanner#hasNext-String}}

## 参见

- {{Jref java.util.Scanner#next}} —— 读取并消费下一个 token
- {{Jref java.util.Scanner#hasNextLine}} —— 判断是否还有下一行
- {{Jref java.util.Scanner#hasNextInt}} —— 判断下一个 token 是否为整数
- [`Scanner`](../index.md) —— 这个类型的全部成员
