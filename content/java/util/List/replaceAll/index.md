---
title: replaceAll()
compat: java.util.List#replaceAll
---

# replaceAll()

`List` 的 **`replaceAll(UnaryOperator<E>)`** 对列表中的每个元素应用同一个函数，并用函数的结果就地替换原元素。

```java
public void replaceAll(java.util.function.UnaryOperator<E> operator)
```

## 参数

<dl class="api-list">
<dt><code>operator</code></dt>
<dd>要应用到每个元素上的函数，接收旧元素并返回用来替换它的新元素。</dd>
</dl>

## 返回值

没有返回值。

## 说明

默认实现等价于先用列表的 `listIterator()`，对每个元素调用 `li.set(operator.apply(li.next()))`。因此：

- 如果列表的列表迭代器不支持 `set` 操作，替换第一个元素时就会抛 `UnsupportedOperationException`；
- 函数本身抛出的错误或运行时异常会原样传递给调用方（此时列表可能已经被部分替换）；
- 默认实现在开头检查 `operator` 不为 `null`，传 `null` 会立刻抛 `NullPointerException`。

不需要函数依赖下标时，这种写法比手动循环 `list.set(i, op.apply(list.get(i)))` 更简洁；对 `LinkedList` 也更好，因为它是顺着迭代器线性走一遍，不会反复按下标查找。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表不可修改；实现也可以在某个元素无法替换或整体不支持修改时抛出 | `UnsupportedOperationException` |
| 指定的 `operator` 为 `null`；或函数返回 `null` 而列表不允许 `null` 元素（可选） | `NullPointerException` |

## 示例

**逐个替换与不可变列表**

<!-- doctest java/util/List/ListMembersJob048.java#replaceAll-basic -->
```java
List<String> replaceList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
replaceList.replaceAll(s -> s.toUpperCase());
System.out.println("replaceAll(转大写) -> " + replaceList);
// => replaceAll(转大写) -> [A, B, C]
List<Integer> numbers = new ArrayList<Integer>(Arrays.asList(1, 2, 3));
numbers.replaceAll(n -> n * 10);
System.out.println("replaceAll(每个乘 10) -> " + numbers);
// => replaceAll(每个乘 10) -> [10, 20, 30]
```
<!-- /doctest -->

**空函数与不可修改列表**

<!-- doctest java/util/List/ListMembersJob048.java#replaceAll-exceptions -->
```java
List<String> replaceErr = new ArrayList<String>(Arrays.asList("a", "b"));
try {
    replaceErr.replaceAll(null);
} catch (NullPointerException ex) {
    System.out.println("replaceAll(null) -> " + ex.getClass().getSimpleName());
// => replaceAll(null) -> NullPointerException
}
List<String> readOnlyReplace = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a")));
try {
    readOnlyReplace.replaceAll(s -> s + "!");
} catch (UnsupportedOperationException ex) {
    System.out.println("不可变列表 replaceAll -> " + ex.getClass().getSimpleName());
// => 不可变列表 replaceAll -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#replaceAll}}

## 参见

- {{Jref java.util.List#set}} —— 替换单个指定位置的元素
- {{Jref java.util.List#sort}} —— 另一个遍历并写回元素的默认方法
- [`java.util.function.UnaryOperator`](../function/UnaryOperator/index.md) —— 一元运算符函数式接口
- [`List`](../index.md) —— 这个类型的全部成员
