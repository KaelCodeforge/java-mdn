---
title: hasNextBigInteger()
compat: java.util.Scanner#hasNextBigInteger
---

# hasNextBigInteger()

```java
public boolean hasNextBigInteger()
public boolean hasNextBigInteger(int radix)
```

## 描述

`Scanner` 的 **`hasNextBigInteger`** 判断下一个 token 能否按 `nextBigInteger` 的方式解释为 `BigInteger`，可以按默认进制或指定进制判断。

无参版本使用扫描器的默认进制（初始为十进制，可由 `useRadix` 修改）；带 `radix` 的版本用指定进制解释下一个 token。扫描器**不会前进**越过任何输入。

## 参数

<dl class="api-list">
<dt><code>radix</code></dt>
<dd>把 token 解释为整数时使用的进制。</dd>
</dl>

## 返回值

返回 `boolean`：当且仅当下一个 token 在相应进制下是合法的 `BigInteger` 时返回 `true`，否则返回 `false`。调用不会消费输入。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**默认进制、指定十六进制与非法输入**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextBigInteger-basic -->
```java
Scanner bigInteger = new Scanner("123456789012345678901234567890 ff zz");
System.out.println("十进制: " + bigInteger.hasNextBigInteger());
// => 十进制: true
System.out.println("nextBigInteger: " + bigInteger.nextBigInteger());
// => nextBigInteger: 123456789012345678901234567890
System.out.println("默认十进制下的 ff: " + bigInteger.hasNextBigInteger());
// => 默认十进制下的 ff: false
System.out.println("十六进制的 ff: " + bigInteger.hasNextBigInteger(16));
// => 十六进制的 ff: true
System.out.println("nextBigInteger(16): " + bigInteger.nextBigInteger(16));
// => nextBigInteger(16): 255
System.out.println("十六进制下的 zz: " + bigInteger.hasNextBigInteger(16));
// => 十六进制下的 zz: false
```
<!-- /doctest -->

**关闭后调用**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextBigInteger-closed -->
```java
Scanner closedBigInteger = new Scanner("1");
closedBigInteger.close();
try {
    closedBigInteger.hasNextBigInteger();
} catch (IllegalStateException e) {
    System.out.println("关闭后: " + e.getClass().getSimpleName());
// => 关闭后: IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#hasNextBigInteger, java.util.Scanner#hasNextBigInteger-int}}

## 参见

- {{Jref java.util.Scanner#nextBigInteger}} —— 把下一个 token 读成 `BigInteger`
- {{Jref java.util.Scanner#hasNextLong}} —— 判断下一个 token 是否为 `long`
- {{Jref java.util.Scanner#hasNextInt}} —— 判断下一个 token 是否为 `int`
- [`Scanner`](../index.md) —— 这个类型的全部成员
