---
title: StringBuilder
compat: java.lang.StringBuilder
---

# StringBuilder

**`StringBuilder`** 是可变的字符序列：和 `String` 一样保存一串字符，但长度和内容可以在创建之后修改；它不保证同步，是单线程下拼接字符串的首选。

## 描述

`StringBuilder` 提供的 API 与 `StringBuffer` 兼容，但不做同步保证。在原来使用 `StringBuffer` 但实际只由单个线程访问的场合（大多数情况都是如此），它可以直接替换 `StringBuffer`。在大多数实现中 `StringBuilder` 更快，因此只要不需要线程安全，就应优先使用它。

```java
public final class StringBuilder implements java.io.Serializable, CharSequence
```

### 主要操作：append 与 insert

`StringBuilder` 上的主要操作是 `append` 和 `insert`，它们各自有多个重载，可以接受任意类型的数据。每个重载都会先把给定的数据转换成字符串，再把该字符串的字符追加到末尾（`append`）或插入到指定位置（`insert`）。

例如，若 `z` 引用一个当前内容为 `"start"` 的 `StringBuilder` 对象，调用 `z.append("le")` 之后它包含 `"startle"`；而调用 `z.insert(4, "le")` 则把它变成 `"starlet"`。一般而言，对于 `StringBuilder` 实例 `sb`，`sb.append(x)` 的效果与 `sb.insert(sb.length(), x)` 相同。

### 容量

每个字符串构建器都有一个容量。只要其中字符序列的长度不超过容量，就不必分配新的内部缓冲区；内部缓冲区溢出时会自动扩大。

### 线程安全与 StringBuffer

`StringBuilder` 的实例**不是线程安全**的，不能被多个线程同时使用。如果需要同步，应改用 `StringBuffer`，它提供相同的一组操作并在必要的方法上做了同步。

### null 参数

除非另有说明，向本类的构造器或方法传入 `null` 参数都会抛出 `NullPointerException`。

## 示例

<!-- doctest java/lang/StringBuilder/StringBuilderJob069.java#class-overview -->
```java
{
    StringBuilder appended = new StringBuilder("start");
    appended.append("le");
    System.out.println("append(\"le\") -> " + appended);
// => append("le") -> startle
    StringBuilder inserted = new StringBuilder("start");
    inserted.insert(4, "le");
    System.out.println("insert(4, \"le\") -> " + inserted);
// => insert(4, "le") -> starlet
    StringBuilder chain = new StringBuilder();
    chain.append('x').append(1).append(true).append(2.5);
    System.out.println("链式调用 -> " + chain);
// => 链式调用 -> x1true2.5
    System.out.println("length -> " + chain.length() + ", capacity -> " + chain.capacity());
// => length -> 9, capacity -> 16
}
```
<!-- /doctest -->

{{Members java.lang.StringBuilder}}

## 版本兼容性

{{Compat java.lang.StringBuilder}}

{{MemberCompat java.lang.StringBuilder}}

## 参见

- [`StringBuffer`](../StringBuffer/index.md)：线程安全的可变字符序列
- [`String`](../String/index.md)：不可变的字符序列
- [`CharSequence`](../CharSequence/index.md)：字符序列的只读接口
- [`java.lang`](../index.md)：本包全部类型
