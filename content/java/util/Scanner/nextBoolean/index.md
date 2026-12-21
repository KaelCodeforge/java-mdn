---
title: nextBoolean()
compat: java.util.Scanner#nextBoolean
---

# nextBoolean()

```java
public boolean nextBoolean()
```

## 描述

`Scanner` 的 **`nextBoolean`** 读取下一个 token 并解析为 `boolean`：只接受大小写不敏感的 `true` 或 `false`，匹配成功后扫描位置前进到该 token 之后；token 不是合法布尔值就抛 `InputMismatchException`，并且不消耗它。

## 返回值

返回从输入中扫描到的 `boolean` 值：token 为 `true`（忽略大小写）时返回 `true`，为 `false` 时返回 `false`。解析失败时不会返回，而是抛 `InputMismatchException`，此时 token 仍留在输入中，可以改用其他方法读取或跳过。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 下一个 token 不是合法的布尔值（不是 `true` / `false`） | `InputMismatchException` |
| 输入已经耗尽 | `NoSuchElementException` |
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**读取布尔 token**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextBoolean-basic -->
```java
Scanner bools = new Scanner("true FALSE TrUe");
System.out.println("true -> " + bools.nextBoolean());
// => true -> true
System.out.println("FALSE -> " + bools.nextBoolean());
// => FALSE -> false
System.out.println("TrUe（大小写不敏感）-> " + bools.nextBoolean());
// => TrUe（大小写不敏感）-> true
```
<!-- /doctest -->

**非法 token、耗尽与关闭**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextBoolean-errors -->
```java
Scanner badBool = new Scanner("yes");
try {
    badBool.nextBoolean();
} catch (InputMismatchException e) {
    System.out.println("非法 token -> " + e.getClass().getSimpleName());
// => 非法 token -> InputMismatchException
}
System.out.println("失败后 token 未被消耗 -> " + badBool.next());
// => 失败后 token 未被消耗 -> yes
Scanner emptyBool = new Scanner("");
try {
    emptyBool.nextBoolean();
} catch (NoSuchElementException e) {
    System.out.println("输入耗尽 -> " + e.getClass().getSimpleName());
// => 输入耗尽 -> NoSuchElementException
}
Scanner closedBool = new Scanner("true");
closedBool.close();
try {
    closedBool.nextBoolean();
} catch (IllegalStateException e) {
    System.out.println("已关闭 -> " + e.getClass().getSimpleName());
// => 已关闭 -> IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#nextBoolean}}

## 参见

- {{Jref java.util.Scanner#hasNextBoolean}} —— 先判断下一个 token 是否为布尔值，不前进
- {{Jref java.util.Scanner#next}} —— 直接读取下一个字符串 token
- [`Scanner`](../index.md) —— 这个类型的全部成员
