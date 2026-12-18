---
title: getInstance()
compat: java.lang.StackWalker#getInstance
---

# getInstance()

取得一个 `StackWalker` 实例。四个重载分别对应：不指定选项、指定单个选项、指定一组选项、以及一组选项外加一个深度估计值。

```java
public static StackWalker getInstance()
public static StackWalker getInstance(java.util.Set<java.lang.StackWalker.Option> options)
public static StackWalker getInstance(java.util.Set<java.lang.StackWalker.Option> options, int estimateDepth)
public static StackWalker getInstance(StackWalker.Option option)
```

`getInstance()` 返回的遍历器会跳过所有隐藏帧，并且不保留 `Class` 引用，也就是默认只提供类名和方法信息。传入空的 `options` 集合效果相同，实现上会复用同一个默认实例。

带选项的重载按给定的 `Option` 配置能访问的栈帧信息：例如要调用 `getCallerClass()` 或 `StackFrame.getDeclaringClass()`，就必须带上 `RETAIN_CLASS_REFERENCE`；要看到反射帧则传入 `SHOW_REFLECT_FRAMES`。

`estimateDepth` 是一个提示：告诉遍历器预计会遍历多少层栈帧，供其估计缓冲区大小。它必须大于 0，否则立刻抛出 `IllegalArgumentException`。

## 参数

<dl class="api-list">
<dt><code>option</code></dt>
<dd>单个遍历选项，例如 <code>StackWalker.Option.RETAIN_CLASS_REFERENCE</code>。为 <code>null</code> 时抛出 <code>NullPointerException</code>。</dd>
<dt><code>options</code></dt>
<dd>一组遍历选项，决定能访问哪些栈帧信息；空集合表示不开启任何选项，与无参 <code>getInstance()</code> 相同。为 <code>null</code> 时抛出 <code>NullPointerException</code>。</dd>
<dt><code>estimateDepth</code></dt>
<dd>预计要遍历的栈帧数，只作为缓冲区大小的估计提示，必须大于 0。</dd>
</dl>

## 返回值

返回配置好的 `StackWalker` 实例（每次调用都返回 `StackWalker`，不会返回 `null`）：

- `getInstance()` 和空的 `options`：返回跳过隐藏帧、不保留类引用的遍历器；无参调用在实现上复用同一个默认实例。
- 传入非空选项：返回应用了这些选项的新遍历器（同一次配置的多个选项由 `Set` 传入；带 `estimateDepth` 的版本按该提示分配缓冲区）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `estimateDepth <= 0` | `IllegalArgumentException` |
| `option` 或 `options` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/StackWalker/StackWalkerBasics.java#getInstance -->
```java
StackWalker plain = StackWalker.getInstance();
StackWalker keepClass = StackWalker.getInstance(Option.RETAIN_CLASS_REFERENCE);
StackWalker both = StackWalker.getInstance(
        Set.of(Option.RETAIN_CLASS_REFERENCE, Option.SHOW_REFLECT_FRAMES));
StackWalker shallow = StackWalker.getInstance(Set.<Option>of(), 8);
System.out.println("plain 是单例: " + (plain == StackWalker.getInstance()));
// => plain 是单例: true
System.out.println("空选项也复用默认实例: " + (StackWalker.getInstance(Set.<Option>of()) == plain));
// => 空选项也复用默认实例: true
System.out.println("带选项返回新实例: " + (keepClass != plain));
// => 带选项返回新实例: true
System.out.println("多选项: " + (both != plain));
// => 多选项: true
System.out.println("带深度估计: " + (shallow != plain));
// => 带深度估计: true
try {
    StackWalker.getInstance(Set.<Option>of(), 0);
} catch (IllegalArgumentException e) {
    System.out.println("estimateDepth<=0: " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => estimateDepth<=0: IllegalArgumentException: estimateDepth must be > 0
}
```
<!-- /doctest -->

无参调用与传空集合拿到的是同一个默认实例；只要带上选项或深度估计，就会得到一个独立的遍历器。`estimateDepth` 传 `0` 时异常消息是 `estimateDepth must be > 0`。

## 版本兼容性

{{Compat java.lang.StackWalker#getInstance, java.lang.StackWalker#getInstance-Set, java.lang.StackWalker#getInstance-Set-int, java.lang.StackWalker#getInstance-StackWalkerOption}}

## 参见

- [`Option`](../Option/index.md) —— 可选的全部配置项
- {{Jref java.lang.StackWalker#walk}} —— 用取得或创建的遍历器读取栈帧
- {{Jref java.lang.StackWalker#getCallerClass}} —— 依赖 `RETAIN_CLASS_REFERENCE` 的便捷方法
- [`StackWalker`](../index.md) —— 这个类型的全部成员
