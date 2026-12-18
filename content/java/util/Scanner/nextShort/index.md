---
title: nextShort()
compat: java.util.Scanner#nextShort
---

# nextShort()

```java
public short nextShort()
public short nextShort(int radix)
```

## 描述

`Scanner` 的 **`nextShort`** 把下一个 token 解析为 `short`，匹配成功后扫描位置前进到 token 之后。无参重载使用扫描器的默认基数，带 `radix` 的重载按指定基数解释该 token。

`nextShort()` 的行为与 `nextShort(radix)` 完全相同，其中 `radix` 是扫描器的默认基数（初始为 10）。

解析时，token 会先去掉与区域相关的正负前缀、分组分隔符和后缀，非 ASCII 数字经 `Character.digit` 映射为 ASCII 数字，再交给 `Short.parseShort(String, int)` 按对应基数转换。

## 参数

<dl class="api-list">
<dt><code>radix</code></dt>
<dd>解析 token 时使用的基数（进制），仅带参重载有该参数。</dd>
</dl>

## 返回值

返回从输入中扫描到的 `short` 值。若 token 不匹配整数语法或超出 `short` 范围（-32768 到 32767），则不会返回，而是抛 `InputMismatchException`，且该 token 留在输入中不被跳过。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 下一个 token 不匹配整数语法，或结果超出 `short` 范围 | `InputMismatchException` |
| 输入已经耗尽 | `NoSuchElementException` |
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**默认基数读取**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextShort-basic -->
```java
Scanner shorts = new Scanner("32767 -12");
System.out.println("nextShort() -> " + shorts.nextShort());
// => nextShort() -> 32767
System.out.println("nextShort() -> " + shorts.nextShort());
// => nextShort() -> -12
```
<!-- /doctest -->

**指定基数读取**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextShort-radix -->
```java
Scanner hexShorts = new Scanner("7fff 10");
System.out.println("nextShort(16) 读 7fff -> " + hexShorts.nextShort(16));
// => nextShort(16) 读 7fff -> 32767
System.out.println("nextShort(2) 读 10 -> " + hexShorts.nextShort(2));
// => nextShort(2) 读 10 -> 2
```
<!-- /doctest -->

**越界、非法 token、耗尽与关闭**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextShort-errors -->
```java
Scanner bigShort = new Scanner("40000");
try {
    bigShort.nextShort();
} catch (InputMismatchException e) {
    System.out.println("超出 short 范围 -> " + e.getClass().getSimpleName());
// => 超出 short 范围 -> InputMismatchException
}
Scanner badShort = new Scanner("abc");
try {
    badShort.nextShort();
} catch (InputMismatchException e) {
    System.out.println("非整数 token -> " + e.getClass().getSimpleName());
// => 非整数 token -> InputMismatchException
}
Scanner emptyShort = new Scanner("");
try {
    emptyShort.nextShort();
} catch (NoSuchElementException e) {
    System.out.println("输入耗尽 -> " + e.getClass().getSimpleName());
// => 输入耗尽 -> NoSuchElementException
}
Scanner closedShort = new Scanner("1");
closedShort.close();
try {
    closedShort.nextShort();
} catch (IllegalStateException e) {
    System.out.println("已关闭 -> " + e.getClass().getSimpleName());
// => 已关闭 -> IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#nextShort, java.util.Scanner#nextShort-int}}

## 参见

- {{Jref java.util.Scanner#nextByte}} —— 同一语法家族，范围更小
- {{Jref java.util.Scanner#nextInt}} —— 读取 `int`
- {{Jref java.util.Scanner#useRadix}} —— 修改扫描器的默认基数
- [`Scanner`](../index.md) —— 这个类型的全部成员
