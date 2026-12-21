---
title: replaceAll()
compat: java.util.ArrayList#replaceAll
---

# replaceAll()

```java
public void replaceAll(java.util.function.UnaryOperator<E> operator)
```

## 描述

`ArrayList` 的 **`replaceAll`** 把每个元素都换成一个新值：传一个「旧值变新值」的函数，它就地改完整个列表。

和 `forEach` 的区别是：「我想改每个元素」这件事用 `replaceAll` 表达得更准确——它明确承诺把 `apply` 的返回值写回去。长度不变、顺序不变；函数返回 `null` 是允许的，那些位置就变成 `null`。`operator` 抛出的错误（`Error`）或运行时异常会传递给调用方。

`List.replaceAll` 的默认实现等价于：用 `list.listIterator()` 遍历，并对每个元素执行 `li.set(operator.apply(li.next()))`；如果列表的列表迭代器不支持 `set` 操作，则在替换第一个元素时抛出 `UnsupportedOperationException`。

## 参数

<dl class="api-list">
<dt><code>operator</code></dt>
<dd>要应用到每个元素上的操作（映射函数）：输入旧元素、输出新元素，类型必须相同（<code>UnaryOperator&lt;E&gt;</code>，不是 <code>Function</code>）。不能修改这个列表本身，否则抛 <code>ConcurrentModificationException</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 此列表不可修改 | `UnsupportedOperationException`（实现也可以在元素无法被替换、或通常不支持修改时抛出） |
| `operator` 为 `null` | `NullPointerException` |
| `operator` 的结果为 `null` 且此列表不允许 `null` 元素（可选行为） | `NullPointerException` |
| `operator` 自身抛出错误或运行时异常 | 原样传递给调用方 |

## 示例

**全部转大写**

<!-- doctest java/util/ArrayList/Iterate.java#replace-all -->
```java
ArrayList<String> lower = new ArrayList<String>(Arrays.asList("a", "b"));
lower.replaceAll(s -> s.toUpperCase());
System.out.println("全部转大写: " + lower);
// => 全部转大写: [A, B]
```
<!-- /doctest -->

lambda 里返回的是新字符串（`String` 不可变），原字符串对象并没有被改动。

**和 for 循环对比**

```java
for (int i = 0; i < list.size(); i++) {
    list.set(i, transform(list.get(i)));
}

// 等价，但意图更清楚
list.replaceAll(this::transform);
```

## 版本兼容性

{{Compat java.util.ArrayList#replaceAll}}

## 参见

- {{Jref java.util.ArrayList#set}} —— 只想换某一个位置
- {{Jref java.util.ArrayList#forEach}} —— 只读遍历，不写回
- {{Jref java.util.ArrayList#removeIf}} —— 反过来，按条件删
