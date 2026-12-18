---
title: InheritableThreadLocal
compat: java.lang.InheritableThreadLocal
---

# InheritableThreadLocal

**`InheritableThreadLocal`** 是 `ThreadLocal` 的子类：除了每个线程各自一份值之外，它还会在**创建子线程**时，把父线程当前的值自动传给子线程作为初值。

```java
public class InheritableThreadLocal<T> extends ThreadLocal<T>
```

## 描述

`InheritableThreadLocal` 扩展了 `ThreadLocal`，在父线程与子线程之间提供值的继承：当一个子线程被创建时，对于父线程有值的每一个可继承线程局部变量，子线程都会收到一份初始值。正常情况下子线程的值与父线程相同；通过覆盖 `childValue` 方法，可以把子线程的值变成父线程值的任意函数。

| 成员 | 作用 |
|---|---|
| [`InheritableThreadLocal(...)`](InheritableThreadLocal/index.md) | 构造一个可继承的线程局部变量 |
| [`childValue(T)`](childValue/index.md) | 由父线程在子线程启动前调用，计算子线程的初始值；默认原样返回 |

**什么时候用它。** 当某个按线程维护的属性（例如用户 ID、事务 ID）需要自动传递到新创建的子线程时，优先使用可继承线程局部变量而不是普通的线程局部变量。典型场景是入口线程先记录请求上下文，后续由它创建的工作线程自动带上同一份上下文，而不必手动把值塞进 `Runnable` 构造器。

**继承的时机与边界。**

- 值的复制发生在子线程**被创建**的时候，也就是 `Thread` 构造期间，由父线程执行 `childValue`；子线程启动后，父线程再 `set` 新值不会影响已经创建的线程。
- 子线程拿到的是入口时刻的值的一份拷贝；子线程自己再 `set` 或 `remove` 也只影响它自己，不会回写给父线程。
- 如果目标线程是线程池里早已创建的线程，它的可继承值来自**创建那个工作线程的线程**，而不是提交任务的线程；在线程池场景下需要特别留意这一点。

**与 `ThreadLocal` 的关系。** 读写方式完全一致：`get`、`set`、`remove`、`initialValue` 都继承自 `ThreadLocal`。区别只在于底层存储：`InheritableThreadLocal` 把变量放进线程的 `inheritableThreadLocals` 表，而普通 `ThreadLocal` 放进 `threadLocals` 表，因此只有前者会在线程创建时被复制给子线程。

## 示例

父线程设置值后创建子线程，子线程在创建时就收到了当时的快照；父线程之后再改值，已创建的子线程不受影响，而之后新建的子线程会拿到新值。

<!-- doctest java/lang/InheritableThreadLocal/InheritableThreadLocalBasics.java#InheritableThreadLocal-class -->
```java
final InheritableThreadLocal<String> userId = new InheritableThreadLocal<String>();
userId.set("user-42");
Thread child = new Thread(new Runnable() {
    public void run() {
        System.out.println("子线程继承到: " + userId.get());
// => 子线程继承到: user-42
    }
});
child.start();
child.join();
System.out.println("父线程的值: " + userId.get());
// => 父线程的值: user-42
userId.set("user-99");
Thread child2 = new Thread(new Runnable() {
    public void run() {
        System.out.println("新建子线程继承到更新后的值: " + userId.get());
// => 新建子线程继承到更新后的值: user-99
    }
});
child2.start();
child2.join();
```
<!-- /doctest -->

{{Members java.lang.InheritableThreadLocal}}

## 版本兼容性

{{Compat java.lang.InheritableThreadLocal}}

{{MemberCompat java.lang.InheritableThreadLocal}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`ThreadLocal`](../ThreadLocal/index.md) —— 父类，不向子线程传递值的普通线程局部变量
- {{Jref java.lang.InheritableThreadLocal#childValue}} —— 覆盖它来定制传给子线程的初始值
- {{Jref java.lang.InheritableThreadLocal#InheritableThreadLocal}} —— 构造器
