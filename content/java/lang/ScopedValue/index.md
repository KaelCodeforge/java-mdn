---
title: ScopedValue
compat: java.lang.ScopedValue
---

# ScopedValue

**`ScopedValue`** 是一种可以在方法之间安全、高效共享的值：它不需要通过方法参数逐层传递，而是以动态作用域的方式绑定到当前线程的一段有界执行期间。

```java
public final class ScopedValue<T>
```

## 描述

`ScopedValue` 是一个可以在不使用方法参数的情况下，安全且高效地共享给各个方法的值。

在 Java 编程语言里，数据通常通过方法参数传给方法。数据往往需要穿过一长串方法调用才能到达真正使用它的方法，调用链上的每个方法都必须声明这个参数，而且每个方法都能访问这份数据。`ScopedValue` 提供了一种把数据传给远处方法（通常是回调）的手段，而不需要使用方法参数。实际上，`ScopedValue` 就像是一个**隐式方法参数**：仿佛调用链上的每个方法都多了一个参数，只是没有方法声明它，而且只有持有该 `ScopedValue` 对象的方法才能访问它的值。这样一来，调用方就能安全地经由一系列既不声明该参数、也无法访问该数据的中间方法，把数据传给远处的被调方。

`ScopedValue` API 的工作方式是把一个 `ScopedValue` 对象**绑定**到某个值，并在一段有界的方法执行期间保持绑定。这个方法可以调用另一个方法，后者又调用别的方法；这一系列展开的方法执行定义了一个**动态作用域**。持有该 `ScopedValue` 对象的代码可以读取它的值。当最初的方法正常结束或抛出异常时，`ScopedValue` 对象恢复为**未绑定**状态。`ScopedValue` API 支持把一个 `ScopedValue` 绑定到值后执行一个 `Runnable`，或执行一个 {{Jref java.lang.ScopedValue#CallableOp}}。

例如，下面的代码把作用域值 `NAME` 绑定到 `"duke"`，用于执行一个 `Runnable` 的 `run` 方法；`run` 方法又会调用 `doSomething`：

```java
private static final ScopedValue<String> NAME = ScopedValue.newInstance();

ScopedValue.where(NAME, "duke").run(() -> doSomething());
```

由 `doSomething` 直接或间接执行、且能访问 `NAME` 字段的代码，可以调用 `NAME.get()` 读到 `"duke"`。`NAME` 在执行 `run` 方法期间处于绑定状态，`run` 完成后恢复未绑定。

上面的例子用 `run` 调用的是不返回结果的方法；需要调用返回结果的方法时，`call` 方法可以用来执行一个 {{Jref java.lang.ScopedValue#CallableOp}}。`ScopedValue` 定义了 {{Jref java.lang.ScopedValue#where}} 方法，用于提前累积多个（`ScopedValue` 到值的）映射，再在全部绑定生效的情况下调用某个方法。

### 绑定按线程隔离

`ScopedValue` 对值的绑定是**按线程**的。调用 `run` 会在当前线程中执行一个方法，期间把某个 `ScopedValue` 绑定到一个值；{{Jref java.lang.ScopedValue#get}} 返回的是当前线程所绑定的值。

例如，一个线程执行的代码调用：

```java
ScopedValue.where(NAME, "duke1").run(() -> doSomething());
```

而另一个线程执行的代码调用：

```java
ScopedValue.where(NAME, "duke2").run(() -> doSomething());
```

那么 `doSomething`（以及它调用的任何方法）中调用 `NAME.get()` 时，读到的会是 `"duke1"` 或 `"duke2"`，取决于当前正在执行的是哪个线程。

### ScopedValue 作为能力

`ScopedValue` 对象应当被当作一种**能力**（capability），或当作在它被绑定时访问其值的钥匙。安全使用取决于访问控制（见《The Java Virtual Machine Specification》5.4.4 节），并且要注意不要共享该 `ScopedValue` 对象。很多情况下，`ScopedValue` 会声明在一个 `final` 静态字段里，使它只对单个类（或嵌套类）中的代码可见。

### 重新绑定

`ScopedValue` API 允许为**嵌套的动态作用域**建立新的绑定，这称为**重新绑定**（rebinding）。一个已经绑定到某个值的 `ScopedValue`，可以在一个新的有界方法执行期间绑定到新值；由该方法执行的代码展开定义了一个嵌套的动态作用域。当这个方法完成时，该 `ScopedValue` 的值恢复为之前的值。

例如，假设 `doSomething` 执行的代码把 `NAME` 绑定到一个新值：

```java
ScopedValue.where(NAME, "duchess").run(() -> doMore());
```

那么 `doMore()` 直接或间接执行、且调用 `NAME.get()` 的代码会读到 `"duchess"`。当 `doMore()` 完成后，`NAME` 的值恢复为 `"duke"`。

### 继承

`ScopedValue` 支持跨线程共享，但这种共享仅限于结构化的场景：子线程在父线程的有界执行期间内启动并终止。使用 `StructuredTaskScope` 时，创建 `StructuredTaskScope` 的那一刻会捕获作用域值绑定，随后通过 `fork` 方法在该任务作用域中启动的所有线程都会继承这些绑定。

跨线程共享的 `ScopedValue` 所绑定的值必须是不可变对象，或者对值的所有访问都做了适当的同步。

在下面的例子中，`NAME` 被绑定到 `"duke"` 用于执行一个可运行操作；`run` 方法里的代码创建了一个 `StructuredTaskScope` 并 fork 了三个任务。这些线程运行 `childTask1()`、`childTask2()`、`childTask3()` 时直接或间接调用 `NAME.get()`，都会读到 `"duke"`。

```java
private static final ScopedValue<String> NAME = ScopedValue.newInstance();

ScopedValue.where(NAME, "duke").run(() -> {
    try (var scope = new StructuredTaskScope<String>()) {
        scope.fork(() -> childTask1());
        scope.fork(() -> childTask2());
        scope.fork(() -> childTask3());
        scope.join();
        // ...
    }
});
```

除非另有说明，向本类中的方法传入 `null` 参数都会抛出 `NullPointerException`。

> **API 注记：** 当目标是不使用方法参数进行「单向传输」数据时，应当优先选择 `ScopedValue` 而不是 `ThreadLocal`。`ThreadLocal` 虽然也能在不使用方法参数的情况下把数据传给方法，但存在若干问题：它无法阻止远处的被调方设置新值；它的生命周期没有界限，除非显式移除，否则方法完成后值仍然存在；继承的代价很高，每创建一个子线程都要复制一份线程局部变量到值的映射。

> **实现注记：** 作用域值被设计为只使用相当少的数量。`get()` 初次调用时会搜索外层作用域，找到该作用域值最内层的绑定，然后把搜索结果缓存在一个小的线程局部缓存中；此后对同一个作用域值调用 `get()` 几乎总是很快。但是，如果程序循环使用大量作用域值，缓存命中率会变低，性能也会变差。这个设计让 `StructuredTaskScope` 线程继承作用域值的代价非常低，本质上只是复制一个指针；离开作用域值绑定也只需要更新一个指针。由于每线程的作用域值缓存很小，客户端应尽量减少同时绑定的作用域值数量；例如需要以这种方式传递多个值时，可以创建一个记录类持有这些值，再把单个 `ScopedValue` 绑定到该记录类的实例上。实现还提供 `java.lang.ScopedValue.cacheSize`（控制每线程缓存大小，默认 16 项，可在 2 到 16 之间取 2 的整数次幂）和 `jdk.preserveScopedValueCache`（默认 `true`，表示虚拟线程阻塞时保留缓存）两个系统属性来调节性能。

## 成员一览

| 场景 | 成员 | 说明 |
|---|---|---|
| 创建作用域值 | {{Jref java.lang.ScopedValue#newInstance}} | 返回一个对所有线程都未绑定的新实例 |
| 绑定并执行操作 | {{Jref java.lang.ScopedValue#where}} | 返回持有单个映射的 `Carrier`，可继续链式累积映射 |
| | [`Carrier`](Carrier/index.md) | 不可变的映射载体，通过 `run` 或 `call` 让映射在一定期间内绑定生效 |
| 读取绑定值 | {{Jref java.lang.ScopedValue#get}} | 未绑定时抛 `NoSuchElementException` |
| | {{Jref java.lang.ScopedValue#isBound}} | 判断当前线程是否已绑定 |
| | {{Jref java.lang.ScopedValue#orElse}} | 未绑定时返回给定的默认值 |
| | {{Jref java.lang.ScopedValue#orElseThrow}} | 未绑定时抛出由函数生成的异常 |
| 哈希 | {{Jref java.lang.ScopedValue#hashCode}} | 返回对象的哈希码 |
| 嵌套操作接口 | [`CallableOp`](CallableOp/index.md) | 返回结果、可抛异常的函数式接口，供 `Carrier.call` 使用 |

## 示例

下面演示最基本的绑定、读取、嵌套重新绑定与返回结果的操作：

```java
public class ScopedValueDemo {
    private static final ScopedValue<String> NAME = ScopedValue.newInstance();

    public static void main(String[] args) {
        System.out.println("作用域外 isBound: " + NAME.isBound());
        System.out.println("作用域外 orElse: " + NAME.orElse("guest"));

        ScopedValue.where(NAME, "duke").run(() -> {
            System.out.println("作用域内 get: " + NAME.get());
            ScopedValue.where(NAME, "duchess").run(() ->
                    System.out.println("嵌套重新绑定 get: " + NAME.get()));
            System.out.println("嵌套结束后 get: " + NAME.get());
        });

        String result = ScopedValue.where(NAME, "duke")
                .call(() -> "hello " + NAME.get());
        System.out.println("call 返回: " + result);
        System.out.println("作用域外 isBound: " + NAME.isBound());
    }
}
```

{{Members java.lang.ScopedValue}}

## 版本兼容性

{{Compat java.lang.ScopedValue}}

{{MemberCompat java.lang.ScopedValue}}

## 参见

- [`ThreadLocal`](../ThreadLocal/index.md) —— 另一种把数据隐式传给方法的方式，生命周期与继承语义不同
- [`StructuredTaskScope`](../../util/concurrent/StructuredTaskScope/index.md) —— 创建作用域时捕获绑定并继承给 fork 出的线程
- [`java.lang`](../index.md) —— 本包全部类型
