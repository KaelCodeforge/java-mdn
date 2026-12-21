---
title: findInLine()
compat: java.util.Scanner#findInLine
---

# findInLine()

```java
public String findInLine(java.util.regex.Pattern pattern)
public String findInLine(String pattern)
```

## 描述

`Scanner` 的 **`findInLine`** 忽略分隔符，在当前行内（到下一个行分隔符之前）查找指定模式的第一次出现。

如果在下一次行分隔符之前找到该模式，扫描器会越过匹配到的输入，并返回匹配到的文本；如果在当前行内没有找到，则返回 `null`，扫描器的位置保持不变。这个方法可能会阻塞等待匹配的输入；由于它会持续搜索输入，如果输入中没有行分隔符，可能会把全部输入缓冲起来。传入字符串的重载等价于 `findInLine(Pattern.compile(pattern))`。

## 参数

<dl class="api-list">
<dt><code>pattern</code></dt>
<dd>要查找的正则表达式，可以是 <code>Pattern</code>，也可以是可以编译成模式的字符串。</dd>
</dl>

## 返回值

返回匹配到的文本（`String`）；如果到下一个行分隔符为止都没有找到，则返回 `null`，且扫描器位置不变。匹配成功后扫描器前进到匹配文本之后，后续读取从该位置继续。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 扫描器已经关闭 | `IllegalStateException` |
| `pattern` 为 `null` | `NullPointerException` |

## 示例

**行内查找、未命中保持位置与跨行边界**

<!-- doctest java/util/Scanner/ScannerJob027.java#findInLine-basic -->
```java
Scanner inline = new Scanner("id=42;name=alice;rest\nnext line");
System.out.println("找 id: " + inline.findInLine("id=(\\d+)"));
// => 找 id: id=42
System.out.println("继续找 name: " + inline.findInLine("name=(\\w+)"));
// => 继续找 name: name=alice
System.out.println("找不到: " + inline.findInLine("missing"));
// => 找不到: null
System.out.println("位置未前进，next(): [" + inline.next() + "]");
// => 位置未前进，next(): [;rest]
Scanner multiline = new Scanner("first\nsecond");
System.out.println("当前行没有 second: " + multiline.findInLine("second"));
// => 当前行没有 second: null
System.out.println("不前进，nextLine(): " + multiline.nextLine());
// => 不前进，nextLine(): first
System.out.println("下一行再找: " + multiline.findInLine("second"));
// => 下一行再找: second
```
<!-- /doctest -->

**关闭后调用**

<!-- doctest java/util/Scanner/ScannerJob027.java#findInLine-closed -->
```java
Scanner closedInline = new Scanner("abc");
closedInline.close();
try {
    closedInline.findInLine("a");
} catch (IllegalStateException e) {
    System.out.println("关闭后 findInLine: " + e.getClass().getSimpleName());
// => 关闭后 findInLine: IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#findInLine-Pattern, java.util.Scanner#findInLine-String}}

## 参见

- {{Jref java.util.Scanner#findWithinHorizon}} —— 不受行边界限制，按指定范围查找
- {{Jref java.util.Scanner#match}} —— 取出上一次成功匹配的结果
- {{Jref java.util.Scanner#next}} —— 按分隔符读取下一个 token
- [`Scanner`](../index.md) —— 这个类型的全部成员
