---
title: nextLine()
compat: java.util.Scanner#nextLine
---

# nextLine()

```java
public String nextLine()
```

## 描述

`Scanner` 的 **`nextLine`** 让扫描器越过当前行并返回被跳过的内容：返回当前行剩余部分（不含行尾分隔符），并把位置设到下一行开头。

由于本方法会一直搜索输入中的行分隔符，如果当前输入里还没有行分隔符，它可能为了等这一行而缓冲全部输入。如果扫描器刚做完 `nextInt` 这类按 token 读取的操作、位置停在行尾分隔符之前，紧接着的 `nextLine` 会返回空字符串 `""`。

## 返回值

返回被越过的那一行内容，字符串末尾不含行分隔符。返回的是新读取的字符串，不是扫描器内部持有的原对象。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 找不到下一行（输入已耗尽） | `NoSuchElementException` |
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**按行读取**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextLine-basic -->
```java
Scanner lines = new Scanner("第一行\n第二行\r\n第三行");
System.out.println("第 1 行 -> " + lines.nextLine());
// => 第 1 行 -> 第一行
System.out.println("第 2 行 -> " + lines.nextLine());
// => 第 2 行 -> 第二行
System.out.println("第 3 行 -> " + lines.nextLine());
// => 第 3 行 -> 第三行
```
<!-- /doctest -->

**与 token 读取混用**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextLine-mixed -->
```java
Scanner mixed = new Scanner("42\nhello");
System.out.println("nextInt() -> " + mixed.nextInt());
// => nextInt() -> 42
System.out.println("nextInt 后 nextLine() 得到行内剩余内容 -> [" + mixed.nextLine() + "]");
// => nextInt 后 nextLine() 得到行内剩余内容 -> []
System.out.println("再调 nextLine() -> " + mixed.nextLine());
// => 再调 nextLine() -> hello
```
<!-- /doctest -->

**耗尽与关闭**

<!-- doctest java/util/Scanner/ScannerJob028.java#nextLine-errors -->
```java
Scanner emptyLine = new Scanner("");
try {
    emptyLine.nextLine();
} catch (NoSuchElementException e) {
    System.out.println("没有下一行 -> " + e.getClass().getSimpleName());
// => 没有下一行 -> NoSuchElementException
}
Scanner closedLine = new Scanner("x");
closedLine.close();
try {
    closedLine.nextLine();
} catch (IllegalStateException e) {
    System.out.println("已关闭 -> " + e.getClass().getSimpleName());
// => 已关闭 -> IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#nextLine}}

## 参见

- {{Jref java.util.Scanner#next}} —— 按定界符读取下一个 token
- {{Jref java.util.Scanner#hasNextLine}} —— 判断是否还有下一行
- [`Scanner`](../index.md) —— 这个类型的全部成员
