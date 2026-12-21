---
title: replaceAll()
compat: java.util.Vector#replaceAll
---

# replaceAll()

```java
public void replaceAll(java.util.function.UnaryOperator<E> operator)
```

## 描述

用给定运算符逐个转换元素，并用结果替换原元素。

等价于按顺序对每个元素调用 `element = operator.apply(element)`。`operator` 抛出的错误或运行时异常会原样转交给调用方；因为 `Vector` 是逐个位置就地写回的，异常发生前已处理过的元素已经被替换，而 `operator` 为 `null` 会在开始前就抛 `NullPointerException`，不会改动任何元素。

`List` 接口给出的默认实现等价于对当前 list 执行：

```java
final ListIterator<E> li = list.listIterator();
while (li.hasNext()) {
    li.set(operator.apply(li.next()));
}
```

如果 list 的 list-iterator 不支持 `set` 操作，那么在替换第一个元素时会抛出 `UnsupportedOperationException`。

## 参数

<dl class="api-list">
<dt><code>operator</code></dt>
<dd>作用于每个元素的替换运算符，接收旧元素并返回新元素；不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `operator` 为 `null` | `NullPointerException` |
| `operator` 的结果为 `null` 且此 list 不允许 `null` 元素（可选） | `NullPointerException` |
| 此 list 不可修改；实现也可能在元素无法替换或通常不支持修改时抛出 | `UnsupportedOperationException` |
| `operator` 自身抛出的错误或运行时异常 | 原样转交给调用方 |

## 示例

<!-- doctest java/util/Vector/VectorOps.java#replaceAll-basic -->
```java
Vector<String> v16 = new Vector<>(Arrays.asList("a", "b", "c"));
v16.replaceAll(s -> s.toUpperCase());
System.out.println("转大写后: " + v16);
// => 转大写后: [A, B, C]
UnaryOperator<String> addBang = s -> s + "!";
v16.replaceAll(addBang);
System.out.println("追加感叹号后: " + v16);
// => 追加感叹号后: [A!, B!, C!]
```
<!-- /doctest -->

<!-- doctest java/util/Vector/VectorOps.java#replaceAll-null -->
```java
try {
    v16.replaceAll(null);
} catch (NullPointerException e) {
    System.out.println("operator 为 null 抛: " + e.getClass().getSimpleName());
// => operator 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#replaceAll}}

## 参见

- {{Jref java.util.Vector#set}} —— 只替换指定下标的一个元素
- {{Jref java.util.Vector#sort}} —— 重排元素顺序
- {{Jref java.util.Vector#forEach}} —— 只读访问每个元素
- [`Vector`](../index.md) —— 这个类型的全部成员
