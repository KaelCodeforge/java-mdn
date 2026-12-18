---
title: StringBuffer
compat: java.lang.StringBuffer
---

# StringBuffer

**`StringBuffer`** 是线程安全的可变字符序列：和 `String` 一样保存一串字符，但长度和内容可以在创建之后通过方法调用修改；所有必要的方法都加了锁，可以被多个线程同时使用。

## 描述

字符串缓冲区类似 `String`，但可以修改。它在任意时刻都包含某个特定的字符序列，而序列的长度和内容可以通过某些方法调用改变。

```java
public final class StringBuffer implements java.io.Serializable, CharSequence
```

### 线程安全

`StringBuffer` 可以安全地被多个线程使用。必要的方法都做了同步（`synchronized`），因此对任意一个实例的所有操作，看起来就像按某种串行顺序依次发生，而且这个顺序与各线程实际调用方法的先后顺序一致。

### 主要操作：append 与 insert

`StringBuffer` 上的主要操作是 `append` 和 `insert`，它们各自有多个重载，可以接受任意类型的数据。每个重载都会先把给定的数据转换成字符串，再把该字符串的字符追加到缓冲区末尾（`append`）或插入到指定位置（`insert`）。

例如，若 `z` 引用一个当前内容为 `"start"` 的字符串缓冲区对象，那么调用 `z.append("le")` 之后缓冲区包含 `"startle"`；而调用 `z.insert(4, "le")` 则把它变成 `"starlet"`。一般而言，对于 `StringBuffer` 实例 `sb`，`sb.append(x)` 的效果与 `sb.insert(sb.length(), x)` 相同。

### 同步的范围

每当某个操作涉及一个源序列（例如从源序列追加或插入字符）时，本类只对执行操作的这个字符串缓冲区加锁，而不会锁住源序列。因此，尽管 `StringBuffer` 设计为可安全地并发使用，但如果传给构造器、`append` 或 `insert` 的源序列本身是在多个线程间共享的，调用方必须保证在该操作执行期间，源序列的视图保持一致且不变。做到这一点的方法包括：调用期间由调用方持有源序列的锁、使用不可变的源序列，或者不在线程之间共享源序列。

### 容量

每个字符串缓冲区都有一个容量。只要缓冲区内字符序列的长度不超过这个容量，就不必分配新的内部缓冲区数组；如果内部缓冲区溢出，它会自动扩大。

### null 参数

除非另有说明，向本类的构造器或方法传入 `null` 参数都会导致抛出 `NullPointerException`。

### 与 StringBuilder 的关系

本类还有一个面向单线程的等价类 `StringBuilder`。它支持完全相同的操作，但因为不做同步而更快，所以一般情况下应优先使用 `StringBuilder`。

## 示例

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#class-overview -->
```java
{
StringBuffer appended = new StringBuffer("start");
appended.append("le");
System.out.println("append(\"le\") -> " + appended);
// => append("le") -> startle
StringBuffer inserted = new StringBuffer("start");
inserted.insert(4, "le");
System.out.println("insert(4, \"le\") -> " + inserted);
// => insert(4, "le") -> starlet
StringBuffer chained = new StringBuffer();
chained.append("a").append(1).append(true);
System.out.println("链式调用 -> " + chained);
// => 链式调用 -> a1true
StringBuffer reversed = new StringBuffer("abc").reverse();
System.out.println("reverse -> " + reversed);
// => reverse -> cba

}
```
<!-- /doctest -->

{{Members java.lang.StringBuffer}}

## 版本兼容性

{{Compat java.lang.StringBuffer}}

{{MemberCompat java.lang.StringBuffer}}

## 参见

- [`StringBuilder`](../StringBuilder/index.md) —— 非线程安全的等价实现，单线程下优先使用
- [`String`](../String/index.md) —— 不可变的字符序列
- [`java.lang`](../index.md) —— 本包全部类型
