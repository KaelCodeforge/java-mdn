---
title: nextFloat()
compat: java.util.Scanner#nextFloat
---

# nextFloat()

```java
public float nextFloat()
```

## 描述

`Scanner` 的 **`nextFloat`** 读取下一个 token 并解析为 `float`。转换成功后扫描位置前进到 token 之后；token 不能转成合法 `float` 时抛 `InputMismatchException`，且不消耗该 token。

token 需匹配浮点语法（`Float` 正则表达式，包括十进制小数、科学计数法、十六进制浮点以及本地化的 NaN / Infinity 字符串）。转换时先去掉区域相关的前缀、分组分隔符和后缀，把非 ASCII 数字映射为 ASCII 数字，必要时补上负号，再交给 `Float.parseFloat`。匹配到本地化的 NaN 或无穷大字符串时，会分别向 `Float.parseFloat` 传入 `"Nan"` 或 `"Infinity"`。

## 返回值

返回从输入中扫描到的 `float` 值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 下一个 token 不匹配浮点语法，或超出可表示范围 | `InputMismatchException` |
| 输入已经耗尽 | `NoSuchElementException` |
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**读取 float**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextFloat-basic -->
```java
Scanner floats = new Scanner("1.5 -0.25 3.4e2").useLocale(Locale.US);
System.out.println("1.5 -> " + floats.nextFloat());
// => 1.5 -> 1.5
System.out.println("-0.25 -> " + floats.nextFloat());
// => -0.25 -> -0.25
System.out.println("3.4e2 -> " + floats.nextFloat());
// => 3.4e2 -> 340.0
```
<!-- /doctest -->

**非法 token、耗尽与关闭**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextFloat-errors -->
```java
Scanner badFloat = new Scanner("1.2.3");
try {
    badFloat.nextFloat();
} catch (InputMismatchException e) {
    System.out.println("非法 float -> " + e.getClass().getSimpleName());
// => 非法 float -> InputMismatchException
}
Scanner emptyFloat = new Scanner("");
try {
    emptyFloat.nextFloat();
} catch (NoSuchElementException e) {
    System.out.println("输入耗尽 -> " + e.getClass().getSimpleName());
// => 输入耗尽 -> NoSuchElementException
}
Scanner closedFloat = new Scanner("1.0");
closedFloat.close();
try {
    closedFloat.nextFloat();
} catch (IllegalStateException e) {
    System.out.println("已关闭 -> " + e.getClass().getSimpleName());
// => 已关闭 -> IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#nextFloat}}

## 参见

- {{Jref java.util.Scanner#nextDouble}} —— 返回 `double` 的同类方法
- {{Jref java.util.Scanner#useLocale}} —— 切换小数分隔符等区域格式
- [`Scanner`](../index.md) —— 这个类型的全部成员
