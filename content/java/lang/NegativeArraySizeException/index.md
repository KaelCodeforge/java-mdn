---
title: NegativeArraySizeException
compat: java.lang.NegativeArraySizeException
---

# NegativeArraySizeException

**`NegativeArraySizeException`** 表示应用程序试图用负数长度创建数组，是非受检异常。

```java
public class NegativeArraySizeException extends RuntimeException
```

## 描述

当应用程序尝试创建一个长度为负数的数组时抛出 `NegativeArraySizeException`。数组的长度在创建时就确定，必须是 `0` 或正整数；如果传给 `new` 表达式的长度是负数，运行时就会抛出这个异常。

**什么时候会触发。** 创建数组时长度在运行时求值为负数，就会触发异常：

```java
int n = -1;
int[] a = new int[n];       // 抛出 NegativeArraySizeException
byte[][] b = new byte[2][-3]; // 内层数组长度为负，同样抛出
```

长度为 `0` 是合法的：`new int[0]` 会得到长度为零的空数组，不会抛出异常。长度很大的正数不会抛出这个异常，而是可能抛出 `OutOfMemoryError` 或（在部分 VM 上）`OutOfMemoryError: Requested array size exceeds VM limit`。

**它是非受检异常。** `NegativeArraySizeException` 继承自 `RuntimeException`，不需要在方法签名里声明。它表示程序里的长度计算出错，通常是参数校验缺失或边界计算失误导致；更常见的做法是在创建数组前检查长度是否为负，并抛出带有清晰消息的 `IllegalArgumentException`，而不是等 `new` 表达式失败。

**VM 抛出的实例。** javadoc 特别说明：虚拟机可以像「抑制被禁用」并且「栈轨迹不可写」那样构造 `NegativeArraySizeException` 对象。也就是说，由 VM 在创建数组时直接抛出的实例，其栈轨迹可能为空，对 suppressed 异常的处理也可能与普通构造出来的异常不同；捕获时不要假设一定有栈轨迹。

**构造对象。** 它有两个构造器：无参构造器和 `NegativeArraySizeException(String)`，详见 [`NegativeArraySizeException(...)`](constructors/index.md)。

## 示例

**用负数创建数组**

<!-- doctest java/lang/NegativeArraySizeException/NegativeArraySizeExceptionBasics.java#negative-size-array -->
```java
int size = -1;
try {
    int[] array = new int[size];
    array[0] = 0;
} catch (NegativeArraySizeException e) {
    System.out.println("new int[-1] -> " + e.getClass().getName());
// => new int[-1] -> java.lang.NegativeArraySizeException
    System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
// => 是 RuntimeException -> true
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> null
}
```
<!-- /doctest -->

**多维数组的内层长度为负**

<!-- doctest java/lang/NegativeArraySizeException/NegativeArraySizeExceptionBasics.java#multidimensional -->
```java
try {
    byte[][] table = new byte[2][-3];
    table[0][0] = 0;
} catch (NegativeArraySizeException e) {
    System.out.println("new byte[2][-3] -> " + e.getClass().getSimpleName());
// => new byte[2][-3] -> NegativeArraySizeException
}
```
<!-- /doctest -->

**长度为零的数组是合法的**

<!-- doctest java/lang/NegativeArraySizeException/NegativeArraySizeExceptionBasics.java#zero-size-allowed -->
```java
int[] empty = new int[0];
System.out.println("new int[0] 合法 -> length = " + empty.length);
// => new int[0] 合法 -> length = 0
```
<!-- /doctest -->

{{Members java.lang.NegativeArraySizeException}}

## 版本兼容性

{{Compat java.lang.NegativeArraySizeException}}

{{MemberCompat java.lang.NegativeArraySizeException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`RuntimeException`](../RuntimeException/index.md) —— 直接父类
- [`ArrayIndexOutOfBoundsException`](../ArrayIndexOutOfBoundsException/index.md) —— 数组下标越界时抛出
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
- [`NegativeArraySizeException(...)`](constructors/index.md) —— 两个构造器
