---
title: finalize()
compat: java.lang.Object#finalize
---

# finalize()

```java
protected void finalize() throws Throwable
```

## 描述

GC 决定回收对象前调用一次的「清理钩子」。**已废弃**，任何正确性都不该建立在它身上。

它不在公开成员里（`protected`，写给子类），用反射看真实签名：

## 返回值

没有返回值。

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
