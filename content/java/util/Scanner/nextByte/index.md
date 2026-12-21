---
title: nextByte()
compat: java.util.Scanner#nextByte
---

# nextByte()

```java
public byte nextByte()
public byte nextByte(int radix)
```

## 描述

`Scanner` 的 **`nextByte`** 把下一个 token 解析为 `byte`，匹配成功后扫描位置前进到 token 之后。无参重载使用扫描器的默认基数，带 `radix` 的重载按指定基数解释该 token。

`nextByte()` 的行为与 `nextByte(radix)` 完全相同，其中 `radix` 是扫描器的默认基数（初始为 10）。

解析时，token 会先去掉与区域相关的正负前缀、分组分隔符和后缀，非 ASCII 数字经 `Character.digit` 映射为 ASCII 数字，再交给 `Byte.parseByte(String, int)` 按对应基数转换。

## 参数

<dl class="api-list">
<dt><code>radix</code></dt>
<dd>解析 token 时使用的基数（进制），仅带参重载有该参数。</dd>
</dl>

## 返回值

返回从输入中扫描到的 `byte` 值。若 token 不匹配整数语法或超出 `byte` 范围（-128 到 127），则不会返回，而是抛 `InputMismatchException`，且该 token 留在输入中不被跳过。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 下一个 token 不匹配整数语法，或结果超出 `byte` 范围 | `InputMismatchException` |
| 输入已经耗尽 | `NoSuchElementException` |
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**默认基数读取**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextByte-basic -->
```java
Scanner bytes = new Scanner("-12 127");
System.out.println("nextByte() -> " + bytes.nextByte());
// => nextByte() -> -12
System.out.println("nextByte() -> " + bytes.nextByte());
// => nextByte() -> 127
```
<!-- /doctest -->

**指定基数读取**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextByte-radix -->
```java
Scanner hexByte = new Scanner("7f 10");
System.out.println("nextByte(16) 读 7f -> " + hexByte.nextByte(16));
// => nextByte(16) 读 7f -> 127
System.out.println("nextByte(2) 读 10 -> " + hexByte.nextByte(2));
// => nextByte(2) 读 10 -> 2
```
<!-- /doctest -->

**越界、非法 token、耗尽与关闭**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextByte-errors -->
```java
Scanner bigByte = new Scanner("128");
try {
    bigByte.nextByte();
} catch (InputMismatchException e) {
    System.out.println("超出 byte 范围 -> " + e.getClass().getSimpleName());
// => 超出 byte 范围 -> InputMismatchException
}
Scanner badByte = new Scanner("abc");
try {
    badByte.nextByte();
} catch (InputMismatchException e) {
    System.out.println("非数字 token -> " + e.getClass().getSimpleName());
// => 非数字 token -> InputMismatchException
}
Scanner emptyByte = new Scanner("");
try {
    emptyByte.nextByte();
} catch (NoSuchElementException e) {
    System.out.println("输入耗尽 -> " + e.getClass().getSimpleName());
// => 输入耗尽 -> NoSuchElementException
}
Scanner closedByte = new Scanner("1");
closedByte.close();
try {
    closedByte.nextByte();
} catch (IllegalStateException e) {
    System.out.println("已关闭 -> " + e.getClass().getSimpleName());
// => 已关闭 -> IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#nextByte, java.util.Scanner#nextByte-int}}

## 参见

- {{Jref java.util.Scanner#nextShort}} —— 同一语法家族，范围更大
- {{Jref java.util.Scanner#useRadix}} —— 修改扫描器的默认基数
- [`Scanner`](../index.md) —— 这个类型的全部成员
