---
title: hasNextDouble()
compat: java.util.Scanner#hasNextDouble
---

# hasNextDouble()

```java
public boolean hasNextDouble()
```

## 描述

`Scanner` 的 **`hasNextDouble`** 判断下一个 token 能否按 `nextDouble` 的方式解释为 `double`。

合法的浮点值包括普通小数、科学计数法、十六进制浮点字面量以及 `NaN`、`Infinity` 等。扫描器**不会前进**越过任何输入。

## 返回值

返回 `boolean`：当且仅当下一个 token 是合法的 `double` 值时返回 `true`，否则返回 `false`。调用不会消费输入。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**小数、NaN 与非法 token**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextDouble-basic -->
```java
Scanner doubleScanner = new Scanner("3.14 NaN abc");
System.out.println("3.14: " + doubleScanner.hasNextDouble());
// => 3.14: true
System.out.println("nextDouble: " + doubleScanner.nextDouble());
// => nextDouble: 3.14
System.out.println("NaN: " + doubleScanner.hasNextDouble());
// => NaN: true
double nan = doubleScanner.nextDouble();
System.out.println("解析为 NaN: " + Double.isNaN(nan));
// => 解析为 NaN: true
System.out.println("abc: " + doubleScanner.hasNextDouble());
// => abc: false
```
<!-- /doctest -->

**关闭后调用**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextDouble-closed -->
```java
Scanner closedDouble = new Scanner("1.0");
closedDouble.close();
try {
    closedDouble.hasNextDouble();
} catch (IllegalStateException e) {
    System.out.println("关闭后: " + e.getClass().getSimpleName());
// => 关闭后: IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#hasNextDouble}}

## 参见

- {{Jref java.util.Scanner#nextDouble}} —— 把下一个 token 读成 `double`
- {{Jref java.util.Scanner#hasNextFloat}} —— 判断下一个 token 是否为 `float`
- {{Jref java.util.Scanner#hasNextBigDecimal}} —— 判断下一个 token 是否为 `BigDecimal`
- [`Scanner`](../index.md) —— 这个类型的全部成员
