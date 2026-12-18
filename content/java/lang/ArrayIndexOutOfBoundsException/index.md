---
title: ArrayIndexOutOfBoundsException
compat: java.lang.ArrayIndexOutOfBoundsException
---

# ArrayIndexOutOfBoundsException

**`ArrayIndexOutOfBoundsException`** 表示用非法下标访问数组时抛出：下标为负数，或者大于等于数组的长度。

```java
public class ArrayIndexOutOfBoundsException extends IndexOutOfBoundsException
```

## 描述

当数组被非法下标访问时抛出 `ArrayIndexOutOfBoundsException`。非法下标只有两种情况：**负数**，或者**大于等于数组长度**的整数。合法下标范围是 `0` 到 `length - 1`。

数组的访问由虚拟机检查，越界检查发生在运行时，因此无论是一维数组、多维数组还是方法参数传进来的数组，只要实际执行的取值、赋值语句使用了非法下标，就会由虚拟机抛出这个异常：

```java
int[] numbers = new int[3];
numbers[3] = 1;   // 抛出 ArrayIndexOutOfBoundsException
```

**与相邻异常的区别：**

| 异常 | 触发条件 |
|---|---|
| `ArrayIndexOutOfBoundsException` | 数组下标为负或不小于数组长度 |
| `StringIndexOutOfBoundsException` | 字符串的 `charAt`、`substring` 等使用非法下标 |
| `ArrayStoreException` | 下标合法，但存入数组的元素类型与数组的运行时元素类型不兼容 |
| `NullPointerException` | 数组引用本身为 `null`，还没有下标检查的机会 |

**它是非受检异常。** 它继承自 `IndexOutOfBoundsException`，再往上继承 `RuntimeException`，所以可以直接捕获 `ArrayIndexOutOfBoundsException`，也可以按 `IndexOutOfBoundsException` 统一接住数组和字符串的越界错误。

**怎么处理。** 越界通常是循环边界或下标计算写错了。能根据 `length` 预先判断的，应在访问前检查；无法避免时捕获异常并在消息中带上越界下标和数组长度，便于定位。

**构造对象。** 它有三个构造器：无参、指定详细消息、指定非法下标（自动生成 `Array index out of range: 下标` 形式的消息），详见 [`ArrayIndexOutOfBoundsException(...)`](constructors/)。

## 示例

**负下标**

<!-- doctest java/lang/ArrayIndexOutOfBoundsException/ArrayIndexOutOfBoundsExceptionBasics.java#negative-index -->
```java
try {
    int value = numbers[-1];
    numbers[0] = value;
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("numbers[-1] -> " + e.getClass().getName());
// => numbers[-1] -> java.lang.ArrayIndexOutOfBoundsException
    System.out.println("是 IndexOutOfBoundsException -> " + (e instanceof IndexOutOfBoundsException));
// => 是 IndexOutOfBoundsException -> true
}
```
<!-- /doctest -->

**下标等于数组长度**

<!-- doctest java/lang/ArrayIndexOutOfBoundsException/ArrayIndexOutOfBoundsExceptionBasics.java#index-equals-length -->
```java
try {
    int value = numbers[numbers.length];
    numbers[0] = value;
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("numbers[length] -> " + e.getClass().getSimpleName());
// => numbers[length] -> ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

**手工构造并捕获**

<!-- doctest java/lang/ArrayIndexOutOfBoundsException/ArrayIndexOutOfBoundsExceptionBasics.java#caught-as-index-out-of-bounds -->
```java
try {
    throw new ArrayIndexOutOfBoundsException(7);
} catch (IndexOutOfBoundsException e) {
    System.out.println("捕获类型 -> " + e.getClass().getName());
// => 捕获类型 -> java.lang.ArrayIndexOutOfBoundsException
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> Array index out of range: 7
}
```
<!-- /doctest -->

{{Members java.lang.ArrayIndexOutOfBoundsException}}

## 版本兼容性

{{Compat java.lang.ArrayIndexOutOfBoundsException}}

{{MemberCompat java.lang.ArrayIndexOutOfBoundsException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`IndexOutOfBoundsException`](../IndexOutOfBoundsException/index.md) —— 直接父类
- [`ArrayStoreException`](../ArrayStoreException/index.md) —— 数组下标合法但元素类型不兼容时抛出
- [`StringIndexOutOfBoundsException`](../StringIndexOutOfBoundsException/index.md) —— 字符串下标越界时抛出
- [`NullPointerException`](../NullPointerException/index.md) —— 数组引用为 `null` 时抛出
