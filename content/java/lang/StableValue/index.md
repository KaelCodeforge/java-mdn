---
title: StableValue
compat: java.lang.StableValue
---

# StableValue

**`StableValue`** 是一个内容至多设置一次的稳定值容器：首次设置之后内容不可更改，可以安全地在多个线程间共享。

## 描述

稳定值（stable value）保存一份内容，这份内容**至多被设置一次**。通常通过静态工厂 {{Jref java.lang.StableValue#of}} 创建：

```java
public interface StableValue<T>
```

- `StableValue.of()` 返回一个**未设置**（unset）的稳定值，还没有内容；
- `StableValue.of(contents)` 返回一个创建时就已经设置好内容的稳定值。

未设置的稳定值可以通过 {{Jref java.lang.StableValue#trySet}}、{{Jref java.lang.StableValue#setOrThrow}} 或 {{Jref java.lang.StableValue#orElseSet}} 设置内容，类型为 `T`。一旦设置，内容永远不再改变，可以通过 {{Jref java.lang.StableValue#orElseThrow}}、{{Jref java.lang.StableValue#orElse}} 或 {{Jref java.lang.StableValue#orElseSet}} 读取。可以用 {{Jref java.lang.StableValue#isSet}} 查询当前是否已设置。

例如，下面的 `logger` 是一个内容类型为 `Logger` 的稳定值字段，初始为未设置；随后检查它的状态，如果仍未设置就设置其内容：

```java
public class Component {
    private static final StableValue<Logger> logger = StableValue.of();

    Logger getLogger() {
        return logger.orElseSet(() -> Logger.create(Component.class));
    }
}
```

`orElseSet(supplier)` 仅在未设置时调用 `supplier` 计算内容；多个线程同时调用时也只会有一个结果被成功设置，其余线程读到同一个已设置的内容。`setOrThrow` 在已设置时抛出 `IllegalStateException`，`trySet` 在已设置时返回 `false`。

稳定值的内容应当是不可变的；如果内容本身可变，所有对它的访问都需要适当的同步。

### 由稳定值派生的函数与集合

`StableValue` 还提供一组静态工厂，用来得到**结果稳定、按需缓存**的函数与不可变集合，它们内部同样遵循"每个输入只计算一次"的语义：

| 工厂 | 返回 | 行为 |
|---|---|---|
| {{Jref java.lang.StableValue#supplier}} | `Supplier<T>` | 首次调用时计算并缓存结果 |
| {{Jref java.lang.StableValue#function}} | `Function<T, R>` | 对允许输入集合中的每个输入缓存结果 |
| {{Jref java.lang.StableValue#intFunction}} | `IntFunction<R>` | 对 `[0, size)` 范围内的每个 `int` 输入缓存结果 |
| {{Jref java.lang.StableValue#list}} | `List<E>` | 给定大小的不可变列表，元素按需计算并缓存 |
| {{Jref java.lang.StableValue#map}} | `Map<K, V>` | 键在构造时确定、值按需计算并缓存的不可变映射 |

### 相等性

`equals` 只在**同一个实例**（`this == obj`）时返回 `true`，`hashCode` 是对象本身的哈希码；稳定值按对象身份比较，不比较内容。

> 这是一个**预览 API**（preview feature），使用它需要启用预览特性，例如编译与运行时加上 `--enable-preview`。预览 API 的行为在后续版本中可能变化。

{{Members java.lang.StableValue}}

## 版本兼容性

{{Compat java.lang.StableValue}}

{{MemberCompat java.lang.StableValue}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`ScopedValue`](../ScopedValue/index.md) —— 按线程绑定、在动态作用域内共享值
- [`Supplier`](../../util/function/Supplier/index.md) —— `supplier` 工厂返回的接口
