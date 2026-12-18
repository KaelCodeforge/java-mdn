---
title: hasNextInt()
compat: java.util.Scanner#hasNextInt
---

# hasNextInt()

```java
public boolean hasNextInt()
public boolean hasNextInt(int radix)
```

## 描述

`Scanner` 的 **`hasNextInt`** 判断下一个 token 能否按 `nextInt` 的方式解释为 `int`，可以按默认进制或指定进制判断。

无参版本使用扫描器的默认进制；带 `radix` 的版本用指定进制解释下一个 token。超出 `int` 范围的值也会被判为不合法。扫描器**不会前进**越过任何输入。

## 参数

<dl class="api-list">
<dt><code>radix</code></dt>
<dd>把 token 解释为 <code>int</code> 值时使用的进制。</dd>
</dl>

## 返回值

返回 `boolean`：当且仅当下一个 token 在相应进制下是合法的 `int` 值时返回 `true`，否则返回 `false`。调用不会消费输入。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**默认进制与十六进制**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextInt-basic -->
```java
Scanner intScanner = new Scanner("42 -7 ff g");
System.out.println("42: " + intScanner.hasNextInt());
// => 42: true
System.out.println("nextInt: " + intScanner.nextInt());
// => nextInt: 42
System.out.println("-7: " + intScanner.hasNextInt());
// => -7: true
System.out.println("nextInt: " + intScanner.nextInt());
// => nextInt: -7
System.out.println("默认十进制下的 ff: " + intScanner.hasNextInt());
// => 默认十进制下的 ff: false
System.out.println("十六进制的 ff: " + intScanner.hasNextInt(16));
// => 十六进制的 ff: true
System.out.println("nextInt(16): " + intScanner.nextInt(16));
// => nextInt(16): 255
System.out.println("十六进制下的 g: " + intScanner.hasNextInt(16));
// => 十六进制下的 g: false
```
<!-- /doctest -->

**关闭后调用**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextInt-closed -->
```java
Scanner closedInt = new Scanner("1");
closedInt.close();
try {
    closedInt.hasNextInt();
} catch (IllegalStateException e) {
    System.out.println("关闭后: " + e.getClass().getSimpleName());
// => 关闭后: IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#hasNextInt, java.util.Scanner#hasNextInt-int}}

## 参见

- {{Jref java.util.Scanner#nextInt}} —— 把下一个 token 读成 `int`
- {{Jref java.util.Scanner#hasNextShort}} —— 判断下一个 token 是否为 `short`
- {{Jref java.util.Scanner#hasNextLong}} —— 判断下一个 token 是否为 `long`
- [`Scanner`](../index.md) —— 这个类型的全部成员
