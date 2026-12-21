---
title: hasNextShort()
compat: java.util.Scanner#hasNextShort
---

# hasNextShort()

```java
public boolean hasNextShort()
public boolean hasNextShort(int radix)
```

## 描述

`Scanner` 的 **`hasNextShort`** 判断下一个 token 能否按 `nextShort` 的方式解释为 `short`，可以按默认进制或指定进制判断。

无参版本使用扫描器的默认进制；带 `radix` 的版本用指定进制解释下一个 token。超出 `short` 范围的值也会被判为不合法。扫描器**不会前进**越过任何输入。

## 参数

<dl class="api-list">
<dt><code>radix</code></dt>
<dd>把 token 解释为 <code>short</code> 值时使用的进制。</dd>
</dl>

## 返回值

返回 `boolean`：当且仅当下一个 token 在相应进制下是合法的 `short` 值时返回 `true`，否则返回 `false`。调用不会消费输入。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**边界值、越界值与十六进制**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextShort-basic -->
```java
Scanner shortScanner = new Scanner("32767 -32768 32768 7fff");
System.out.println("32767: " + shortScanner.hasNextShort());
// => 32767: true
System.out.println("nextShort: " + shortScanner.nextShort());
// => nextShort: 32767
System.out.println("-32768: " + shortScanner.hasNextShort());
// => -32768: true
System.out.println("nextShort: " + shortScanner.nextShort());
// => nextShort: -32768
System.out.println("32768: " + shortScanner.hasNextShort());
// => 32768: false
System.out.println("跳过 32768: " + shortScanner.next());
// => 跳过 32768: 32768
System.out.println("十六进制 7fff: " + shortScanner.hasNextShort(16));
// => 十六进制 7fff: true
System.out.println("nextShort(16): " + shortScanner.nextShort(16));
// => nextShort(16): 32767
```
<!-- /doctest -->

**关闭后调用**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextShort-closed -->
```java
Scanner closedShort = new Scanner("1");
closedShort.close();
try {
    closedShort.hasNextShort();
} catch (IllegalStateException e) {
    System.out.println("关闭后: " + e.getClass().getSimpleName());
// => 关闭后: IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#hasNextShort, java.util.Scanner#hasNextShort-int}}

## 参见

- {{Jref java.util.Scanner#nextShort}} —— 把下一个 token 读成 `short`
- {{Jref java.util.Scanner#hasNextByte}} —— 判断下一个 token 是否为 `byte`
- {{Jref java.util.Scanner#hasNextInt}} —— 判断下一个 token 是否为 `int`
- [`Scanner`](../index.md) —— 这个类型的全部成员
