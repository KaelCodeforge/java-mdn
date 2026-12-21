---
title: setAll()
compat: java.util.Arrays#setAll
---

# setAll()

```java
public static void setAll(int[] array, IntUnaryOperator generator)
public static void setAll(double[] array, IntToDoubleFunction generator)
public static void setAll(long[] array, IntToLongFunction generator)
public static <T> void setAll(T[] array, IntFunction<? extends T> generator)
```

## 描述

`Arrays` 的 **`setAll`** 按下标批量生成数组的每个元素：你给一个「下标 → 值」的函数，它把函数结果依次填进数组。{{Jref java.util.Arrays#fill}} 只能填同一个值，`setAll` 每个位置都可以不同。

如果生成函数抛出了异常，异常会原样传递给调用方，并且数组会处于不确定（indeterminate）的状态——可能只有一部分元素已被更新。

共 4 个重载：`int` / `long` / `double` 各一个专用函数接口，对象数组一个泛型版。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>要初始化的数组，就地覆盖全部元素。函数抛出的异常会原样传给调用方（不会半途吞掉），此时数组处于不确定状态。</dd>
<dt><code>generator</code></dt>
<dd>接受一个下标、并为该位置生成期望值的函数。为 <code>null</code> 时抛 <code>NullPointerException</code>。</dd>
</dl>

填的顺序按 `IntStream.range` 语义是 0、1、2 递增（但不保证实际执行顺序，所以 generator 必须只依赖下标、不能依赖「上一个元素」）。

它等价于一行循环：

```java
for (int i = 0; i < array.length; i++) {
    array[i] = generator.applyAsInt(i);
}
```

差别在表达力：`i -> i * i` 比三行循环直接。但注意 `setAll` 不是流——它是**写**操作，返回 `void`；要「读数组算出新值」用 {{Jref java.util.Arrays#stream}}。

generator 只拿到**下标**这一个输入，拿不到数组里已有的值。需要「基于旧值更新」的场合（比如每个元素乘 2），`setAll` 帮不上，得自己写循环或用流重新生成整个数组。

## 返回值

没有返回值。

## 示例

**下标平方**

<!-- doctest java/util/Arrays/Functional.java#set-all -->
```java
int[] squares = new int[5];
Arrays.setAll(squares, i -> i * i);
System.out.println("下标平方: " + Arrays.toString(squares));
// => 下标平方: [0, 1, 4, 9, 16]
```
<!-- /doctest -->

`i -> i * i` 依次收到 0、1、2、3、4，产出 0、1、4、9、16。

## 版本兼容性

{{Compat java.util.Arrays#setAll-int-IntUnaryOperator, java.util.Arrays#setAll-long-IntToLongFunction, java.util.Arrays#setAll-T-IntFunction, java.util.Arrays#setAll-double-IntToDoubleFunction}}

## 参见

- {{Jref java.util.Arrays#parallelSetAll}} —— 同一件事，多核一起算
- {{Jref java.util.Arrays#fill}} —— 所有位置填同一个值时更直接
- {{Jref java.util.Arrays#stream}} —— 反方向：从数组读出值做计算
