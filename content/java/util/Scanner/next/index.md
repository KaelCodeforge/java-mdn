---
title: next()
compat: java.util.Scanner#next
---

# next()

```java
public String next()
public String next(java.util.regex.Pattern pattern)
public String next(String pattern)
```

## 描述

`Scanner` 的 **`next`** 查找并返回扫描器输入中的下一个完整 token。完整 token 的前后都由匹配分隔符模式的输入包围。

无参版本读取下一个 token；即使之前调用 `hasNext` 返回了 `true`，本方法仍可能阻塞等待输入。带模式的重载只返回匹配指定模式的 token，匹配成功时扫描器前进到匹配到的输入之后；传入字符串的重载等价于 `next(Pattern.compile(pattern))`。调用前会先跳过匹配分隔符模式的输入。

没有可用 token 时抛 `NoSuchElementException`；带模式时如果下一个 token 不匹配模式，会抛 `InputMismatchException`，且扫描器不前进。

## 参数

<dl class="api-list">
<dt><code>pattern</code></dt>
<dd>要匹配的模式，可以是 <code>Pattern</code>，也可以是可以编译成模式的字符串；只有与指定模式匹配的 token 才会被返回。</dd>
</dl>

## 返回值

返回下一个 token，类型为 `String`。无参版本返回跳过分隔符后的下一个完整 token；带模式版本在下一个 token 匹配指定模式时返回该 token。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 没有更多 token 可用 | `NoSuchElementException` |
| 扫描器已经关闭 | `IllegalStateException` |
| 下一个 token 与给定 `pattern` 不匹配（带模式的重载） | `InputMismatchException` |
| `pattern` 为 `null`（带模式的重载） | `NullPointerException` |

## 示例

**读取空白分隔的 token 与耗尽**

<!-- doctest java/util/Scanner/ScannerJob027.java#next-basic -->
```java
Scanner tokens = new Scanner("  hello   world\t!");
System.out.println("1: [" + tokens.next() + "]");
// => 1: [hello]
System.out.println("2: [" + tokens.next() + "]");
// => 2: [world]
System.out.println("3: [" + tokens.next() + "]");
// => 3: [!]
try {
    tokens.next();
} catch (NoSuchElementException e) {
    System.out.println("耗尽: " + e.getClass().getSimpleName());
// => 耗尽: NoSuchElementException
}
try {
    new Scanner("").next();
} catch (NoSuchElementException e) {
    System.out.println("空输入: " + e.getClass().getSimpleName());
// => 空输入: NoSuchElementException
}
```
<!-- /doctest -->

**带模式的重载**

<!-- doctest java/util/Scanner/ScannerJob027.java#next-pattern -->
```java
Scanner patternNext = new Scanner("abc 123 def");
System.out.println("next(\"[a-z]+\"): " + patternNext.next("[a-z]+"));
// => next("[a-z]+"): abc
try {
    patternNext.next("[a-z]+");
} catch (InputMismatchException e) {
    System.out.println("token 不匹配: " + e.getClass().getSimpleName());
// => token 不匹配: InputMismatchException
}
System.out.println("失败不前进，next(): " + patternNext.next());
// => 失败不前进，next(): 123
System.out.println("next(Pattern): " + patternNext.next(Pattern.compile("[a-z]+")));
// => next(Pattern): def
```
<!-- /doctest -->

**关闭后调用**

<!-- doctest java/util/Scanner/ScannerJob027.java#next-closed -->
```java
Scanner closedNext = new Scanner("a");
closedNext.close();
try {
    closedNext.next();
} catch (IllegalStateException e) {
    System.out.println("关闭后 next: " + e.getClass().getSimpleName());
// => 关闭后 next: IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#next, java.util.Scanner#next-Pattern, java.util.Scanner#next-String}}

## 参见

- {{Jref java.util.Scanner#hasNext}} —— 判断下一个 token 是否存在或匹配模式
- {{Jref java.util.Scanner#nextLine}} —— 读取整行
- {{Jref java.util.Scanner#findInLine}} —— 忽略分隔符在当前行查找模式
- [`Scanner`](../index.md) —— 这个类型的全部成员
