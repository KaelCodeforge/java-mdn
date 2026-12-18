---
title: match()
compat: java.util.Scanner#match
---

# match()

```java
public MatchResult match()
```

## 描述

`Scanner` 的 **`match`** 返回扫描器最近一次扫描操作产生的匹配结果 `MatchResult`。

如果没有执行过匹配，或者最近一次匹配没有成功，会抛出 `IllegalStateException`。各种 `next` 方法在正常完成而没有抛异常时会留下匹配结果：例如调用 `nextInt` 成功返回后，`match()` 返回对 `Integer` 正则表达式搜索的匹配结果；`findInLine`、`findWithinHorizon`、`skip` 成功时也会留下匹配结果。

## 返回值

返回最近一次匹配的 `MatchResult`，可以用 `group()`、`group(int)`、`start()`、`end()`、`groupCount()` 等读取匹配文本与位置（`group(0)` 是整体匹配，`group(1)` 起是捕获组）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 没有可用的匹配结果（尚未匹配或最近一次匹配失败） | `IllegalStateException` |

## 示例

**查找后的捕获组与失败后的匹配结果**

<!-- doctest java/util/Scanner/ScannerJob027.java#match-basic -->
```java
Scanner matchScanner = new Scanner("id=42 name=alice");
try {
    matchScanner.match();
} catch (IllegalStateException e) {
    System.out.println("还没有匹配结果: " + e.getClass().getSimpleName());
// => 还没有匹配结果: IllegalStateException
}
System.out.println("findInLine: " + matchScanner.findInLine("id=(\\d+)"));
// => findInLine: id=42
MatchResult matchResult = matchScanner.match();
System.out.println("group(): " + matchResult.group());
// => group(): id=42
System.out.println("group(1): " + matchResult.group(1));
// => group(1): 42
System.out.println("groupCount: " + matchResult.groupCount());
// => groupCount: 1
System.out.println("start/end: " + matchResult.start() + "/" + matchResult.end());
// => start/end: 0/5
System.out.println("失败的查找: " + matchScanner.findInLine("zzz"));
// => 失败的查找: null
try {
    matchScanner.match();
} catch (IllegalStateException e) {
    System.out.println("失败后 match(): " + e.getClass().getSimpleName());
// => 失败后 match(): IllegalStateException
}
```
<!-- /doctest -->

**数值扫描后的匹配结果**

<!-- doctest java/util/Scanner/ScannerJob027.java#match-next -->
```java
Scanner afterNext = new Scanner("123 abc");
System.out.println("nextInt: " + afterNext.nextInt());
// => nextInt: 123
System.out.println("nextInt 后 match().group(): " + afterNext.match().group());
// => nextInt 后 match().group(): 123
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#match}}

## 参见

- {{Jref java.util.Scanner#findInLine}} —— 在当前行查找模式并留下匹配结果
- {{Jref java.util.Scanner#findWithinHorizon}} —— 在指定范围内查找模式
- {{Jref java.util.Scanner#next}} —— 部分 `next` 方法会留下匹配结果
- [`Scanner`](../index.md) —— 这个类型的全部成员
