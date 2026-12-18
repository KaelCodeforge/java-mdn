---
title: SecurityException
compat: java.lang.SecurityException
---

# SecurityException

**`SecurityException`** 表示安全管理器（security manager）检测到安全违规时抛出，是非受检异常。

```java
public class SecurityException extends RuntimeException
```

## 描述

javadoc 对它的定义是：由安全管理器抛出，用来指示发生了安全违规。也就是说，当一段代码试图执行某个被安全策略禁止的操作，并且由安全管理器（或访问控制器）在做权限检查时进行了拦截，这个异常就会被抛出。

**典型触发点。** 标准库中与安全相关的入口会在真正操作前调用安全管理器的 `check*` 方法，或者直接调用 `SecurityManager.checkPermission`。例如读取或写入文件、建立网络连接、访问系统属性、创建类加载器、退出虚拟机等操作，在安全策略不允许当前代码时都会拒绝执行，并以 `SecurityException` 或其子类向调用方报告。自定义的 `SecurityManager` 子类在覆写检查逻辑时，同样会抛出它来表示拒绝。

**与 `java.security.AccessControlException` 的关系。** `AccessControlException` 是 `java.security` 包里 `SecurityException` 的子类，`AccessController` 在权限不足时抛出的正是它；默认的 `SecurityManager.checkPermission` 会转交给访问控制器，因此典型的“权限被拒绝”异常按 `SecurityException` 捕获同样能接住。需要读取具体的权限对象时，可以单独捕获 `AccessControlException`。

**它是非受检异常。** 继承链是 `SecurityException` → `RuntimeException` → `Exception` → `Throwable`，编译器不会强制调用方捕获或声明它。但安全异常表示安全边界拒绝了操作，**不要**为了“程序继续跑”而吞掉它并继续执行原本被禁止的动作；确实需要降级处理时，捕获后应记录并执行明确的替代路径，或者重新抛出。

**构造对象。** 它有四个构造器：无参、仅详细消息、同时指定消息与原因、仅指定原因，详见 [`SecurityException(...)`](constructors/)。自定义安全检查失败时，优先使用带消息（以及必要时的 cause）的构造器，把被拒绝的操作与原因说清楚。

## 示例

**手工构造并按 `RuntimeException` 捕获**

<!-- doctest java/lang/SecurityException/SecurityExceptionBasics.java#manual-throw -->
```java
try {
    throw new SecurityException("无权读取该文件");
} catch (SecurityException e) {
    System.out.println("捕获类型 -> " + e.getClass().getName());
// => 捕获类型 -> java.lang.SecurityException
    System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
// => 是 RuntimeException -> true
    System.out.println("是 RuntimeException 子类 -> "
            + RuntimeException.class.isAssignableFrom(SecurityException.class));
// => 是 RuntimeException 子类 -> true
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> 无权读取该文件
    System.out.println("getCause() -> " + e.getCause());
// => getCause() -> null
}
```
<!-- /doctest -->

**包装底层原因**

<!-- doctest java/lang/SecurityException/SecurityExceptionBasics.java#wrap-cause -->
```java
IllegalStateException root = new IllegalStateException("安全检查失败");
SecurityException wrapped = new SecurityException("拒绝操作", root);
System.out.println("getMessage() -> " + wrapped.getMessage());
// => getMessage() -> 拒绝操作
System.out.println("getCause() == root -> " + (wrapped.getCause() == root));
// => getCause() == root -> true
```
<!-- /doctest -->

**继承关系**

<!-- doctest java/lang/SecurityException/SecurityExceptionBasics.java#hierarchy -->
```java
System.out.println("直接父类 -> " + SecurityException.class.getSuperclass().getName());
// => 直接父类 -> java.lang.RuntimeException
System.out.println("祖父类 -> "
        + SecurityException.class.getSuperclass().getSuperclass().getName());
// => 祖父类 -> java.lang.Exception
```
<!-- /doctest -->

{{Members java.lang.SecurityException}}

## 版本兼容性

{{Compat java.lang.SecurityException}}

{{MemberCompat java.lang.SecurityException}}

## 参见

- [`SecurityException(...)`](constructors/) —— 4 个构造器的用法与参数
- [`SecurityManager`](../SecurityManager/index.md) —— 抛出该异常的权限检查入口
- [`SecurityManager.checkPermission`](../SecurityManager/checkPermission/index.md) —— 权限判定的总入口
- [`RuntimeException`](../RuntimeException/index.md) —— 直接父类，非受检异常
- [`Error`](../Error/index.md) —— 另一条分支，严重错误不应捕获
- [`java.lang`](../index.md) —— 本包全部类型
