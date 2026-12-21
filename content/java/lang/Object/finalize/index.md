---
title: finalize()
compat: java.lang.Object#finalize
---

# finalize()

```java
protected void finalize() throws Throwable
```

## 描述

`finalize` 在垃圾回收器确定该对象已没有任何引用时由垃圾回收器调用。子类重写 `finalize` 方法以释放系统资源或执行其他清理。GC 决定回收对象前调用一次的「清理钩子」。**已废弃**，任何正确性都不该建立在它身上。

**官方约定**

- 当 Java 虚拟机确定已不存在任何方式让尚未结束的线程访问该对象（因其他准备被终结的对象或类执行终结动作而导致的访问除外）时，`finalize` 会被调用。`finalize` 方法可以采取任何动作，包括让该对象重新对其他线程可用；不过它的通常用途是在对象被不可撤销地丢弃之前执行清理动作。例如，表示输入/输出连接的对象，其 `finalize` 方法可以执行显式的 I/O 事务，在对象被永久丢弃前断开连接。
- 类 `Object` 的 `finalize` 方法不执行任何特殊动作，只是正常返回。`Object` 的子类可以重写这一定义。
- 语言不保证哪个线程会调用某个对象的 `finalize` 方法。但可以保证，调用 `finalize` 的线程在调用时不持有任何用户可见的同步锁。如果 `finalize` 方法抛出未捕获的异常，该异常会被忽略，且该对象的终结过程终止。
- 对象的 `finalize` 方法被调用后，在虚拟机再次确定已不存在任何方式（包括其他准备被终结的对象或类可能执行的动作）可以访问该对象之前，不会采取进一步动作；届时该对象可能被丢弃。
- 对于任意给定对象，虚拟机绝不会调用 `finalize` 方法超过一次。
- `finalize` 方法抛出的任何异常都会导致该对象的终结被中止，但除此之外会被忽略。

它不在公开成员里（`protected`，写给子类）；下面的示例用反射查看真实签名。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 方法本身抛出异常 | `Throwable` |

抛出未捕获的异常时，该异常会被忽略，并终止该对象的终结过程。

## 示例

<!-- doctest java/lang/Object/ObjectBasics.java#finalize-signature -->
```java
Method fin = Object.class.getDeclaredMethod("finalize");
System.out.println(fin.toGenericString());
// => protected void java.lang.Object.finalize() throws java.lang.Throwable
System.out.println("访问级别是 protected：" + Modifier.isProtected(fin.getModifiers()));
// => 访问级别是 protected：true
```
<!-- /doctest -->

**为什么废弃**

- **不保证执行**：JVM 正常退出时没被回收的对象，`finalize` 不会跑。
- **不保证及时**：清理排队跟不上分配速度，会拖垮甚至 `OutOfMemoryError`。
- **只调用一次**：`finalize` 里把 `this` 存回静态字段（复活）也只有这一次机会，第二次回收直接跳过。
- **异常被忽略**：抛出的任何异常都被丢弃，最多打一行日志。

替代方案：清理逻辑放 `try-with-resources` / `close()`（`AutoCloseable`）；`ReferenceQueue` + `PhantomReference` 处理对象销毁后的外部资源。

## 版本兼容性

{{Compat java.lang.Object#finalize}}

## 参见

- [clone](../clone/) —— 同为 `protected` 约定，同样属于「看得见但不建议碰」的部分
