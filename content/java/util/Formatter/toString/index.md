---
title: toString()
compat: java.util.Formatter#toString
---

# toString()

```java
public String toString()
```

## 描述

对输出目标调用 `toString()` 并返回结果；它的行为与 `out().toString()` 完全一致。

把格式化文本写进 `StringBuilder` 再取出结果字符串，是这个方法最典型的用法：

```java
Formatter f = new Formatter();
f.format("Last reboot at %tc", lastRebootDate);
String s = f.toString();
// -> s == "Last reboot at Sat Jan 01 00:00:00 PST 2000"
```

注意，返回的字符串是否包含写入的内容取决于目标 `Appendable` 的 `toString()` 规定：像 `StringBuilder` 这样的缓冲区通常返回其当前内容，而流之类的目标无法返回，因为数据已经被处理掉了。所以对写入文件的 `Formatter` 调用 `toString()` 得到的不是文件内容。`Formatter` 关闭后调用 `toString()` 会抛出 `FormatterClosedException`。

## 返回值

返回 `String`：对输出目标调用 `toString()` 的结果。使用默认的内存目标时，返回已格式化的全部文本。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 `Formatter` 已经通过调用 `close()` 关闭 | `FormatterClosedException` |

## 示例

**取出格式化结果，并验证与 `out().toString()` 等价**

<!-- doctest java/util/Formatter/FormatterJob074.java#toString-basic -->
```java
StringBuilder toStringSb = new StringBuilder();
Formatter toStringFmt = new Formatter(toStringSb, Locale.US);
toStringFmt.format("%s=%d", "count", 7);
toStringFmt.format(" / %s=%d", "total", 10);
String rendered = toStringFmt.toString();
System.out.println("toString() -> " + rendered);
// => toString() -> count=7 / total=10
System.out.println("等价于 out().toString() -> " + rendered.equals(toStringSb.toString()));
// => 等价于 out().toString() -> true
StringBuilder closedTarget = new StringBuilder();
Formatter closedToStringFmt = new Formatter(closedTarget, Locale.US);
closedToStringFmt.close();
try {
    closedToStringFmt.toString();
} catch (FormatterClosedException e) {
    System.out.println("关闭后 toString -> " + e.getClass().getSimpleName());
// => 关闭后 toString -> FormatterClosedException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Formatter#toString}}

## 参见

- {{Jref java.util.Formatter#out}}：获取输出目标本身
- {{Jref java.util.Formatter#format}}：写入格式化内容
- {{Jref java.util.Formatter#close}}：关闭后 `toString()` 抛异常
- [`Formatter`](../index.md)：这个类型的全部成员
