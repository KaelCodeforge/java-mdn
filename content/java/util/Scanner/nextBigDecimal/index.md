---
title: nextBigDecimal()
compat: java.util.Scanner#nextBigDecimal
---

# nextBigDecimal()

```java
public BigDecimal nextBigDecimal()
```

## 描述

`Scanner` 的 **`nextBigDecimal`** 把输入的下一个 token 扫描为 `BigDecimal`。

如果下一个 token 匹配 `Decimal` 正则表达式，会把 token 去掉所有分组分隔符、通过 `Character.digit` 把非 ASCII 数字映射成 ASCII 数字，再把结果字符串传给 `BigDecimal(String)` 构造器得到值，并让扫描器越过匹配到的输入。如果 token 不匹配十进制数字格式或超出范围，扫描器不会越过导致异常的 token，该 token 仍可用其他方法读取或跳过。

## 返回值

返回从输入扫描得到的 `BigDecimal`。token 无法解释为 `BigDecimal` 时抛 `InputMismatchException`，输入耗尽时抛 `NoSuchElementException`，扫描器已关闭时抛 `IllegalStateException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 下一个 token 不匹配 `Decimal` 正则表达式，或超出范围 | `InputMismatchException` |
| 输入已经耗尽 | `NoSuchElementException` |
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**小数、科学计数法、错误 token 与关闭**

<!-- doctest java/util/Scanner/ScannerJob027.java#nextBigDecimal-basic -->
```java
Scanner bigDecimal = new Scanner("123.45 2e3 x");
System.out.println("1: " + bigDecimal.nextBigDecimal().toPlainString());
// => 1: 123.45
System.out.println("2: " + bigDecimal.nextBigDecimal().toPlainString());
// => 2: 2000
try {
    bigDecimal.nextBigDecimal();
} catch (InputMismatchException e) {
    System.out.println("非数字: " + e.getClass().getSimpleName());
// => 非数字: InputMismatchException
}
System.out.println("失败后 token 仍在: " + bigDecimal.next());
// => 失败后 token 仍在: x
try {
    bigDecimal.nextBigDecimal();
} catch (NoSuchElementException e) {
    System.out.println("输入耗尽: " + e.getClass().getSimpleName());
// => 输入耗尽: NoSuchElementException
}
Scanner closedBigDecimal = new Scanner("1");
closedBigDecimal.close();
try {
    closedBigDecimal.nextBigDecimal();
} catch (IllegalStateException e) {
    System.out.println("关闭后: " + e.getClass().getSimpleName());
// => 关闭后: IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#nextBigDecimal}}

## 参见

- {{Jref java.util.Scanner#hasNextBigDecimal}} —— 判断下一个 token 是否为 `BigDecimal`
- {{Jref java.util.Scanner#nextBigInteger}} —— 读取 `BigInteger`
- {{Jref java.util.Scanner#nextDouble}} —— 读取 `double`
- [`Scanner`](../index.md) —— 这个类型的全部成员
