---
title: asList()
compat: java.util.Arrays#asList
---

# asList()

```java
public static <T> List<T> asList(T... array)
```

## 描述

`Arrays` 的 **`asList`** 把数组（或一串元素）包装成 `List`——**不复制**：返回的 `List` 背后就是那个数组，`set` 会写回数组，数组的改动也反映到 `List`；但长度固定，`add` / `remove` 一律抛 `UnsupportedOperationException`。

参数本身就是可变参数：`Arrays.asList("a", "b")` 和 `Arrays.asList(arr)` 都行。

三个最常见的事故：

- **往它身上 `add`**：编译没问题，一跑就炸。要可变的，`new ArrayList<>(Arrays.asList(...))` 复制一份。
- **传基本类型数组**：`Arrays.asList(nums)`（`nums` 是 `int[]`）得到的不是 `List<Integer>`，而是**只有一个元素的 `List<int[]>`**——因为 `int[]` 本身是个对象，整个数组被当成一个元素。装箱要靠 `Arrays.stream(nums).boxed()` 或 `IntStream.of` 一类的方法。
- **当它是 `ArrayList`**：`asList` 返回的 `ArrayList` 在 `java.util.Arrays` 里，与 `java.util.ArrayList` 只是同名，行为差远了，`instanceof java.util.ArrayList` 是 `false`。

用对了它的地方也多：给旧 API 填 `List` 参数、给 `Collections` 的工具方法（如 `Collections.max`）传数据、测试里造只读断言，都是几行就完事的场景。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>要包装的数组（或一串元素）。<strong>长度</strong>取自它的长度，内容不复制。</dd>
</dl>

## 返回值

一个 `java.util.List`，实现类是 `Arrays` 的内部类 `java.util.Arrays$ArrayList`——**不是** `java.util.ArrayList`，别看错了。几条本质特征：

| 操作 | 行为 |
|---|---|
| `get(i)` / `set(i, x)` | 直接读写背后的数组，`set` 改的是原数组 |
| `size()` | 固定，永远等于包装时的数组长度 |
| `add` / `remove` / `clear` | `UnsupportedOperationException` |
| `contains` / `indexOf` / `forEach` | 都有，它实现了整个 `List` 接口 |

## 示例

**包一下就能当 List 用**

<!-- doctest java/util/Arrays/Functional.java#as-list -->
```java
List<String> names = Arrays.asList("a", "b", "c");
System.out.println("内容: " + names);
// => 内容: [a, b, c]
System.out.println("长度固定吗: " + names.size());
// => 长度固定吗: 3
```
<!-- /doctest -->

**定长：能改不能加**

<!-- doctest java/util/Arrays/Functional.java#as-list-fixed -->
```java
String[] backing = {"a", "b", "c"};
List<String> fixed = Arrays.asList(backing);
try {
    fixed.add("d");
} catch (UnsupportedOperationException e) {
    System.out.println("add -> UnsupportedOperationException（固定长度）");
// => add -> UnsupportedOperationException（固定长度）
}
fixed.set(0, "z");
System.out.println("set 可以改: " + fixed);
// => set 可以改: [z, b, c]
System.out.println("写回了背后的原数组: " + Arrays.toString(backing));
// => 写回了背后的原数组: [z, b, c]
```
<!-- /doctest -->

`set` 没有抛异常，而且**写回了背后的原数组**：`backing` 是包装前的 `String[]`，`set(0, "z")` 之后它也变成了 `z`。

**基本类型数组的坑**

<!-- doctest java/util/Arrays/Functional.java#as-list-line -->
```java
int[] nums = {1, 2, 3};
System.out.println("基本类型数组包出来只有 1 个元素: " + Arrays.asList(nums).size());
// => 基本类型数组包出来只有 1 个元素: 1
System.out.println("用装箱后的才逐个入列: " + Arrays.asList(1, 2, 3));
// => 用装箱后的才逐个入列: [1, 2, 3]
```
<!-- /doctest -->

第二个调用没有数组，`1, 2, 3` 被自动装箱成三个 `Integer`，逐个进 `List`。

**要可变就再包一层**

<!-- doctest java/util/Arrays/Functional.java#as-list-mutable-copy -->
```java
List<String> copy = new ArrayList<>(Arrays.asList("a", "b"));
copy.add("c");
System.out.println("包一层 ArrayList 才能加: " + copy);
// => 包一层 ArrayList 才能加: [a, b, c]
```
<!-- /doctest -->

`new ArrayList<>(...)` 按内容复制出真正的动态数组，加删都行，与原数组从此互不影响。

## 版本兼容性

{{Compat java.util.Arrays#asList}}

## 参见

- {{Jref java.util.Arrays#stream}} —— 基本类型数组转成带装箱的流，`int[]` 想逐个处理走这里
- {{Jref java.util.Arrays#toString}} —— 打印一维数组内容
- {{Jref java.util.Arrays#equals}} —— 比较两个数组内容
