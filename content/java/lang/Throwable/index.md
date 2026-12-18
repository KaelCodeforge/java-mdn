---
title: Throwable
compat: java.lang.Throwable
---

# Throwable

**`Throwable`** 是 Java 语言中所有错误与异常的父类：只有它或它的子类的实例才能被 Java 虚拟机抛出、被 `throw` 语句抛出，或被 `catch` 子句接收。

## 描述

```java
public class Throwable implements java.io.Serializable
```

### 类层次与受检异常

只有 `Throwable`（或它的某个子类）的实例，才能被 Java 虚拟机抛出或被 Java 的 `throw` 语句抛出；同理，只有 `Throwable` 或它的子类才能作为 `catch` 子句的参数类型。

从编译期异常检查的角度看，`Throwable` 以及它的子类中**不是** `RuntimeException` 或 `Error` 子类的那些，被视为**受检异常**（checked exception）。

`Throwable` 有两个常用子类：`Error` 和 `Exception`，传统上用它们表示发生了异常情况。这些实例通常在异常情况发生的上下文中新建，以便包含相关信息（例如栈回溯数据）。

### 一个 Throwable 里有什么

一个 throwable 包含以下信息：

- **栈回溯快照**：创建它时所在线程的执行栈快照，可通过 {{Jref java.lang.Throwable#getStackTrace}} 以结构化数组读取，或由 {{Jref java.lang.Throwable#printStackTrace}} 打印成文本。
- **消息字符串**：提供关于错误的更多信息，通过构造器的 `message` 参数传入，由 {{Jref java.lang.Throwable#getMessage}} 取出，可被 {{Jref java.lang.Throwable#getLocalizedMessage}} 本地化。
- **被抑制的异常**：随着时间推移，一个 throwable 可以抑制其他 throwable 被传播，通过 {{Jref java.lang.Throwable#addSuppressed}} 添加、{{Jref java.lang.Throwable#getSuppressed}} 读取。
- **原因（cause）**：导致这个 throwable 被构造的另一个 throwable。记录这种因果信息的能力称为**链式异常**（chained exception）：cause 本身也可以有 cause，依此类推形成一条异常链。通过 {{Jref java.lang.Throwable#getCause}} 读取。

### 为什么需要 cause

一个 throwable 带有 cause 通常有两种原因。

**分层使用。** 抛出它的类建立在一个更低层的抽象之上，上层操作因为下层的失败而失败。让下层抛出的 throwable 直接向外传播是糟糕的设计：它通常与上层提供的抽象无关；而且如果下层抛的是受检异常，还会把上层的 API 绑死在下层的实现细节上。抛出一个“包装异常”（包含 cause 的异常）能让上层把失败的细节传给调用者，同时避免这两个缺点：上层可以在不改变 API（特别是方法声明抛出的异常集合）的前提下自由更换实现。

**接口约束。** 抛出它的方法必须遵守一个不允许直接抛出该 cause 的通用接口。例如，一个持久化集合实现了 `java.util.Collection` 接口，持久化用 `java.io` 实现，而 `add` 方法内部可能抛出 `java.io.IOException`：实现可以在符合 `Collection` 接口的前提下，把这个 `IOException` 包装成合适的非受检异常，把细节传给调用方。（持久化集合的规范应当说明它可能抛出这类异常。）

### 如何关联 cause

cause 可以通过两种方式关联到 throwable：

1. 通过接收 cause 参数的**构造器**传入；
2. 创建之后调用 {{Jref java.lang.Throwable#initCause}} 设置。

新的 throwable 类如果希望允许关联 cause，应当提供接收 cause 的构造器，并（可能间接地）把 `super(...)` 调用委托给 `Throwable` 接收 cause 的构造器。由于 `initCause` 是 `public` 的，任何 throwable 都能关联 cause，哪怕是实现早于异常链机制的“遗留 throwable”。

### 构造器约定

按照惯例，`Throwable` 及其子类有两个构造器：一个无参构造器，和一个接收 `String` 参数、用来生成详细消息的构造器。可能关联 cause 的子类还应当再提供两个构造器：一个接收 `Throwable`（cause），另一个同时接收 `String`（详细消息）和 `Throwable`（cause）。

自定义异常时建议照此提供构造器，在子类构造器里通过 `super(message, cause)` 传递信息；如果关闭了抑制或栈回溯，按 javadoc 的约定在子类文档里写明条件和原因。

<!-- doctest java/lang/Throwable/ThrowableBasics.java#constructors-message-cause -->
```java
Throwable root = new IllegalArgumentException("根因");
Throwable withBoth = new Throwable("外层出错", root);
System.out.println("消息: " + withBoth.getMessage());
// => 消息: 外层出错
System.out.println("原因就是传入的对象: " + (withBoth.getCause() == root));
// => 原因就是传入的对象: true
Throwable nullCause = new Throwable("没有原因", null);
System.out.println("cause 传 null 时 getCause: " + nullCause.getCause());
// => cause 传 null 时 getCause: null
Throwable nullMessage = new Throwable(null, root);
System.out.println("message 传 null 时 getMessage: " + nullMessage.getMessage() + "，原因仍在: " + (nullMessage.getCause() == root));
// => message 传 null 时 getMessage: null，原因仍在: true
```
<!-- /doctest -->

try-with-resources 中 try 块与关闭资源同时失败时，只能用被抑制的异常把两个失败都保留下来：

<!-- doctest java/lang/Throwable/ThrowableBasics.java#getSuppressed-twr -->
```java
class ResourceClose implements AutoCloseable {
    @Override
    public void close() {
        throw new IllegalStateException("关闭失败");
    }
}
try {
    try (ResourceClose resource = new ResourceClose()) {
        throw new IllegalArgumentException("业务失败");
    }
} catch (IllegalArgumentException e) {
    Throwable[] arisen = e.getSuppressed();
    System.out.println("主异常: " + e.getMessage());
// => 主异常: 业务失败
    System.out.println("suppressed 数量: " + arisen.length + "，内容: " + arisen[0].getMessage());
// => suppressed 数量: 1，内容: 关闭失败
}
```
<!-- /doctest -->

{{Members java.lang.Throwable}}

## 版本兼容性

下面的表逐行列出全部成员的兼容情况：

{{Compat java.lang.Throwable}}

{{MemberCompat java.lang.Throwable}}

## 参见

- {{Jref java.lang.Throwable#getMessage}} —— 取出详细消息
- {{Jref java.lang.Throwable#getCause}} —— 取出异常链上的原因
- {{Jref java.lang.Throwable#getSuppressed}} —— 取出被抑制的异常
- {{Jref java.lang.Throwable#printStackTrace}} —— 打印异常与回溯
- [Error](../Error/index.md) —— 表示严重错误，通常不应捕获
- [Exception](../Exception/index.md) —— 常规异常子类
- [RuntimeException](../RuntimeException/index.md) —— 非受检异常的分支
- [StackTraceElement](../StackTraceElement/index.md) —— 栈回溯里的单个栈帧
- [`java.lang`](../index.md) —— 本包全部类型
