---
title: ArrayStoreException
compat: java.lang.ArrayStoreException
---

# ArrayStoreException

**`ArrayStoreException`** 表示试图把错误类型的对象存入对象数组：下标合法，但元素的运行时类型与数组的实际元素类型不兼容。

```java
public class ArrayStoreException extends RuntimeException
```

## 描述

官方 javadoc 的定义是：抛出 `ArrayStoreException` 表示曾试图把错误类型的对象存入对象数组。也就是说，当试图把一个错误类型的对象放进对象数组时抛出 `ArrayStoreException`。javadoc 给出的例子是：

```java
Object x[] = new String[3];
x[0] = new Integer(0);   // 抛出 ArrayStoreException
```

上面的数组变量声明为 `Object[]`，编译时允许把任何 `Object` 存进去；但它在运行时实际是一个 `String[]`。数组在运行时记得自己的元素类型，当赋值语句存入的不是 `String` 时，虚拟机就会抛出 `ArrayStoreException`。

**为什么编译时查不出来。** 数组类型是协变的：`String[]` 可以赋给 `Object[]`。编译器只能检查「值是否兼容 `Object`」，无法知道数组变量背后的真实组件类型；真实类型要到运行时才由数组对象自己检查。这就是这个异常存在的原因。

**与相邻异常的区别：**

| 异常 | 触发条件 |
|---|---|
| `ArrayStoreException` | 下标合法，但存入对象的运行时类型与数组实际元素类型不兼容 |
| `ArrayIndexOutOfBoundsException` | 下标为负或不小于数组长度 |
| `ClassCastException` | 发生在显式强制类型转换时，而 `ArrayStoreException` 发生在数组存储（`a[i] = v`）时 |

基本类型数组（例如 `int[]`）的元素类型在编译时固定，不存在这种协变问题，也不受此检查影响。

**它是非受检异常。** `ArrayStoreException` 继承自 `RuntimeException`，不需要在方法签名里声明 `throws`。

**怎么处理。** 避免把子类型数组当作父类型数组来写入；如果确实要在一个 `Object[]` 中混合存放多种类型，就直接用 `new Object[n]` 创建数组。需要严格约束元素类型时，可以在写入前用 `instanceof` 检查，或者改用泛型集合（如 `List<T>`）在编译期约束类型。

**构造对象。** 它有两个构造器：无参构造器和 `ArrayStoreException(String)`，详见 [`ArrayStoreException(...)`](constructors/)。

## 示例

**向 `String[]` 存入整数**

<!-- doctest java/lang/ArrayStoreException/ArrayStoreExceptionBasics.java#array-store-mismatch -->
```java
Object[] objects = new String[3];
objects[0] = "合法";
System.out.println("存放 String -> " + objects[0]);
// => 存放 String -> 合法
try {
    objects[1] = Integer.valueOf(42);
} catch (ArrayStoreException e) {
    System.out.println("向 String[] 存放 Integer -> " + e.getClass().getName());
// => 向 String[] 存放 Integer -> java.lang.ArrayStoreException
    System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
// => 是 RuntimeException -> true
}
```
<!-- /doctest -->

**类型兼容的写入**

<!-- doctest java/lang/ArrayStoreException/ArrayStoreExceptionBasics.java#compatible-store -->
```java
Object[] again = new String[2];
again[0] = "hello";
System.out.println("运行时类型检查通过 -> " + again[0]);
// => 运行时类型检查通过 -> hello
```
<!-- /doctest -->

**手工构造并抛出**

<!-- doctest java/lang/ArrayStoreException/ArrayStoreExceptionBasics.java#throw-and-catch -->
```java
try {
    throw new ArrayStoreException("数组元素类型不兼容");
} catch (RuntimeException e) {
    System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getSimpleName());
// => 按 RuntimeException 捕获 -> ArrayStoreException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 数组元素类型不兼容
}
```
<!-- /doctest -->

{{Members java.lang.ArrayStoreException}}

## 版本兼容性

{{Compat java.lang.ArrayStoreException}}

{{MemberCompat java.lang.ArrayStoreException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`RuntimeException`](../RuntimeException/index.md) —— 直接父类
- [`ArrayIndexOutOfBoundsException`](../ArrayIndexOutOfBoundsException/index.md) —— 数组下标非法时抛出
- [`ClassCastException`](../ClassCastException/index.md) —— 强制类型转换失败时抛出
- {{Jref java.lang.Throwable#getMessage}} —— 读取详细消息
