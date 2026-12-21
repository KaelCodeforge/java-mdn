---
title: hasNextBigDecimal()
compat: java.util.Scanner#hasNextBigDecimal
---

# hasNextBigDecimal()

```java
public boolean hasNextBigDecimal()
```

## 描述

`Scanner` 的 **`hasNextBigDecimal`** 判断下一个 token 能否按 `nextBigDecimal` 的方式解释为 `BigDecimal`。

它检查下一个 token 是否匹配十进制数字的格式；扫描器**不会前进**越过任何输入。判断成功后再调用 `nextBigDecimal()` 可以取出对应的值。

## 返回值

返回 `boolean`：当且仅当下一个 token 是合法的 `BigDecimal` 时返回 `true`，否则返回 `false`。调用不会消费输入。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**合法小数、非法 token 与末尾**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextBigDecimal-basic -->
```java
Scanner decimal = new Scanner("1.25 x 3e2");
System.out.println("1.25: " + decimal.hasNextBigDecimal());
// => 1.25: true
System.out.println("nextBigDecimal: " + decimal.nextBigDecimal());
// => nextBigDecimal: 1.25
System.out.println("x: " + decimal.hasNextBigDecimal());
// => x: false
System.out.println("跳过 x: " + decimal.next());
// => 跳过 x: x
System.out.println("3e2: " + decimal.hasNextBigDecimal());
// => 3e2: true
System.out.println("nextBigDecimal: " + decimal.nextBigDecimal());
// => nextBigDecimal: 3E+2
System.out.println("末尾: " + decimal.hasNextBigDecimal());
// => 末尾: false
```
<!-- /doctest -->

**关闭后调用**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextBigDecimal-closed -->
```java
Scanner closedDecimal = new Scanner("1");
closedDecimal.close();
try {
    closedDecimal.hasNextBigDecimal();
} catch (IllegalStateException e) {
    System.out.println("关闭后: " + e.getClass().getSimpleName());
// => 关闭后: IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#hasNextBigDecimal}}

## 参见

- {{Jref java.util.Scanner#nextBigDecimal}} —— 把下一个 token 读成 `BigDecimal`
- {{Jref java.util.Scanner#hasNextBigInteger}} —— 判断下一个 token 是否为 `BigInteger`
- {{Jref java.util.Scanner#hasNextDouble}} —— 判断下一个 token 是否为 `double`
- [`Scanner`](../index.md) —— 这个类型的全部成员
