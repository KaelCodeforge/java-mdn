---
title: IllegalStateException
compat: java.lang.IllegalStateException
---

# IllegalStateException

**`IllegalStateException`** 表示在一个非法或不合适的时间调用了方法：Java 环境或应用程序当前的状态不适合执行所请求的操作。

```java
public class IllegalStateException extends RuntimeException
```

## 描述

`IllegalStateException` 表示方法在不合法或不合适的时机被调用。换句话说，Java 环境或 Java 应用程序当前并不处于执行该请求操作所要求的状态。调用本身可能完全合法、参数也都没问题，只是对象当前的状态不允许这样做。

**它是非受检异常。** `IllegalStateException` 继承自 `RuntimeException`，不需要在方法签名里声明 `throws`。它和 `IllegalArgumentException` 一样是对调用方编程错误的提示，而不是可恢复的业务异常。

**与 `IllegalArgumentException` 的区别：**

| 对比项 | `IllegalStateException` | `IllegalArgumentException` |
|---|---|---|
| 含义 | 参数没问题，但对象当前状态不允许该操作 | 传进来的参数本身不合法 |
| 例子 | 连接已关闭，再调用 `send("hello")` | `setAge(-1)` 中 `-1` 不在允许范围内 |
| 修复方向 | 先调整对象状态，或在合适的时机调用 | 调用方改正传入的参数 |

**标准库中的例子：**

- `Iterator.remove()` 在调用 `next()` 之前调用，或者连续调用两次，会抛出 `IllegalStateException`。
- 一个 `Stream` 一旦执行了终端操作（例如 `count()`），再次使用同一个流对象会抛出 `IllegalStateException`，消息通常为 `stream has already been operated upon or closed`。
- 从 `Scanner` 关闭后调用读取方法也会抛出 `IllegalStateException`。

**怎么写。** 在自己维护状态机的类里，开始操作前先检查状态字段；条件不满足就抛出带清晰消息的 `IllegalStateException`，说明当前状态和不允许的操作，例如：

```java
public void send(String message) {
    if (!open) {
        throw new IllegalStateException("连接已关闭，无法发送: " + message);
    }
    // 发送消息
}
```

**构造对象。** 它有四个构造器：无参、仅详细消息、同时指定消息与 cause、仅指定 cause，详见 [`IllegalStateException(...)`](constructors/)。当操作失败是因为底层 I/O 等异常时，用带 cause 的构造器把根因保留下来。

## 示例

**自定义状态检查**

<!-- doctest java/lang/IllegalStateException/IllegalStateExceptionBasics.java#custom-state-check -->
```java
class Connection {
    private boolean open = true;

    void close() {
        open = false;
    }

    void send(String message) {
        if (!open) {
            throw new IllegalStateException("连接已关闭，无法发送: " + message);
        }
    }
}
Connection connection = new Connection();
connection.send("hello");
System.out.println("打开状态下 send 正常返回");
// => 打开状态下 send 正常返回
connection.close();
try {
    connection.send("world");
} catch (IllegalStateException e) {
    System.out.println("关闭后再发送 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 关闭后再发送 -> IllegalStateException: 连接已关闭，无法发送: world
}
```
<!-- /doctest -->

**连续两次调用 `Iterator.remove()`**

<!-- doctest java/lang/IllegalStateException/IllegalStateExceptionBasics.java#iterator-remove-twice -->
```java
java.util.List<String> list = new java.util.ArrayList<>();
list.add("a");
list.add("b");
java.util.Iterator<String> iterator = list.iterator();
iterator.next();
iterator.remove();
try {
    iterator.remove();
} catch (IllegalStateException e) {
    System.out.println("连续两次 remove() -> " + e.getClass().getName());
// => 连续两次 remove() -> java.lang.IllegalStateException
}
```
<!-- /doctest -->

**在 `next()` 之前调用 `remove()`**

<!-- doctest java/lang/IllegalStateException/IllegalStateExceptionBasics.java#iterator-remove-before-next -->
```java
java.util.List<String> list2 = new java.util.ArrayList<>();
list2.add("a");
list2.add("b");
java.util.Iterator<String> fresh = list2.iterator();
try {
    fresh.remove();
} catch (IllegalStateException e) {
    System.out.println("next() 之前 remove() -> " + e.getClass().getName());
// => next() 之前 remove() -> java.lang.IllegalStateException
}
```
<!-- /doctest -->

**重复使用已经消费过的流**

<!-- doctest java/lang/IllegalStateException/IllegalStateExceptionBasics.java#stream-reuse -->
```java
java.util.stream.Stream<String> stream = java.util.Arrays.asList("x", "y").stream();
System.out.println("第一次 count -> " + stream.count());
// => 第一次 count -> 2
try {
    stream.count();
} catch (IllegalStateException e) {
    System.out.println("流再次使用 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 流再次使用 -> IllegalStateException: stream has already been operated upon or closed
}
```
<!-- /doctest -->

{{Members java.lang.IllegalStateException}}

## 版本兼容性

{{Compat java.lang.IllegalStateException}}

{{MemberCompat java.lang.IllegalStateException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`RuntimeException`](../RuntimeException/index.md) —— 直接父类
- [`IllegalArgumentException`](../IllegalArgumentException/index.md) —— 参数不合法时抛出
- [`IllegalMonitorStateException`](../IllegalMonitorStateException/index.md) —— 未持有对象监视器就调用 `wait` / `notify`
