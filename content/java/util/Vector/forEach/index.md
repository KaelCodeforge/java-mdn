---
title: forEach()
compat: java.util.Vector#forEach
---

# forEach()

```java
public void forEach(java.util.function.Consumer<? super E> action)
```

## 描述

`Vector.forEach(Consumer)` 对表中的每个元素依次执行指定动作，直到所有元素都处理完或动作抛出异常为止。

动作按迭代顺序执行，也就是按下标从 0 到 `size() - 1` 的顺序。动作抛出的异常会原样传给调用者。`Vector` 重写了 `Iterable` 的默认实现：遍历期间如果表被结构性修改（增加或删除元素），会在检测到之后抛出 `ConcurrentModificationException`。如果在动作里修改这个表，不要指望遍历继续按预期进行。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>要对每个元素执行的动作，不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的动作为 `null` | `NullPointerException` |
| 遍历期间 `Vector` 被结构性修改 | `ConcurrentModificationException` |

## 示例

<!-- doctest java/util/Vector/VectorJob017.java#forEach -->
```java
Vector<String> items = new Vector<String>(Arrays.asList("甲", "乙", "丙"));
StringBuilder sb = new StringBuilder();
items.forEach(item -> sb.append(item).append("-"));
System.out.println("按顺序遍历: " + sb);
// => 按顺序遍历: 甲-乙-丙-
try {
    items.forEach(null);
} catch (NullPointerException ex) {
    System.out.println("action 为 null: " + ex.getClass().getSimpleName());
// => action 为 null: NullPointerException
}
try {
    items.forEach(item -> items.add(item));
} catch (ConcurrentModificationException ex) {
    System.out.println("遍历时修改结构: " + ex.getClass().getSimpleName());
// => 遍历时修改结构: ConcurrentModificationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#forEach}}

## 参见

- {{Jref java.util.Vector#iterator}} —— 用迭代器逐个访问并可按条件删除
- {{Jref java.util.Vector#spliterator}} —— 并行遍历用的分割迭代器
- {{Jref java.util.Vector#replaceAll}} —— 用函数就地替换每个元素
- [`Vector`](../index.md) —— 这个类型的全部成员
