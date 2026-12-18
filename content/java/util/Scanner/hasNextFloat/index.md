---
title: hasNextFloat()
compat: java.util.Scanner#hasNextFloat
---

# hasNextFloat()

```java
public boolean hasNextFloat()
```

## 描述

`Scanner` 的 **`hasNextFloat`** 判断下一个 token 能否按 `nextFloat` 的方式解释为 `float`。

判断依据与 `nextFloat` 相同，支持普通小数、科学计数法、十六进制浮点字面量以及 `NaN`、`Infinity` 等。扫描器**不会前进**越过任何输入。

## 返回值

返回 `boolean`：当且仅当下一个 token 是合法的 `float` 值时返回 `true`，否则返回 `false`。调用不会消费输入。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**合法与非法 token**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextFloat-basic -->
```java
Scanner floatScanner = new Scanner("2.5 -1.5 abc");
System.out.println("2.5: " + floatScanner.hasNextFloat());
// => 2.5: true
System.out.println("nextFloat: " + floatScanner.nextFloat());
// => nextFloat: 2.5
System.out.println("-1.5: " + floatScanner.hasNextFloat());
// => -1.5: true
System.out.println("nextFloat: " + floatScanner.nextFloat());
// => nextFloat: -1.5
System.out.println("abc: " + floatScanner.hasNextFloat());
// => abc: false
```
<!-- /doctest -->

**关闭后调用**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextFloat-closed -->
```java
Scanner closedFloat = new Scanner("1.0");
closedFloat.close();
try {
    closedFloat.hasNextFloat();
} catch (IllegalStateException e) {
    System.out.println("关闭后: " + e.getClass().getSimpleName());
// => 关闭后: IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#hasNextFloat}}

## 参见

- {{Jref java.util.Scanner#nextFloat}} —— 把下一个 token 读成 `float`
- {{Jref java.util.Scanner#hasNextDouble}} —— 判断下一个 token 是否为 `double`
- {{Jref java.util.Scanner#hasNext}} —— 判断是否还有下一个 token
- [`Scanner`](../index.md) —— 这个类型的全部成员
