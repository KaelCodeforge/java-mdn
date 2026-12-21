---
title: hasNextLong()
compat: java.util.Scanner#hasNextLong
---

# hasNextLong()

```java
public boolean hasNextLong()
public boolean hasNextLong(int radix)
```

## 描述

`Scanner` 的 **`hasNextLong`** 判断下一个 token 能否按 `nextLong` 的方式解释为 `long`，可以按默认进制或指定进制判断。

无参版本使用扫描器的默认进制；带 `radix` 的版本用指定进制解释下一个 token。超出 `long` 范围的值也会被判为不合法。扫描器**不会前进**越过任何输入。

## 参数

<dl class="api-list">
<dt><code>radix</code></dt>
<dd>把 token 解释为 <code>long</code> 值时使用的进制。</dd>
</dl>

## 返回值

返回 `boolean`：当且仅当下一个 token 在相应进制下是合法的 `long` 值时返回 `true`，否则返回 `false`。调用不会消费输入。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**最大值、溢出值与十六进制**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextLong-basic -->
```java
Scanner longScanner = new Scanner("9223372036854775807 9223372036854775808 ff");
System.out.println("最大值: " + longScanner.hasNextLong());
// => 最大值: true
System.out.println("nextLong: " + longScanner.nextLong());
// => nextLong: 9223372036854775807
System.out.println("超出范围: " + longScanner.hasNextLong());
// => 超出范围: false
System.out.println("跳过溢出值: " + longScanner.next());
// => 跳过溢出值: 9223372036854775808
System.out.println("十六进制 ff: " + longScanner.hasNextLong(16));
// => 十六进制 ff: true
System.out.println("nextLong(16): " + longScanner.nextLong(16));
// => nextLong(16): 255
```
<!-- /doctest -->

**关闭后调用**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextLong-closed -->
```java
Scanner closedLong = new Scanner("1");
closedLong.close();
try {
    closedLong.hasNextLong();
} catch (IllegalStateException e) {
    System.out.println("关闭后: " + e.getClass().getSimpleName());
// => 关闭后: IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#hasNextLong, java.util.Scanner#hasNextLong-int}}

## 参见

- {{Jref java.util.Scanner#nextLong}} —— 把下一个 token 读成 `long`
- {{Jref java.util.Scanner#hasNextInt}} —— 判断下一个 token 是否为 `int`
- {{Jref java.util.Scanner#hasNextBigInteger}} —— 判断下一个 token 是否为 `BigInteger`
- [`Scanner`](../index.md) —— 这个类型的全部成员
