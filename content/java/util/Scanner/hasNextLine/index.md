---
title: hasNextLine()
compat: java.util.Scanner#hasNextLine
---

# hasNextLine()

```java
public boolean hasNextLine()
```

## 描述

`Scanner` 的 **`hasNextLine`** 判断输入中是否还有下一行。

这个方法可能会阻塞等待输入；它**不会前进**越过任何输入，因此连续多次调用会得到相同的结果，直到真正读取这一行。

## 返回值

返回 `boolean`：当且仅当还有一行输入时返回 `true`，否则返回 `false`。调用不会消费输入。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**逐行判断与不前进**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextLine-basic -->
```java
Scanner lineScanner = new Scanner("line1\nline2");
System.out.println("第一行: " + lineScanner.hasNextLine());
// => 第一行: true
System.out.println("再调不前进: " + lineScanner.hasNextLine());
// => 再调不前进: true
System.out.println("nextLine: " + lineScanner.nextLine());
// => nextLine: line1
System.out.println("第二行: " + lineScanner.hasNextLine());
// => 第二行: true
System.out.println("nextLine: " + lineScanner.nextLine());
// => nextLine: line2
System.out.println("结束: " + lineScanner.hasNextLine());
// => 结束: false
```
<!-- /doctest -->

**关闭后调用**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextLine-closed -->
```java
Scanner closedLine = new Scanner("a");
closedLine.close();
try {
    closedLine.hasNextLine();
} catch (IllegalStateException e) {
    System.out.println("关闭后: " + e.getClass().getSimpleName());
// => 关闭后: IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#hasNextLine}}

## 参见

- {{Jref java.util.Scanner#nextLine}} —— 读取并消费下一行
- {{Jref java.util.Scanner#hasNext}} —— 判断是否还有下一个 token
- {{Jref java.util.Scanner#findWithinHorizon}} —— 按范围查找模式
- [`Scanner`](../index.md) —— 这个类型的全部成员
