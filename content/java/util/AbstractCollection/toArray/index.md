---
title: toArray()
compat: java.util.AbstractCollection#toArray
---

# toArray()

```java
public Object[] toArray()
public T[] toArray(T[] array)
```

## 描述

把集合里的元素转成数组。两个重载都按迭代器返回元素的顺序，从下标 0 开始依次填入连续位置；`size()` 只被当作优化提示来估算数组长度，即使集合在迭代期间大小发生变化、或者迭代器实际返回的元素数与 `size()` 不一致，也保证返回包含全部元素的正确结果。

- **`toArray()`**：返回一个新分配的 `Object[]`，长度等于迭代器返回的元素个数。集合不保留对这个数组的引用，调用方可以随意修改它。
- **`toArray(T[] array)`**：返回数组的运行时类型与传入数组相同。如果集合的元素能放进传入的数组，就放进这个数组并把它返回（返回的是**同一个数组对象**）；否则新分配一个运行时类型与传入数组相同、长度等于迭代器返回元素个数的数组。如果传入数组比集合元素多，紧跟集合末尾之后的那一个元素会被置为 `null`（更后面的元素不受影响），利用这一点可以在确定集合不含 `null` 时顺便得知元素个数。

两个重载的默认实现都等价于“先把迭代器中的元素收集进一个 `ArrayList`，再调用 `list.toArray()` 或 `list.toArray(array)`”。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>用来存放元素的数组（仅 <code>toArray(T[])</code> 重载）。长度足够时元素直接存入并返回该数组；长度不够时只把它当作“需要返回什么运行时类型的数组”的模板，新分配数组返回。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `Object[]` 或 `T[]`，包含本集合的全部元素，顺序与迭代器返回元素的顺序一致。

- `toArray()` 每次调用都返回**新数组**，不会返回集合内部持有的数组；两个不同的结果数组不相等（`==` 为 `false`）。
- `toArray(T[])` 在传入数组长度足够时返回**传入的数组本身**（`result == array`），否则返回一个新数组（`result != array`）。`toArray(new Object[0])` 的功能与 `toArray()` 完全相同。
- 按 `Collection` 的约定，返回数组不指向任何内部存储；修改返回的数组不会影响集合。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 传入数组的运行时类型不是集合中每个元素运行时类型的父类（元素放不进该数组） | `ArrayStoreException` |
| 传入数组为 `null` | `NullPointerException` |

## 示例

**`toArray()`：新数组、顺序与迭代器一致**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#toArray-basic -->
```java
SimpleList<String> list = new SimpleList<String>();
list.addAll(Arrays.asList("甲", "乙", "丙"));
Object[] array = list.toArray();
System.out.println("长度: " + array.length + "，内容: " + Arrays.toString(array));
// => 长度: 3，内容: [甲, 乙, 丙]
array[0] = "改";
System.out.println("改返回的数组不影响集合: " + list);
// => 改返回的数组不影响集合: [甲, 乙, 丙]
System.out.println("每次调用都是新数组: " + (list.toArray() == list.toArray()));
// => 每次调用都是新数组: false
```
<!-- /doctest -->

**`size()` 只是优化提示**

`HintSize` 的 `size()` 故意只返回 1，但实际有三个元素；两个重载都能返回完整的三个元素，传入长度 1 的数组时 typed 重载会另分配一个新数组：

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#toArray-hint -->
```java
HintSize<String> lying = new HintSize<String>(Arrays.asList("甲", "乙", "丙"));
System.out.println("size() 只报 " + lying.size() + "，toArray() 长度却是 " + lying.toArray().length);
// => size() 只报 1，toArray() 长度却是 3
String[] one = new String[1];
String[] result = lying.toArray(one);
System.out.println("传入长度 1 的数组，得到新数组: " + (result != one) + "，内容: " + Arrays.toString(result));
// => 传入长度 1 的数组，得到新数组: true，内容: [甲, 乙, 丙]
```
<!-- /doctest -->

**`toArray(T[])`：传入数组的复用与末尾置空**

传入数组长度富余时返回的是原数组本身，紧跟在集合末尾之后的位置被置为 `null`，更后面的位置保持原样：

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#toArray-typed -->
```java
SimpleList<String> list = new SimpleList<String>();
list.addAll(Arrays.asList("甲", "乙"));
String[] fresh = list.toArray(new String[0]);
System.out.println("new String[0]: 长度 " + fresh.length + "，内容 " + Arrays.toString(fresh));
// => new String[0]: 长度 2，内容 [甲, 乙]
String[] exact = new String[2];
System.out.println("长度刚好时返回原数组: " + (list.toArray(exact) == exact) + "，内容: " + Arrays.toString(exact));
// => 长度刚好时返回原数组: true，内容: [甲, 乙]
String[] roomy = new String[4];
Arrays.fill(roomy, "占位");
String[] same = list.toArray(roomy);
System.out.println("长度富余时返回原数组: " + (same == roomy) + "，内容: " + Arrays.toString(same));
// => 长度富余时返回原数组: true，内容: [甲, 乙, null, 占位]
```
<!-- /doctest -->

**类型不匹配与 `null` 数组**

<!-- doctest java/util/AbstractCollection/AbstractCollectionBasics.java#toArray-typed-errors -->
```java
SimpleList<Integer> numbers = new SimpleList<Integer>();
numbers.add(1);
try {
    numbers.toArray(new String[0]);
} catch (ArrayStoreException e) {
    System.out.println("元素类型不匹配抛: " + e.getClass().getSimpleName());
// => 元素类型不匹配抛: ArrayStoreException
}
try {
    numbers.toArray((String[]) null);
} catch (NullPointerException e) {
    System.out.println("数组为 null 抛: " + e.getClass().getSimpleName());
// => 数组为 null 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractCollection#toArray, java.util.AbstractCollection#toArray-T}}

## 参见

- {{Jref java.util.AbstractCollection#iterator}}：返回数组的元素来源与顺序依据
- {{Jref java.util.AbstractCollection#size}}：仅作为数组长度的优化提示
- [`AbstractCollection`](../index.md)：这个类型的全部成员
