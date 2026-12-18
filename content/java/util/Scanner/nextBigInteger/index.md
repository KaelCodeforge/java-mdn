---
title: nextBigInteger()
compat: java.util.Scanner#nextBigInteger
---

# nextBigInteger()

`Scanner` 的 **`nextBigInteger`** 把输入的下一个 token 扫描为 `BigInteger`，可以按默认进制或指定进制解释。

```java
public BigInteger nextBigInteger()
public BigInteger nextBigInteger(int radix)
```

无参版本等价于用扫描器的默认进制调用带进制版本。如果下一个 token 匹配 `Integer` 正则表达式，会把 token 去掉所有分组分隔符、通过 `Character.digit` 把非 ASCII 数字映射成 ASCII 数字，再传给 `BigInteger(String, int)` 构造器并指定进制，得到值后让扫描器越过匹配到的输入。token 无法解释为整数时扫描器不会越过该 token。

## 参数

<dl class="api-list">
<dt><code>radix</code></dt>
<dd>解释 token 时使用的进制。</dd>
</dl>

## 返回值

返回从输入扫描得到的 `BigInteger`。token 不匹配整数格式时抛 `InputMismatchException`，输入耗尽时抛 `NoSuchElementException`，扫描器已关闭时抛 `IllegalStateException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 下一个 token 不匹配 `Integer` 正则表达式，或超出范围 | `InputMismatchException` |
| 输入已经耗尽 | `NoSuchElementException` |
| 扫描器已经关闭 | `IllegalStateException` |

## 示例

**默认十进制、十六进制与异常**

<!-- doctest java/util/Scanner/ScannerJob027.java#nextBigInteger-basic -->
```java
Scanner bigIntNext = new Scanner("123456789012345678901234567890 ff xyz");
System.out.println("默认十进制: " + bigIntNext.nextBigInteger());
// => 默认十进制: 123456789012345678901234567890
System.out.println("十六进制 ff: " + bigIntNext.nextBigInteger(16));
// => 十六进制 ff: 255
try {
    bigIntNext.nextBigInteger();
} catch (InputMismatchException e) {
    System.out.println("非整数: " + e.getClass().getSimpleName());
// => 非整数: InputMismatchException
}
try {
    new Scanner("").nextBigInteger();
} catch (NoSuchElementException e) {
    System.out.println("输入耗尽: " + e.getClass().getSimpleName());
// => 输入耗尽: NoSuchElementException
}
Scanner closedBigInt = new Scanner("1");
closedBigInt.close();
try {
    closedBigInt.nextBigInteger();
} catch (IllegalStateException e) {
    System.out.println("关闭后: " + e.getClass().getSimpleName());
// => 关闭后: IllegalStateException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Scanner#nextBigInteger, java.util.Scanner#nextBigInteger-int}}

## 参见

- {{Jref java.util.Scanner#hasNextBigInteger}} —— 判断下一个 token 是否为 `BigInteger`
- {{Jref java.util.Scanner#nextLong}} —— 读取 `long`
- {{Jref java.util.Scanner#nextBigDecimal}} —— 读取 `BigDecimal`
- [`Scanner`](../index.md) —— 这个类型的全部成员
