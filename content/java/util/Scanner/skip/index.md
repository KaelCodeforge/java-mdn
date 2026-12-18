---
title: skip()
compat: java.util.Scanner#skip
---

# skip()

```java
public Scanner skip(java.util.regex.Pattern pattern)
public Scanner skip(String pattern)
```

## 描述

`Scanner` 的 **`skip`** 跳过与指定模式匹配的输入，匹配时**忽略定界符**：从扫描器当前位置起做锚定匹配，成功就跳过匹配到的内容；当前位置匹配不到则不跳过任何输入，直接抛 `NoSuchElementException`。

`skip(String)` 等价于 `skip(Pattern.compile(pattern))`。

因为本方法从当前位置开始寻找匹配，像 `".*"` 这种能匹配大量输入的模式可能让扫描器缓冲很多输入。想在没有匹配时也避免 `NoSuchElementException`，可以用能匹配空串的模式，例如 `sc.skip("[ \t]*")`。

## 参数

<dl class="api-list">
<dt><code>pattern</code></dt>
<dd>要跳过的模式：<code>Pattern</code> 重载直接接收编译好的正则，<code>String</code> 重载接收会被编译成正则的字符串。</dd>
</dl>

## 返回值

返回这个扫描器本身（`this`），便于链式调用；返回的是原对象，不是副本。匹配失败时不会返回。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前位置匹配不到指定模式 | `NoSuchElementException` |
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**用字符串跳过匹配前缀**

<!-- doctest java/util/Scanner/ScannerJob028.java#skip-string -->
```java
Scanner skipString = new Scanner("abc123def");
Scanner skipSame = skipString.skip("abc\\d*");
System.out.println("skip() 返回自身 -> " + (skipSame == skipString));
// => skip() 返回自身 -> true
System.out.println("跳过后 next() -> " + skipString.next());
// => 跳过后 next() -> def
```
<!-- /doctest -->

**用 Pattern 跳过固定格式**

<!-- doctest java/util/Scanner/ScannerJob028.java#skip-pattern -->
```java
Scanner skipPattern = new Scanner("ID:42 name extra");
skipPattern.skip(Pattern.compile("ID:\\d+"));
System.out.println("跳过 ID 后 next() -> " + skipPattern.next());
// => 跳过 ID 后 next() -> name
System.out.println("再 next() -> " + skipPattern.next());
// => 再 next() -> extra
```
<!-- /doctest -->

**匹配失败、空串模式与关闭**

<!-- doctest java/util/Scanner/ScannerJob028.java#skip-errors -->
```java
Scanner noMatch = new Scanner("xyz");
try {
    noMatch.skip("abc");
} catch (NoSuchElementException e) {
    System.out.println("模式不匹配 -> " + e.getClass().getSimpleName());
// => 模式不匹配 -> NoSuchElementException
}
System.out.println("不匹配时不消耗输入 -> " + noMatch.next());
// => 不匹配时不消耗输入 -> xyz
Scanner zeroWidth = new Scanner("abc");
System.out.println("可匹配空串的模式 -> " + (zeroWidth.skip("[ \\t]*") == zeroWidth));
// => 可匹配空串的模式 -> true
System.out.println("输入仍可读 -> " + zeroWidth.next());
// => 输入仍可读 -> abc
Scanner closedSkip = new Scanner("abc");
closedSkip.close();
try {
    closedSkip.skip("a");
} catch (IllegalStateException e) {
    System.out.println("已关闭 -> " + e.getClass().getSimpleName());
// => 已关闭 -> IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#skip-Pattern, java.util.Scanner#skip-String}}

## 参见

- {{Jref java.util.Scanner#findInLine}} —— 按模式查找而非跳过
- {{Jref java.util.Scanner#next}} —— 跳过定界符后读取 token
- [`Scanner`](../index.md) —— 这个类型的全部成员
