---
title: ConcurrentModificationException
compat: java.util.ConcurrentModificationException
---

# ConcurrentModificationException

**`ConcurrentModificationException`** 表示方法检测到了不被允许的并发修改，通常由 fail-fast 迭代器在遍历期间发现集合被改动时抛出。

```java
public class ConcurrentModificationException extends RuntimeException
```

## 描述

当对象在**不允许修改的时候被修改**，方法可能抛出 `ConcurrentModificationException`。

**典型场景是边遍历边修改。** 一般来说，一个线程在遍历 `Collection` 时，另一个线程不应该修改这个 `Collection`；出现这种情况时迭代结果没有定义。部分 `Iterator` 实现（包括 JRE 提供的所有通用集合实现）在检测到这种行为时会选择抛出本异常。这样的迭代器称为 **fail-fast**（快速失败）迭代器：它们会尽快、干净地失败，而不是在将来某个不确定的时间冒着出现任意、非确定行为的风险继续运行。

**同一个线程也会触发。** 这个异常并不总是意味着对象被**另一个**线程并发修改了。如果单个线程发出的方法调用序列违反了对象的约定，对象同样可能抛出它。例如：线程正在用 fail-fast 迭代器遍历集合，却在遍历过程中直接修改集合（如调用 `list.remove(obj)` 而不是 `iterator.remove()`），迭代器就会抛出本异常。

**fail-fast 只是尽力而为。** 在存在未同步的并发修改时，通常无法做出任何硬性保证，因此 fail-fast 行为不能保证一定会发生，fail-fast 操作只是**尽力**抛出 `ConcurrentModificationException`。所以不应该编写依赖这个异常来保证正确性的程序：`ConcurrentModificationException` 只应该用来**检测 bug**。

**相关类型。** 官方 `@see` 指向 `Collection`、`Iterator`、`Spliterator`、`ListIterator`，以及 `Vector`、`LinkedList`、`HashSet`、`Hashtable`、`TreeMap`、`AbstractList` 等常见集合实现。

**它是非受检异常。** `ConcurrentModificationException` 继承自 `RuntimeException`，不需要在方法签名里声明 `throws`。

**构造对象。** 它有四个构造器：无参、仅详细消息、同时指定消息与 cause、仅指定 cause，详见 [`ConcurrentModificationException(...)`](constructors/index.md)。

## 示例

**遍历时直接删除元素触发 fail-fast**

<!-- doctest java/util/ConcurrentModificationException/ConcurrentModificationExceptionDemo.java#fail-fast-foreach -->
```java
List<String> list = new ArrayList<String>();
list.add("a");
list.add("b");
list.add("c");
try {
    for (String s : list) {
        if ("a".equals(s)) {
            list.remove(s);
        }
    }
} catch (ConcurrentModificationException e) {
    System.out.println("遍历中直接删除抛出 -> " + e.getClass().getName());
// => 遍历中直接删除抛出 -> java.util.ConcurrentModificationException
    System.out.println("是 ConcurrentModificationException -> "
            + (e instanceof ConcurrentModificationException));
// => 是 ConcurrentModificationException -> true
}
```
<!-- /doctest -->

**用 Iterator.remove() 删除是允许的**

<!-- doctest java/util/ConcurrentModificationException/ConcurrentModificationExceptionDemo.java#fail-fast-iterator-remove-ok -->
```java
List<String> safe = new ArrayList<String>();
safe.add("a");
safe.add("b");
safe.add("c");
Iterator<String> it = safe.iterator();
while (it.hasNext()) {
    String s = it.next();
    if ("b".equals(s)) {
        it.remove();
    }
}
System.out.println("用 Iterator.remove() 删除后 -> " + safe);
// => 用 Iterator.remove() 删除后 -> [a, c]
```
<!-- /doctest -->

**抛出并捕获**

<!-- doctest java/util/ConcurrentModificationException/ConcurrentModificationExceptionDemo.java#constructors-message -->
```java
ConcurrentModificationException withMessage = new ConcurrentModificationException("遍历时集合被修改");
System.out.println("getMessage() -> " + withMessage.getMessage());
// => getMessage() -> 遍历时集合被修改
System.out.println("toString()   -> " + withMessage);
// => toString()   -> java.util.ConcurrentModificationException: 遍历时集合被修改
```
<!-- /doctest -->

{{Members java.util.ConcurrentModificationException}}

## 版本兼容性

{{Compat java.util.ConcurrentModificationException}}

{{MemberCompat java.util.ConcurrentModificationException}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`RuntimeException`](../../lang/RuntimeException/index.md) —— 直接父类
- [`ArrayList`](../ArrayList/index.md) —— 使用 fail-fast 迭代器的常见集合
- {{Jref java.util.Iterator#remove}} —— 遍历中合法删除元素的正确方式
- [`ConcurrentModificationException(...)`](constructors/index.md) —— 四个构造器
