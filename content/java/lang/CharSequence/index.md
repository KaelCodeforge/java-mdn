---
title: CharSequence
compat: java.lang.CharSequence
---

# CharSequence

**`CharSequence`** 是可读的 `char` 值序列接口，为各种字符序列提供统一、只读的访问方式；`String`、`StringBuilder`、`StringBuffer` 等都实现它。

## 描述

`CharSequence` 是一个可读的 `char` 值序列，本接口为许多不同种类的字符序列提供统一、只读的访问方式。一个 `char` 值代表**基本多文种平面（BMP）**中的一个字符，或者一个代理项（surrogate）。Unicode 字符表示的细节见 `Character` 的 Unicode 说明。

```java
public interface CharSequence
```

### 只读访问

接口只提供读取操作，没有修改序列的方法：

| 成员 | 作用 |
|---|---|
| {{Jref java.lang.CharSequence#length}} | 序列中 16 位 `char` 的个数 |
| {{Jref java.lang.CharSequence#charAt}} | 取指定下标处的 `char`（按代码单元索引） |
| {{Jref java.lang.CharSequence#subSequence}} | 取 `[start, end)` 区间的子序列 |
| {{Jref java.lang.CharSequence#chars}} | 把 `char` 零扩展成 `int` 的流 |
| {{Jref java.lang.CharSequence#codePoints}} | 把 Unicode 码点输出为 `int` 的流，自动合并代理对 |
| {{Jref java.lang.CharSequence#toString}} | 按原顺序转换成 `String` |

因为接口只规定读取行为，同一个方法在不同实现上返回的对象类型可以不同：例如 `String.subSequence` 返回 `String`，其他实现可能返回自己的视图类型，所以需要 `String` 时应显式调用 `toString()`。

### 与 equals、hashCode 的关系

`CharSequence` 没有细化 `Object.equals` 和 `Object.hashCode` 的一般契约。因此比较两个实现了 `CharSequence` 的对象，结果通常是**未定义的**：两个对象可能由不同的类实现，接口并不保证每个类都能把自己的实例与另一个类的实例做相等比较。也正因如此，不适合把任意 `CharSequence` 实例放进 `Set`，或用作 `Map` 的键。

需要按内容比较时，先统一成 `String` 再比较，见 {{Jref java.lang.CharSequence#toString}}。

{{Members java.lang.CharSequence}}

## 示例

通过接口引用操作 `String` 与 `StringBuilder`：

<!-- doctest java/lang/CharSequence/CharSequenceJob081.java#class-overview -->
```java
CharSequence overview = "hello";
System.out.println("实现类是 String -> " + overview.getClass().getSimpleName());
// => 实现类是 String -> String
System.out.println("length() -> " + overview.length() + "，charAt(1) -> " + overview.charAt(1));
// => length() -> 5，charAt(1) -> e
System.out.println("subSequence(1, 4) -> " + overview.subSequence(1, 4));
// => subSequence(1, 4) -> ell
System.out.println("toString() -> " + overview.toString());
// => toString() -> hello
CharSequence overviewBuilder = new StringBuilder("world");
System.out.println("StringBuilder 也是 CharSequence -> " + (overviewBuilder instanceof CharSequence));
// => StringBuilder 也是 CharSequence -> true
System.out.println("StringBuilder length() -> " + overviewBuilder.length() + "，charAt(0) -> " + overviewBuilder.charAt(0));
// => StringBuilder length() -> 5，charAt(0) -> w
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.CharSequence}}

{{MemberCompat java.lang.CharSequence}}

## 参见

- [`String`](../String/index.md) —— 最常用的不可变实现
- [`StringBuilder`](../StringBuilder/index.md) —— 可变的字符序列实现
- [`StringBuffer`](../StringBuffer/index.md) —— 线程安全的可变字符序列实现
- [`java.lang`](../index.md) —— 本包全部类型
