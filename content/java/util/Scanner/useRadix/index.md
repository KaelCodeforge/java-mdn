---
title: useRadix()
compat: java.util.Scanner#useRadix
---

# useRadix()

```java
public Scanner useRadix(int radix)
```

## 描述

`Scanner` 的 **`useRadix`** 设置扫描器的默认基数（进制）。基数会影响数字匹配正则表达式如何解释后续读取的数字 token。

基数初始为 10；调用 {{Jref java.util.Scanner#reset}} 会把它恢复为 10。

## 参数

<dl class="api-list">
<dt><code>radix</code></dt>
<dd>解析数字时使用的基数，合法范围是 <code>Character.MIN_RADIX</code>（2）到 <code>Character.MAX_RADIX</code>（36）。</dd>
</dl>

## 返回值

返回这个扫描器本身（`this`），便于链式调用；返回的是原对象，不是副本。基数非法时不会返回。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `radix` 小于 `Character.MIN_RADIX` 或大于 `Character.MAX_RADIX` | `IllegalArgumentException` |

## 示例

**设置基数并按该基数读取数字**

<!-- doctest java/util/Scanner/ScannerJob028.java#useRadix-basic -->
```java
Scanner useHex = new Scanner("ff");
Scanner useHexSame = useHex.useRadix(16);
System.out.println("useRadix() 返回自身 -> " + (useHexSame == useHex));
// => useRadix() 返回自身 -> true
System.out.println("radix() -> " + useHex.radix());
// => radix() -> 16
System.out.println("16 进制 ff -> " + useHex.nextInt());
// => 16 进制 ff -> 255
```
<!-- /doctest -->

**非法基数**

<!-- doctest java/util/Scanner/ScannerJob028.java#useRadix-errors -->
```java
Scanner badRadix = new Scanner("1");
try {
    badRadix.useRadix(1);
} catch (IllegalArgumentException e) {
    System.out.println("radix=1 -> " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => radix=1 -> IllegalArgumentException，消息 radix:1
}
try {
    badRadix.useRadix(37);
} catch (IllegalArgumentException e) {
    System.out.println("radix=37 -> " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => radix=37 -> IllegalArgumentException，消息 radix:37
}
System.out.println("失败后 radix() 仍是 -> " + badRadix.radix());
// => 失败后 radix() 仍是 -> 10
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#useRadix}}

## 参见

- {{Jref java.util.Scanner#radix}} —— 查看当前默认基数
- {{Jref java.util.Scanner#reset}} —— 把基数恢复为 10
- [`Scanner`](../index.md) —— 这个类型的全部成员
