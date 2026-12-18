---
title: set()
compat: java.util.List#set
---

# set()

```java
public abstract E set(int index, E element)
```

## 描述

`List` 的 **`set(int, E)`** 用指定元素替换列表中指定下标处的元素，并返回被换下来的旧元素。

`set` 是可选操作：不可修改的列表会抛 `UnsupportedOperationException`；`Arrays.asList` 返回的固定长度列表支持 `set`。对 `LinkedList` 而言，定位下标本身需要线性时间。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要替换的位置，合法范围是 <code>0</code> 到 <code>size() - 1</code>。</dd>
<dt><code>element</code></dt>
<dd>要存放在该位置上的新元素。</dd>
</dl>

## 返回值

返回 `E`：**替换前**该下标处原有的元素（旧值）。调用之后列表长度不变。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 列表不支持 `set` 操作 | `UnsupportedOperationException` |
| 指定元素的类型不允许存入此列表 | `ClassCastException` |
| 指定元素为 `null` 而列表不允许 `null` 元素 | `NullPointerException` |
| 指定元素的某些属性不允许它存入此列表 | `IllegalArgumentException` |
| `index` 越界（`index < 0 || index >= size()`） | `IndexOutOfBoundsException` |

## 示例

**替换并取出旧值**

<!-- doctest java/util/List/ListMembersJob048.java#set-basic -->
```java
List<String> setList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
String old = setList.set(1, "B");
System.out.println("set(1, \"B\") 返回旧值 -> " + old + "，列表 -> " + setList);
// => set(1, "B") 返回旧值 -> b，列表 -> [a, B, c]
```
<!-- /doctest -->

**越界与不可修改列表**

<!-- doctest java/util/List/ListMembersJob048.java#set-exceptions -->
```java
List<String> setErr = new ArrayList<String>(Arrays.asList("a", "b"));
try {
    setErr.set(2, "c");
} catch (IndexOutOfBoundsException ex) {
    System.out.println("set(2, \"c\") -> " + ex.getClass().getSimpleName());
// => set(2, "c") -> IndexOutOfBoundsException
}
List<String> readOnlySet = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("a")));
try {
    readOnlySet.set(0, "b");
} catch (UnsupportedOperationException ex) {
    System.out.println("不可变列表 set(0, \"b\") -> " + ex.getClass().getSimpleName());
// => 不可变列表 set(0, "b") -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#set}}

## 参见

- {{Jref java.util.List#get}} —— 取出指定位置的元素
- {{Jref java.util.List#add-int-T}} —— 在指定位置插入，后面的元素右移
- {{Jref java.util.List#replaceAll}} —— 对每个元素就地套用函数替换
- [`List`](../index.md) —— 这个类型的全部成员
