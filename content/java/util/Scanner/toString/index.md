---
title: toString()
compat: java.util.Scanner#toString
---

# toString()

```java
public String toString()
```

## 描述

`Scanner` 的 **`toString`** 返回这个扫描器的字符串表示，内容包含对调试有用的状态信息，但具体格式没有规定。

## 返回值

返回表示这个扫描器的 `String`。它包含定界符、当前位置、匹配状态、区域格式等调试信息；由于精确格式是未指定的，不要依赖它的具体排版或字段来写解析逻辑，只适合排查问题时打印或查看。

## 示例

**打印可用于调试的字符串表示**

<!-- doctest java/util/Scanner/ScannerJob028.java#toString-basic -->
```java
Scanner toStringScanner = new Scanner("hello world");
String repr = toStringScanner.toString();
System.out.println("以 java.util.Scanner[ 开头 -> " + repr.startsWith("java.util.Scanner["));
// => 以 java.util.Scanner[ 开头 -> true
System.out.println("包含 delimiters 信息 -> " + repr.contains("delimiters="));
// => 包含 delimiters 信息 -> true
toStringScanner.next();
System.out.println("读取 token 后包含 position 信息 -> "
        + toStringScanner.toString().contains("position="));
// => 读取 token 后包含 position 信息 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#toString}}

## 参见

- {{Jref java.util.Scanner#delimiter}} —— 查看当前的定界符模式
- {{Jref java.util.Scanner#locale}} —— 查看当前使用的区域
- [`Scanner`](../index.md) —— 这个类型的全部成员
