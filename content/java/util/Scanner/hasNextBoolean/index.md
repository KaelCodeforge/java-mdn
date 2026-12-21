---
title: hasNextBoolean()
compat: java.util.Scanner#hasNextBoolean
---

# hasNextBoolean()

```java
public boolean hasNextBoolean()
```

## 描述

`Scanner` 的 **`hasNextBoolean`** 判断下一个 token 能否解释为布尔值。

判断使用由 `true|false` 构造的、不区分大小写的模式，所以 `true`、`TRUE`、`False` 都算合法的布尔值。扫描器**不会前进**越过匹配到的输入。

## 返回值

返回 `boolean`：当且仅当下一个 token 是合法的布尔值时返回 `true`，否则返回 `false`。调用不会消费输入。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**不区分大小写与非法 token**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextBoolean-basic -->
```java
Scanner boolScanner = new Scanner("true FALSE True maybe");
System.out.println("true: " + boolScanner.hasNextBoolean());
// => true: true
System.out.println("next: " + boolScanner.next());
// => next: true
System.out.println("FALSE: " + boolScanner.hasNextBoolean());
// => FALSE: true
System.out.println("next: " + boolScanner.next());
// => next: FALSE
System.out.println("True: " + boolScanner.hasNextBoolean());
// => True: true
System.out.println("next: " + boolScanner.next());
// => next: True
System.out.println("maybe: " + boolScanner.hasNextBoolean());
// => maybe: false
```
<!-- /doctest -->

**关闭后调用**

<!-- doctest java/util/Scanner/ScannerJob027.java#hasNextBoolean-closed -->
```java
Scanner closedBoolean = new Scanner("true");
closedBoolean.close();
try {
    closedBoolean.hasNextBoolean();
} catch (IllegalStateException e) {
    System.out.println("关闭后: " + e.getClass().getSimpleName());
// => 关闭后: IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#hasNextBoolean}}

## 参见

- {{Jref java.util.Scanner#nextBoolean}} —— 把下一个 token 读成 `boolean`
- {{Jref java.util.Scanner#hasNext}} —— 判断是否还有下一个 token
- {{Jref java.util.Scanner#next}} —— 读取下一个 token
- [`Scanner`](../index.md) —— 这个类型的全部成员
