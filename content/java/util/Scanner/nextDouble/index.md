---
title: nextDouble()
compat: java.util.Scanner#nextDouble
---

# nextDouble()

```java
public double nextDouble()
```

## 描述

`Scanner` 的 **`nextDouble`** 读取下一个 token 并解析为 `double`。转换成功后扫描位置前进到 token 之后；token 不能转成合法 `double` 时抛 `InputMismatchException`，且不消耗该 token。

token 需匹配浮点语法（`Float` 正则表达式，包括十进制小数、科学计数法、十六进制浮点以及本地化的 NaN / Infinity 字符串）。转换时先去掉区域相关的前缀、分组分隔符和后缀，把非 ASCII 数字映射为 ASCII 数字，必要时补上负号，再交给 `Double.parseDouble`。匹配到本地化的 NaN 或无穷大字符串时，会分别向 `Double.parseDouble` 传入 `"Nan"` 或 `"Infinity"`。

## 返回值

返回从输入中扫描到的 `double` 值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 下一个 token 不匹配浮点语法，或超出可表示范围 | `InputMismatchException` |
| 输入已经耗尽 | `NoSuchElementException` |
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**读取常规值与特殊值**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextDouble-basic -->
```java
Scanner doubles = new Scanner("3.14 -2.5e2 NaN Infinity").useLocale(Locale.US);
System.out.println("3.14 -> " + doubles.nextDouble());
// => 3.14 -> 3.14
System.out.println("-2.5e2 -> " + doubles.nextDouble());
// => -2.5e2 -> -250.0
System.out.println("NaN -> " + doubles.nextDouble());
// => NaN -> NaN
System.out.println("Infinity -> " + doubles.nextDouble());
// => Infinity -> Infinity
```
<!-- /doctest -->

**非法 token、耗尽与关闭**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextDouble-errors -->
```java
Scanner badDouble = new Scanner("1.2.3");
try {
    badDouble.nextDouble();
} catch (InputMismatchException e) {
    System.out.println("非法 double -> " + e.getClass().getSimpleName());
// => 非法 double -> InputMismatchException
}
Scanner emptyDouble = new Scanner("");
try {
    emptyDouble.nextDouble();
} catch (NoSuchElementException e) {
    System.out.println("输入耗尽 -> " + e.getClass().getSimpleName());
// => 输入耗尽 -> NoSuchElementException
}
Scanner closedDouble = new Scanner("1.0");
closedDouble.close();
try {
    closedDouble.nextDouble();
} catch (IllegalStateException e) {
    System.out.println("已关闭 -> " + e.getClass().getSimpleName());
// => 已关闭 -> IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#nextDouble}}

## 参见

- {{Jref java.util.Scanner#nextFloat}} —— 返回 `float` 的同类方法
- {{Jref java.util.Scanner#useLocale}} —— 切换小数分隔符等区域格式
- [`Scanner`](../index.md) —— 这个类型的全部成员
