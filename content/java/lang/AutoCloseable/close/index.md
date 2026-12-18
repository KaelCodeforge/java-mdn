---
title: close()
compat: java.lang.AutoCloseable#close
---

# close()

```java
public abstract void close()
```

## 描述

`AutoCloseable` 的 **`close()`** 方法关闭此资源、放弃其底层资源；由 try-with-resources 语句管理的对象会在离开该语句时自动调用它。

`close()` 关闭此资源，放弃任何底层资源。在 try-with-resources 语句中管理的对象，离开该语句时会自动调用这个方法。方法签名声明抛出 `Exception`，但实现者被**强烈建议**让 `close()` 的具体实现声明抛出更具体的异常；如果关闭操作不可能失败，也可以不抛出任何异常。

**关闭失败时的写法。** 如果关闭操作可能失败，实现者需要特别小心。javadoc 强烈建议在抛出异常**之前**先释放底层资源，并在内部把资源**标记**为已关闭。`close()` 不太可能被调用多次，这样做能保证资源被及时释放；同时也能减少资源包装了另一个资源、或者被另一个资源包装时可能出现的问题。

**不要把 `InterruptedException` 从 `close()` 抛出。** 实现者也被强烈建议不要让 `close()` 抛出 `InterruptedException`。这个异常会与线程的中断状态相互作用，如果它通过 `Throwable.addSuppressed` 被抑制，运行时很可能出现异常行为。更一般地说，如果某个异常一旦被抑制就会引起问题，那么 `AutoCloseable.close` 就不应该抛出它。

**不要求幂等。** 与 `java.io.Closeable` 的 `close` 不同，这个 `close` 方法**不**要求是幂等的。换句话说，多次调用这个 `close` 方法可能产生可见的副作用，而 `Closeable.close` 要求多次调用没有效果。尽管如此，仍强烈鼓励实现者把 `close` 方法实现成幂等的。前面提到的「先释放底层资源、再内部标记已关闭」就是在不要求幂等的前提下保护资源的常见做法。

**与 try-with-resources 的异常交互。** 如果 try 块主体抛出了异常，同时 `close()` 也抛出异常，那么 `close()` 的异常会作为主体异常的 suppressed 异常附加，主体异常继续向外传播。实现者应当接受「自己的异常可能被抑制」这一事实，并避免抛出被抑制后会出问题的异常类型。

## 返回值

没有返回值。

## 异常

| 情况 | 异常类型 |
|---|---|
| 该资源无法被关闭 | `Exception` |

具体的实现可以声明更具体的异常类型（例如 `IOException`），也可以不声明任何异常。

## 示例

**离开 try-with-resources 块时自动调用**

<!-- doctest java/lang/AutoCloseable/AutoCloseableClose.java#close-on-exit -->
```java
class Resource implements AutoCloseable {
    private boolean closed = false;

    @Override
    public void close() {
        closed = true;
    }

    boolean isClosed() {
        return closed;
    }
}
Resource resource = new Resource();
try (Resource managed = resource) {
    System.out.println("try 块内，已关闭 -> " + managed.isClosed());
// => try 块内，已关闭 -> false
}
System.out.println("离开 try 后，已关闭 -> " + resource.isClosed());
// => 离开 try 后，已关闭 -> true
```
<!-- /doctest -->

**主体异常与 `close()` 异常同时发生**

<!-- doctest java/lang/AutoCloseable/AutoCloseableClose.java#close-exception-suppressed -->
```java
class Broken implements AutoCloseable {
    @Override
    public void close() throws Exception {
        throw new Exception("关闭失败");
    }
}
try (Broken broken = new Broken()) {
    throw new IllegalStateException("主体失败");
} catch (Exception e) {
    System.out.println("主体异常类型 -> " + e.getClass().getName());
// => 主体异常类型 -> java.lang.IllegalStateException
    System.out.println("主体异常消息 -> " + e.getMessage());
// => 主体异常消息 -> 主体失败
    System.out.println("被抑制的异常数 -> " + e.getSuppressed().length);
// => 被抑制的异常数 -> 1
    System.out.println("被抑制的异常 -> " + e.getSuppressed()[0].getMessage());
// => 被抑制的异常 -> 关闭失败
}
```
<!-- /doctest -->

**多次调用可能产生副作用（接口不要求幂等）**

<!-- doctest java/lang/AutoCloseable/AutoCloseableClose.java#not-required-idempotent -->
```java
class Counter implements AutoCloseable {
    private int closeCount = 0;

    @Override
    public void close() {
        closeCount++;
    }

    int closeCount() {
        return closeCount;
    }
}
Counter counter = new Counter();
counter.close();
counter.close();
System.out.println("close() 调用两次后计数 -> " + counter.closeCount());
// => close() 调用两次后计数 -> 2
```
<!-- /doctest -->

**实现抛出更具体的异常**

<!-- doctest java/lang/AutoCloseable/AutoCloseableClose.java#specific-exception -->
```java
class Failing implements AutoCloseable {
    @Override
    public void close() throws java.io.IOException {
        throw new java.io.IOException("磁盘已满");
    }
}
try {
    new Failing().close();
} catch (java.io.IOException e) {
    System.out.println("捕获更具体的异常 -> " + e.getClass().getName());
// => 捕获更具体的异常 -> java.io.IOException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> 磁盘已满
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.AutoCloseable#close}}

## 参见

- [`AutoCloseable`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Throwable#addSuppressed}} —— 添加被抑制的异常
- {{Jref java.lang.Throwable#getSuppressed}} —— 读取被抑制的异常
- [`Throwable`](../../Throwable/index.md) —— 异常的公共基类
