---
title: reset()
compat: java.util.Scanner#reset
---

# reset()

```java
public Scanner reset()
```

## 描述

`Scanner` 的 **`reset`** 重置扫描器：丢弃之前通过 `useDelimiter`、`useLocale` 或 `useRadix` 修改过的显式状态，恢复到初始配置。

`scanner.reset()` 的效果与依次执行下面三条调用完全相同：

```java
scanner.useDelimiter("\\p{javaWhitespace}+")
       .useLocale(Locale.getDefault(Locale.Category.FORMAT))
       .useRadix(10);
```

也就是定界符恢复为默认空白、区域恢复为初始区域、基数恢复为 10。

## 返回值

返回这个扫描器本身（`this`），便于链式调用或接着读取；返回的对象与调用 `reset()` 前的引用是同一个，不是副本。

## 示例

**修改后重置并检查返回自身**

<!-- doctest java/util/Scanner/ScannerJob028.java#reset-basic -->
```java
Scanner resetScanner = new Scanner("10");
resetScanner.useRadix(16).useDelimiter(",");
System.out.println("修改后 radix()=" + resetScanner.radix()
        + "，delimiter()=" + resetScanner.delimiter().pattern());
// => 修改后 radix()=16，delimiter()=,
Scanner returned = resetScanner.reset();
System.out.println("reset() 返回自身 -> " + (returned == resetScanner));
// => reset() 返回自身 -> true
System.out.println("reset 后 radix() -> " + resetScanner.radix());
// => reset 后 radix() -> 10
System.out.println("reset 后 delimiter() -> " + resetScanner.delimiter().pattern());
// => reset 后 delimiter() -> \p{javaWhitespace}+
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#reset}}

## 参见

- {{Jref java.util.Scanner#useDelimiter}} —— 设置定界符
- {{Jref java.util.Scanner#useLocale}} —— 设置区域
- {{Jref java.util.Scanner#useRadix}} —— 设置默认基数
- [`Scanner`](../index.md) —— 这个类型的全部成员
