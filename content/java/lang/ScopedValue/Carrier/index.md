---
title: Carrier
compat: java.lang.ScopedValue#Carrier
---

# Carrier

把作用域值作为键映射到值的载体；它用来累积多组映射，使一个操作（`Runnable` 或 `ScopedValue.CallableOp`）执行时，映射中的全部作用域值都绑定到各自的值。

```java
public static final class Carrier
```

## 描述

`Carrier` 是 `ScopedValue` 中声明的嵌套类，表示一组「作用域值键到值」的映射。它的典型用法是先累积映射，再统一生效，例如下面的代码让 `k1` 绑定（或重新绑定）到 `v1`，同时让 `k2` 绑定（或重新绑定）到 `v2`：

```java
ScopedValue.where(k1, v1).where(k2, v2).run(() -> ...);
```

`Carrier` 是**不可变且线程安全**的：`where` 方法返回新的 `Carrier` 对象，不会修改已有的映射；如果载体中已经有某个键的映射，新映射会覆盖旧值。除非另有说明，向本类的方法传入 `null` 参数都会抛出 `NullPointerException`。

`Carrier` 通过方法与调用方、`ScopedValue` 配合：

| 方法 | 作用 |
|---|---|
| `where(ScopedValue<T> key, T value)` | 返回新的 `Carrier`，保留当前载体的映射并加上或覆盖 `key` 到 `value` 的映射 |
| `get(ScopedValue<T> key)` | 返回该载体中 `key` 映射的值；若该键不在映射中则抛出 `NoSuchElementException` |
| `run(Runnable op)` | 在当前线程中执行 `op`，执行期间载体中的每个作用域值都绑定到对应值；`op` 完成（正常结束或抛出异常）后，每个作用域值恢复为未绑定或之前的值，`op` 抛出的异常会被继续传播 |
| `call(ScopedValue.CallableOp<? extends R, X> op)` | 与 `run` 类似地执行一个有返回值的操作并返回结果；操作抛出的异常 `X` 继续传播 |

作用域值预期以结构化方式使用：如果由该操作直接或间接调用的代码创建了 `StructuredTaskScope` 却没有关闭它，操作完成（无论是正常结束还是抛出异常）时会被检测为结构违规，此时任务作用域会被关闭并抛出 `StructureViolationException`。

## 示例

<!-- doctest java/lang/ScopedValue/ScopedValueJob073.java#Carrier -->
```java
ScopedValue<String> K1 = ScopedValue.newInstance();
ScopedValue<Integer> K2 = ScopedValue.newInstance();
ScopedValue.Carrier carrier = ScopedValue.where(K1, "v1").where(K2, 2);
System.out.println("Carrier.get(K1) -> " + carrier.get(K1));
// => Carrier.get(K1) -> v1
System.out.println("Carrier.get(K2) -> " + carrier.get(K2));
// => Carrier.get(K2) -> 2
try {
    carrier.get(NAME);
} catch (NoSuchElementException ex) {
    System.out.println("未映射的 key -> " + ex.getClass().getSimpleName());
// => 未映射的 key -> NoSuchElementException
}
carrier.run(() -> System.out.println("run 内 K1=" + K1.get() + ", K2=" + K2.get()));
// => run 内 K1=v1, K2=2
String called = carrier.call(() -> K1.get() + "-" + K2.get());
System.out.println("call 返回 -> " + called);
// => call 返回 -> v1-2
System.out.println("run 结束后 K1 未绑定 -> " + !K1.isBound());
// => run 结束后 K1 未绑定 -> true
```
<!-- /doctest -->


## 版本兼容性

{{Compat java.lang.ScopedValue#Carrier}}

## 参见

- {{Jref java.lang.ScopedValue#where}} —— 创建包含单个映射的 `Carrier`
- [`CallableOp`](../CallableOp/index.md) —— `call` 接收的函数式操作接口
- {{Jref java.lang.ScopedValue#get}} —— 读取当前线程绑定的值
- [`ScopedValue`](../index.md) —— 这个类型的全部成员
