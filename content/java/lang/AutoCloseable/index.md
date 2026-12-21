---
title: AutoCloseable
compat: java.lang.AutoCloseable
---

# AutoCloseable

**`AutoCloseable`** 是 try-with-resources 语句使用的协议接口：对象可能持有资源（例如文件或套接字句柄）直到被关闭，实现它的 `close()` 方法即可在离开 try-with-resources 块时自动释放资源。

```java
public interface AutoCloseable
```

## 描述

`AutoCloseable` 表示一个可能在关闭之前一直持有资源（例如文件句柄或网络套接字句柄）的对象。当对象在 try-with-resources 块的资源声明头部中被声明时，离开该块会自动调用它的 `close()` 方法。这种写法保证资源被及时释放，避免资源耗尽异常，以及不释放资源时可能出现的其他错误。

**try-with-resources 的工作方式。** 把资源的创建写在 `try (...)` 的括号里，编译器会生成在块结束时自动调用 `close()` 的代码；无论 try 块是正常结束、执行 `return` / `break` / `continue`，还是抛出异常，`close()` 都会被调用。多个资源按声明的顺序创建、按相反的声明顺序关闭。如果 try 块抛出了异常，而 `close()` 也抛出异常，则 `close()` 抛出的异常会被添加为原异常的 suppressed 异常，不会覆盖原异常（通过 `Throwable.getSuppressed()` 读取）。

**`close()` 的约定。** 接口只有一个方法 `close()`，签名声明为 `throws Exception`。实现者被强烈建议让具体的 `close()` 实现抛出更具体的异常；如果关闭操作不可能失败，也可以不声明任何异常。详细的实现注意事项见 [`close()`](close/)。

**基类也可以实现它（官方 `@apiNote`）。** 让基类实现 `AutoCloseable` 完全可能，而且很常见，即使它并非所有子类或实例都持有需要释放的资源。官方 `@apiNote` 的建议是：对于必须以完全通用的方式运行的代码，或者已知某个 `AutoCloseable` 实例需要释放资源时，推荐使用 try-with-resources 构造。但是，对于像 `Stream` 这样同时支持基于 I/O 的形式和不基于 I/O 的形式的设施，使用非 I/O 形式时通常不需要 try-with-resources 块。

**与 `Closeable` 的关系。** `java.io.Closeable` 是 `AutoCloseable` 的子接口，它的 `close()` 只声明抛出 `IOException`，并且要求多次调用没有副作用；而 `AutoCloseable.close()` 并不要求幂等，调用多次可能产生可见的副作用，不过实现者仍被强烈鼓励把 `close()` 实现成幂等的。

**实现示例。** 自定义资源只需要实现 `close()`：

```java
class FileHolder implements AutoCloseable {
    @Override
    public void close() throws IOException {
        // 释放资源
    }
}

try (FileHolder holder = new FileHolder()) {
    // 使用 holder
}   // 离开这里时自动调用 holder.close()
```

## 示例

**try-with-resources 自动关闭**

<!-- doctest java/lang/AutoCloseable/AutoCloseableBasics.java#try-with-resources -->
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
System.out.println("退出 try 后，已关闭 -> " + resource.isClosed());
// => 退出 try 后，已关闭 -> true
```
<!-- /doctest -->

**多个资源按相反顺序关闭**

<!-- doctest java/lang/AutoCloseable/AutoCloseableBasics.java#close-order -->
```java
class NamedResource implements AutoCloseable {
    private final String id;
    private final List<String> log;

    NamedResource(String id, List<String> log) {
        this.id = id;
        this.log = log;
    }

    @Override
    public void close() {
        log.add(id);
    }
}
List<String> closedOrder = new ArrayList<String>();
try (NamedResource first = new NamedResource("A", closedOrder);
     NamedResource second = new NamedResource("B", closedOrder)) {
    System.out.println("try 块内，关闭顺序记录 -> " + closedOrder);
// => try 块内，关闭顺序记录 -> []
}
System.out.println("退出 try 后关闭顺序 -> " + closedOrder);
// => 退出 try 后关闭顺序 -> [B, A]
```
<!-- /doctest -->

**`close()` 抛出的异常会被传播**

<!-- doctest java/lang/AutoCloseable/AutoCloseableBasics.java#close-throws -->
```java
class Failing implements AutoCloseable {
    @Override
    public void close() throws Exception {
        throw new Exception("关闭失败");
    }
}
try (Failing failing = new Failing()) {
    System.out.println("try 块正常结束");
// => try 块正常结束
} catch (Exception e) {
    System.out.println("捕获 close() 抛出的异常 -> " + e.getMessage());
// => 捕获 close() 抛出的异常 -> 关闭失败
}
```
<!-- /doctest -->

**主体异常与 `close()` 异常同时发生时被抑制**

<!-- doctest java/lang/AutoCloseable/AutoCloseableBasics.java#suppressed-exception -->
```java
class Broken implements AutoCloseable {
    @Override
    public void close() throws Exception {
        throw new Exception("关闭时出错");
    }
}
try (Broken broken = new Broken()) {
    throw new IllegalStateException("主体操作失败");
} catch (Exception e) {
    System.out.println("主体异常类型 -> " + e.getClass().getName());
// => 主体异常类型 -> java.lang.IllegalStateException
    System.out.println("主体异常 -> " + e.getMessage());
// => 主体异常 -> 主体操作失败
    System.out.println("被抑制的异常数 -> " + e.getSuppressed().length);
// => 被抑制的异常数 -> 1
    System.out.println("被抑制的异常 -> " + e.getSuppressed()[0].getMessage());
// => 被抑制的异常 -> 关闭时出错
}
```
<!-- /doctest -->

{{Members java.lang.AutoCloseable}}

## 版本兼容性

{{Compat java.lang.AutoCloseable}}

{{MemberCompat java.lang.AutoCloseable}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`close()`](close/) —— 关闭资源、释放底层资源的唯一方法
- [`Throwable`](../Throwable/index.md) —— 提供被抑制异常相关的方法
- {{Jref java.lang.Throwable#getSuppressed}} —— 读取被抑制的异常
- {{Jref java.lang.Throwable#addSuppressed}} —— 添加被抑制的异常
