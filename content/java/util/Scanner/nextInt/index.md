---
title: nextInt()
compat: java.util.Scanner#nextInt
---

# nextInt()

```java
public int nextInt()
public int nextInt(int radix)
```

## 描述

`Scanner` 的 **`nextInt`** 把下一个 token 解析为 `int`，匹配成功后扫描位置前进到 token 之后。无参重载使用扫描器的默认基数，带 `radix` 的重载按指定基数解释该 token。

`nextInt()` 的行为与 `nextInt(radix)` 完全相同，其中 `radix` 是扫描器的默认基数（初始为 10）。

解析时，token 会先去掉与区域相关的正负前缀、分组分隔符和后缀，非 ASCII 数字经 `Character.digit` 映射为 ASCII 数字，再交给 `Integer.parseInt(String, int)` 按对应基数转换。

## 参数

<dl class="api-list">
<dt><code>radix</code></dt>
<dd>解析 token 时使用的基数（进制），仅带参重载有该参数。</dd>
</dl>

## 返回值

返回从输入中扫描到的 `int` 值。若 token 不匹配整数语法或超出 `int` 范围，则不会返回，而是抛 `InputMismatchException`，且该 token 留在输入中不被跳过。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 下一个 token 不匹配整数语法，或结果超出 `int` 范围 | `InputMismatchException` |
| 输入已经耗尽 | `NoSuchElementException` |
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**默认基数读取**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextInt-basic -->
```java
Scanner ints = new Scanner("42 -7 0");
System.out.println("nextInt() -> " + ints.nextInt());
// => nextInt() -> 42
System.out.println("nextInt() -> " + ints.nextInt());
// => nextInt() -> -7
System.out.println("nextInt() -> " + ints.nextInt());
// => nextInt() -> 0
```
<!-- /doctest -->

**指定基数读取**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextInt-radix -->
```java
Scanner hexInts = new Scanner("ff 1a");
System.out.println("nextInt(16) 读 ff -> " + hexInts.nextInt(16));
// => nextInt(16) 读 ff -> 255
System.out.println("nextInt(16) 读 1a -> " + hexInts.nextInt(16));
// => nextInt(16) 读 1a -> 26
```
<!-- /doctest -->

**越界、非法 token、耗尽与关闭**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextInt-errors -->
```java
Scanner bigInt = new Scanner("3000000000");
try {
    bigInt.nextInt();
} catch (InputMismatchException e) {
    System.out.println("超出 int 范围 -> " + e.getClass().getSimpleName());
// => 超出 int 范围 -> InputMismatchException
}
System.out.println("失败后 token 仍在 -> " + bigInt.next());
// => 失败后 token 仍在 -> 3000000000
Scanner badInt = new Scanner("12.5");
try {
    badInt.nextInt();
} catch (InputMismatchException e) {
    System.out.println("非整数 token -> " + e.getClass().getSimpleName());
// => 非整数 token -> InputMismatchException
}
Scanner emptyInt = new Scanner("");
try {
    emptyInt.nextInt();
} catch (NoSuchElementException e) {
    System.out.println("输入耗尽 -> " + e.getClass().getSimpleName());
// => 输入耗尽 -> NoSuchElementException
}
Scanner closedInt = new Scanner("1");
closedInt.close();
try {
    closedInt.nextInt();
} catch (IllegalStateException e) {
    System.out.println("已关闭 -> " + e.getClass().getSimpleName());
// => 已关闭 -> IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#nextInt, java.util.Scanner#nextInt-int}}

## 参见

- {{Jref java.util.Scanner#nextLong}} —— 同一语法家族，范围更大
- {{Jref java.util.Scanner#next}} —— 读取字符串 token
- {{Jref java.util.Scanner#useRadix}} —— 修改扫描器的默认基数
- [`Scanner`](../index.md) —— 这个类型的全部成员
