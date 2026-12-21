---
title: forEach()
compat: java.util.ArrayList#forEach
---

# forEach()

```java
public void forEach(java.util.function.Consumer<? super E> action)
```

## 描述

`ArrayList` 的 **`forEach`** 把每个元素依次喂给一个 lambda。它是最短的「只读遍历」写法。

对 `Iterable` 的每个元素执行给定动作，直到所有元素都处理完毕或动作抛出异常。除非实现类另有规定，动作按迭代顺序执行（如果指定了迭代顺序）。动作抛出的异常会原样转交给调用方。

`ArrayList` 继承 `Iterable.forEach` 的默认实现约定：默认实现的行为等同于

```java
for (T t : this) action.accept(t);
```

`ArrayList` 自身重写了该方法，同样按顺序遍历元素，并在遍历后检查是否发生了并发修改。

`for (String s : list)` 和 `list.forEach(s -> ...)` 做同一件事，区别在后者**拿不到 `break`**——想中途退出就得用循环或在 lambda 里抛异常，所以有条件退出的场景仍然用 `for`。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>要对每个元素执行的动作，参数类型是 <code>Consumer&lt;? super E&gt;</code>。它<strong>不该修改</strong>这个列表：调 <code>add</code> / <code>remove</code> 会抛 <code>ConcurrentModificationException</code>；改元素内部字段则不受限制。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `action` 为 `null` | `NullPointerException` |
| `action` 自身抛出的异常 | 原样转交给调用方 |

## 示例

**依次消费**

<!-- doctest java/util/ArrayList/Iterate.java#for-each -->
```java
ArrayList<String> fruits = new ArrayList<String>(Arrays.asList("苹果", "香蕉"));
final StringBuilder seen = new StringBuilder();
fruits.forEach(f -> seen.append(f).append(" "));
System.out.println("forEach 依次收到: " + seen.toString().trim());
// => forEach 依次收到: 苹果 香蕉
```
<!-- /doctest -->

lambda 里改的是外部变量 `seen`——所以它必须是 `final` 的（或等效于 final）。这是 lambda 捕获局部变量的规则，不是 `forEach` 的限制。

**三种遍历写法对比**

```java
for (int i = 0; i < list.size(); i++) { use(list.get(i)); }   // 需要下标时
for (String s : list) { use(s); }                             // 最通用，可 break
list.forEach(this::use);                                      // 最短，不可 break
```

## 版本兼容性

{{Compat java.util.ArrayList#forEach}}

## 参见

- {{Jref java.util.ArrayList#iterator}} —— 需要中途退出或边遍历边删时用它
- {{Jref java.util.ArrayList#replaceAll}} —— 遍历的目的如果是「改每个元素」，用它更直接
- {{Jref java.util.ArrayList#removeIf}} —— 遍历的目的如果是「筛掉一部分」，用它
