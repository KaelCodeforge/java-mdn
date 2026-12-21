---
title: useDelimiter()
compat: java.util.Scanner#useDelimiter
---

# useDelimiter()

```java
public Scanner useDelimiter(java.util.regex.Pattern pattern)
public Scanner useDelimiter(String pattern)
```

## 描述

`Scanner` 的 **`useDelimiter`** 设置扫描器的定界模式：此后按定界符切分 token。`Pattern` 重载直接使用给定的正则，`String` 重载把字符串编译成正则（等价于 `useDelimiter(Pattern.compile(pattern))`）。

调用 {{Jref java.util.Scanner#reset}} 会把定界符恢复为默认的空白定界符。

## 参数

<dl class="api-list">
<dt><code>pattern</code></dt>
<dd>新的定界模式：<code>Pattern</code> 重载接收编译好的正则，<code>String</code> 重载接收会被编译成正则的字符串。</dd>
</dl>

## 返回值

返回这个扫描器本身（`this`），便于链式调用；返回的是原对象，不是副本。

## 示例

**用字符串正则作定界符**

<!-- doctest java/util/Scanner/ScannerJob028.java#useDelimiter-string -->
```java
Scanner fish = new Scanner("1 fish 2 fish red fish blue fish");
Scanner fishSame = fish.useDelimiter("\\s*fish\\s*");
System.out.println("useDelimiter() 返回自身 -> " + (fishSame == fish));
// => useDelimiter() 返回自身 -> true
System.out.println("token -> " + fish.nextInt() + ", " + fish.nextInt()
        + ", " + fish.next() + ", " + fish.next());
// => token -> 1, 2, red, blue
```
<!-- /doctest -->

**用 Pattern 作定界符，以及 reset 恢复默认**

<!-- doctest java/util/Scanner/ScannerJob028.java#useDelimiter-pattern -->
```java
Scanner csv = new Scanner("a,b,,c");
csv.useDelimiter(Pattern.compile(","));
while (csv.hasNext()) {
    System.out.println("token -> [" + csv.next() + "]");
// => token -> [a]
}
csv.reset();
System.out.println("reset 后 delimiter() -> " + csv.delimiter().pattern());
// => token -> [b]
// => token -> []
// => token -> [c]
// => reset 后 delimiter() -> \p{javaWhitespace}+
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#useDelimiter-Pattern, java.util.Scanner#useDelimiter-String}}

## 参见

- {{Jref java.util.Scanner#delimiter}} —— 查看当前定界符
- {{Jref java.util.Scanner#reset}} —— 恢复默认定界符
- [`Scanner`](../index.md) —— 这个类型的全部成员
