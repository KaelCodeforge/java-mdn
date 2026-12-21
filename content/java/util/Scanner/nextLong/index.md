---
title: nextLong()
compat: java.util.Scanner#nextLong
---

# nextLong()

```java
public long nextLong()
public long nextLong(int radix)
```

## 描述

`Scanner` 的 **`nextLong`** 把下一个 token 解析为 `long`，匹配成功后扫描位置前进到 token 之后。无参重载使用扫描器的默认基数，带 `radix` 的重载按指定基数解释该 token。

`nextLong()` 的行为与 `nextLong(radix)` 完全相同，其中 `radix` 是扫描器的默认基数（初始为 10）。

解析时，token 会先去掉与区域相关的正负前缀、分组分隔符和后缀，非 ASCII 数字经 `Character.digit` 映射为 ASCII 数字，再交给 `Long.parseLong(String, int)` 按对应基数转换。

## 参数

<dl class="api-list">
<dt><code>radix</code></dt>
<dd>解析 token 时使用的基数（进制），仅带参重载有该参数。</dd>
</dl>

## 返回值

返回从输入中扫描到的 `long` 值。若 token 不匹配整数语法或超出 `long` 范围，则不会返回，而是抛 `InputMismatchException`，且该 token 留在输入中不被跳过。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 下一个 token 不匹配整数语法，或结果超出 `long` 范围 | `InputMismatchException` |
| 输入已经耗尽 | `NoSuchElementException` |
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**默认基数读取**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextLong-basic -->
```java
Scanner longs = new Scanner("9000000000 -5");
System.out.println("nextLong() -> " + longs.nextLong());
// => nextLong() -> 9000000000
System.out.println("nextLong() -> " + longs.nextLong());
// => nextLong() -> -5
```
<!-- /doctest -->

**指定基数读取**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextLong-radix -->
```java
Scanner hexLongs = new Scanner("ffffffff 10");
System.out.println("nextLong(16) 读 ffffffff -> " + hexLongs.nextLong(16));
// => nextLong(16) 读 ffffffff -> 4294967295
System.out.println("nextLong(2) 读 10 -> " + hexLongs.nextLong(2));
// => nextLong(2) 读 10 -> 2
```
<!-- /doctest -->

**越界、非法 token、耗尽与关闭**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextLong-errors -->
```java
Scanner bigLong = new Scanner("99999999999999999999");
try {
    bigLong.nextLong();
} catch (InputMismatchException e) {
    System.out.println("超出 long 范围 -> " + e.getClass().getSimpleName());
// => 超出 long 范围 -> InputMismatchException
}
Scanner badLong = new Scanner("abc");
try {
    badLong.nextLong();
} catch (InputMismatchException e) {
    System.out.println("非整数 token -> " + e.getClass().getSimpleName());
// => 非整数 token -> InputMismatchException
}
Scanner emptyLong = new Scanner("");
try {
    emptyLong.nextLong();
} catch (NoSuchElementException e) {
    System.out.println("输入耗尽 -> " + e.getClass().getSimpleName());
// => 输入耗尽 -> NoSuchElementException
}
Scanner closedLong = new Scanner("1");
closedLong.close();
try {
    closedLong.nextLong();
} catch (IllegalStateException e) {
    System.out.println("已关闭 -> " + e.getClass().getSimpleName());
// => 已关闭 -> IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#nextLong, java.util.Scanner#nextLong-int}}

## 参见

- {{Jref java.util.Scanner#nextInt}} —— 同一语法家族，范围更小
- {{Jref java.util.Scanner#useRadix}} —— 修改扫描器的默认基数
- [`Scanner`](../index.md) —— 这个类型的全部成员
