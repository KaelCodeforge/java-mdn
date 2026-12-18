---
title: StackOverflowError
compat: java.lang.StackOverflowError
---

# StackOverflowError

**`StackOverflowError`** 表示应用递归过深、线程调用栈耗尽时抛出的错误，是 `VirtualMachineError` 的子类。

```java
public class StackOverflowError extends VirtualMachineError
```

## 描述

javadoc 的定义是：当应用递归过深而发生栈溢出时抛出。每个线程的调用栈空间有限，每次方法调用都会压入一个栈帧；如果调用链一直增长、迟迟不能返回，栈空间耗尽，虚拟机就会抛出 `StackOverflowError`。

**常见诱因。** 递归方法缺少或写错了终止条件，导致无限递归；互相递归的两个方法没有能同时退出的边界；对很深的树、链表或嵌套结构直接递归遍历；解析极深嵌套的文本或对象图；在 `toString`、`equals`、`hashCode` 等方法里又间接调用了自身，形成意外的循环调用。

**它属于 `Error` 分支。** 继承链是 `StackOverflowError` → `VirtualMachineError` → `Error` → `Throwable`，是非受检的严重错误。抛出时往往意味着调用栈已经所剩无几，即使捕获了，也只能做非常有限的清理，不能再依赖复杂调用；常规做法是在最外层记录日志后重新抛出，而不是吞掉异常继续运行。

**怎么避免与排查。** 先确认递归一定有使规模严格减小的终止条件；深度不可控的数据结构（例如超长链表、深层子树）优先改成显式循环或使用自己的栈，而不是依赖 JVM 调用栈。捕获到异常后查看栈轨迹，通常能直接看到重复出现的方法名，那就是没有收敛的递归位置。

**构造对象。** 它有两个构造器：无参构造器，以及指定详细消息的构造器，详见 [`StackOverflowError(...)`](constructors/)。

## 示例

**无限递归触发栈溢出**

<!-- doctest java/lang/StackOverflowError/StackOverflowErrorBasics.java#deep-recursion -->
```java
try {
    recurse(0);
} catch (StackOverflowError e) {
    System.out.println("捕获类型 -> " + e.getClass().getName());
// => 捕获类型 -> java.lang.StackOverflowError
    System.out.println("是 VirtualMachineError -> " + (e instanceof VirtualMachineError));
// => 是 VirtualMachineError -> true
    System.out.println("是 Error -> " + (e instanceof Error));
// => 是 Error -> true
    System.out.println("不是 Exception 子类 -> "
            + !Exception.class.isAssignableFrom(StackOverflowError.class));
// => 不是 Exception 子类 -> true
}
```
<!-- /doctest -->

**手工构造并按 `VirtualMachineError` 捕获**

<!-- doctest java/lang/StackOverflowError/StackOverflowErrorBasics.java#manual-throw -->
```java
try {
    throw new StackOverflowError("调用栈过深");
} catch (VirtualMachineError e) {
    System.out.println("按 VirtualMachineError 捕获 -> " + e.getClass().getSimpleName());
// => 按 VirtualMachineError 捕获 -> StackOverflowError
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> 调用栈过深
}
```
<!-- /doctest -->

**继承关系**

<!-- doctest java/lang/StackOverflowError/StackOverflowErrorBasics.java#hierarchy -->
```java
System.out.println("直接父类 -> " + StackOverflowError.class.getSuperclass().getName());
// => 直接父类 -> java.lang.VirtualMachineError
System.out.println("祖父类 -> "
        + StackOverflowError.class.getSuperclass().getSuperclass().getName());
// => 祖父类 -> java.lang.Error
```
<!-- /doctest -->

{{Members java.lang.StackOverflowError}}

## 版本兼容性

{{Compat java.lang.StackOverflowError}}

{{MemberCompat java.lang.StackOverflowError}}

## 参见

- [`StackOverflowError(...)`](constructors/) —— 2 个构造器的用法与参数
- [`VirtualMachineError`](../VirtualMachineError/index.md) —— 直接父类
- [`OutOfMemoryError`](../OutOfMemoryError/index.md) —— 另一类虚拟机错误：内存耗尽
- [`UnknownError`](../UnknownError/index.md) —— 虚拟机中出现未知严重异常
- [`Error`](../Error/index.md) —— 严重错误的根类
- [`java.lang`](../index.md) —— 本包全部类型
