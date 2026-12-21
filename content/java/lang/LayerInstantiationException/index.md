---
title: LayerInstantiationException
compat: java.lang.LayerInstantiationException
---

# LayerInstantiationException

**`LayerInstantiationException`** 表示创建模块层（module layer）失败，是 `ModuleLayer` 相关操作抛出的非受检异常。

```java
public class LayerInstantiationException extends RuntimeException
```

## 描述

当创建层（layer）失败时，抛出 `LayerInstantiationException`。模块层由 `ModuleLayer` 表示，可以通过 `ModuleLayer.boot()` 获取启动层，或由配置创建自定义层；创建过程中如果模块定义冲突、找不到模块或层配置无法满足要求，就会以这个异常报告失败。

**它属于非受检异常。** `LayerInstantiationException` 继承自 `RuntimeException`，再往上继承 `Exception`、`Throwable`，不是 `Error`。调用创建模块层的方法时不需要在签名里声明它，但一旦失败通常意味着整个层无法建立，很难就地恢复；在需要容错的场合（例如加载可选插件或独立配置的层）可以在边界处捕获它并记录失败原因。

**常见失败原因。** javadoc 没有逐项列举创建模块层失败的所有条件；从 `ModuleLayer` 的定义来看，可能的失败包括多个模块导出同名包导致的冲突、模块依赖不满足或模块无法找到、配置与父层之间的不一致等。具体条件以 `ModuleLayer` 创建方法的文档为准。

**异常载荷。** 按官方 javadoc，这个异常只表示「创建层失败」这一信号，本身不定义额外的方法或诊断状态；失败的具体原因通过详细消息和 cause 携带。

**包装根因。** 失败往往由下层异常引起，创建方法会把原始异常作为 cause 附在 `LayerInstantiationException` 上；用 `Throwable.getCause()` 可以取回它。构造实例时也可以自己传入详细消息与 cause。

**构造对象。** 它有四个构造器：无参、只带详细消息、只带 cause、同时带详细消息与 cause；消息与 cause 都允许为 `null`。详见 [`LayerInstantiationException(...)`](constructors/index.md)。

## 示例

**抛出并捕获**

<!-- doctest java/lang/LayerInstantiationException/LayerInstantiationExceptionBasics.java#throw-and-catch -->
```java
try {
    throw new LayerInstantiationException("无法创建模块层");
} catch (LayerInstantiationException e) {
    System.out.println("捕获 -> " + e.getClass().getName());
// => 捕获 -> java.lang.LayerInstantiationException
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> 无法创建模块层
    System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
// => 是 RuntimeException -> true
}
```
<!-- /doctest -->

**非受检异常的继承关系**

<!-- doctest java/lang/LayerInstantiationException/LayerInstantiationExceptionBasics.java#hierarchy -->
```java
System.out.println("是 RuntimeException -> " + RuntimeException.class.isAssignableFrom(LayerInstantiationException.class));
// => 是 RuntimeException -> true
System.out.println("是 Exception -> " + (Exception.class.isAssignableFrom(LayerInstantiationException.class)));
// => 是 Exception -> true
System.out.println("是 Error -> " + (Error.class.isAssignableFrom(LayerInstantiationException.class)));
// => 是 Error -> false
```
<!-- /doctest -->

**包装根因**

<!-- doctest java/lang/LayerInstantiationException/LayerInstantiationExceptionBasics.java#wrap-cause -->
```java
IllegalStateException root = new IllegalStateException("模块定义冲突");
LayerInstantiationException wrapped = new LayerInstantiationException(root);
System.out.println("getMessage() -> " + wrapped.getMessage());
// => getMessage() -> java.lang.IllegalStateException: 模块定义冲突
System.out.println("getCause() == root -> " + (wrapped.getCause() == root));
// => getCause() == root -> true
```
<!-- /doctest -->

{{Members java.lang.LayerInstantiationException}}

## 版本兼容性

{{Compat java.lang.LayerInstantiationException}}

{{MemberCompat java.lang.LayerInstantiationException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`RuntimeException`](../RuntimeException/index.md) —— 直接父类
- [`ModuleLayer`](../ModuleLayer/index.md) —— 模块层，创建失败时抛出本异常
- {{Jref java.lang.ModuleLayer#boot}} —— 获取启动层
- {{Jref java.lang.Throwable#getCause}} —— 读取失败的根因
- [`LayerInstantiationException(...)`](constructors/index.md) —— 四个构造器
