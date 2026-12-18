---
title: radix()
compat: java.util.Scanner#radix
---

# radix()

```java
public int radix()
```

## 描述

`Scanner` 的 **`radix`** 返回扫描器当前使用的默认基数（进制）。

扫描器的基数会影响其默认数字匹配正则表达式如何解析整数 token。基数初始为 10，可用 {{Jref java.util.Scanner#useRadix}} 修改，{{Jref java.util.Scanner#reset}} 会把它恢复为 10。

## 返回值

返回扫描器的默认基数，类型为 `int`。这是当前生效的状态值，不是新对象。

## 示例

**查看默认基数与修改、重置后的变化**

<!-- doctest java/util/Scanner/ScannerJob028.java#radix-basic -->
```java
Scanner radixScanner = new Scanner("10");
System.out.println("初始 radix() -> " + radixScanner.radix());
// => 初始 radix() -> 10
radixScanner.useRadix(16);
System.out.println("useRadix(16) 后 radix() -> " + radixScanner.radix());
// => useRadix(16) 后 radix() -> 16
radixScanner.reset();
System.out.println("reset() 后 radix() -> " + radixScanner.radix());
// => reset() 后 radix() -> 10
```
<!-- /doctest -->

**基数影响数字 token 的解析**

<!-- doctest java/util/Scanner/ScannerJob028.java#radix-number -->
```java
Scanner hexNumber = new Scanner("ff").useRadix(16);
System.out.println("radix()=" + hexNumber.radix() + "，nextInt()=" + hexNumber.nextInt());
// => radix()=16，nextInt()=255
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#radix}}

## 参见

- {{Jref java.util.Scanner#useRadix}} —— 设置默认基数
- {{Jref java.util.Scanner#reset}} —— 把基数恢复为 10
- [`Scanner`](../index.md) —— 这个类型的全部成员
