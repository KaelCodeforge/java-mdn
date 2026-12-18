---
title: get()
compat: java.util.ArrayList#get
---

# get()

```java
public E get(int index)
```

## 描述

`ArrayList` 的 **`get`** 按下标取元素。这是它最擅长的操作：数组直接寻址，**常数时间**，跟列表有多长完全无关。

`LinkedList.get(i)` 要从头走 `i` 步，`ArrayList.get(i)` 一步到位——这就是 `ArrayList` 敢实现 `RandomAccess` 标记接口的底气。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要取的元素下标，取值 <code>0..size() - 1</code>。<strong>上界是 <code>size() - 1</code>，不是容量</strong>。</dd>
</dl>

## 返回值

返回该位置的元素引用。元素本身不做拷贝——`list.get(0)` 拿到的是同一个对象，改它的字段等于改列表里的那个。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index >= size()` | `IndexOutOfBoundsException` |

注意这是 `IndexOutOfBoundsException`，比数组的 `ArrayIndexOutOfBoundsException` 高一层，`catch` 的时候别写错。

## 示例

**按下标取**

<!-- doctest java/util/ArrayList/Basics.java#get -->
```java
ArrayList<String> fruits = new ArrayList<String>(Arrays.asList("苹果", "香蕉", "橘子"));
System.out.println("get(0) = " + fruits.get(0));
// => get(0) = 苹果
System.out.println("get(size - 1) = " + fruits.get(fruits.size() - 1));
// => get(size - 1) = 橘子
try {
    fruits.get(3);
} catch (IndexOutOfBoundsException e) {
    System.out.println("get(3) 越界: " + e.getClass().getSimpleName());
// => get(3) 越界: IndexOutOfBoundsException
}
```
<!-- /doctest -->

最后一个元素用 `get(size() - 1)` 取；越界时抛的是 `IndexOutOfBoundsException`。

**遍历时用它还是用迭代器**

```java
for (int i = 0; i < list.size(); i++) {
    System.out.println(list.get(i));
}
```

这段对 `ArrayList` 完全没问题（`get` 是常数时间），但对 `LinkedList` 就是 `O(n²)` 的灾难。想对实现类型不敏感，就写增强 `for` 循环或 `forEach`。

## 版本兼容性

{{Compat java.util.ArrayList#get}}

## 参见

- {{Jref java.util.ArrayList#set}} —— 按下标改，不是取
- {{Jref java.util.ArrayList#size}} —— 上界从这来
- {{Jref java.util.ArrayList#subList}} —— 一次取一段
- {{Jref java.util.ArrayList#iterator}} —— 顺序遍历时的标准写法
