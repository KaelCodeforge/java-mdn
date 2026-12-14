import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** ArrayList 最基本的一组：构造、增、取、改、查长度、清空。
 *  每个 section 自成一段，页面里的代码块能单独复制出来跑。 */
public class Basics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-default");
        ArrayList<String> empty = new ArrayList<String>();
        System.out.println("默认构造: size=" + empty.size() + "，isEmpty=" + empty.isEmpty());
        ArrayList<String> withCapacity = new ArrayList<String>(16);
        System.out.println("指定容量 16: size 仍然是 " + withCapacity.size());

        section("constructors-from-collection");
        List<String> fixed = Arrays.asList("丁", "戊");
        ArrayList<String> copied = new ArrayList<String>(fixed);
        copied.add("己");
        System.out.println("复制一份再追加: " + copied);
        System.out.println("来源不受影响，而且它不能 add: " + fixed);

        section("add-append");
        ArrayList<String> list = new ArrayList<String>();
        System.out.println("add 的返回值: " + list.add("甲"));
        list.add("乙");
        list.add("丙");
        System.out.println("依次追加三个: " + list);

        section("add-at");
        ArrayList<String> queue = new ArrayList<String>(Arrays.asList("甲", "乙", "丙"));
        queue.add(1, "插队");
        System.out.println("插到下标 1: " + queue);
        queue.add(queue.size(), "末尾");
        System.out.println("插到 size 位置 = 追加: " + queue);
        try {
            queue.add(99, "越界");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("index > size 时: " + e.getClass().getSimpleName());
        }

        section("addall-append");
        ArrayList<String> target = new ArrayList<String>(Arrays.asList("甲"));
        boolean changed = target.addAll(Arrays.asList("乙", "丙"));
        System.out.println("addAll 返回: " + changed + "，结果 " + target);
        System.out.println("传空集合也返回: " + target.addAll(new ArrayList<String>()));

        section("addall-at");
        ArrayList<String> mixed = new ArrayList<String>(Arrays.asList("甲", "乙"));
        mixed.addAll(1, Arrays.asList("X", "Y"));
        System.out.println("插到下标 1: " + mixed);

        section("get");
        ArrayList<String> fruits = new ArrayList<String>(Arrays.asList("苹果", "香蕉", "橘子"));
        System.out.println("get(0) = " + fruits.get(0));
        System.out.println("get(size - 1) = " + fruits.get(fruits.size() - 1));
        try {
            fruits.get(3);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("get(3) 越界: " + e.getClass().getSimpleName());
        }

        section("set");
        ArrayList<String> basket = new ArrayList<String>(Arrays.asList("苹果", "香蕉", "橘子"));
        System.out.println("set(1) 返回被换掉的那个: " + basket.set(1, "香蕉（熟）"));
        System.out.println("换完: " + basket);

        section("size");
        ArrayList<String> letters = new ArrayList<String>();
        System.out.println("空: size=" + letters.size());
        letters.add("a");
        letters.add("b");
        System.out.println("加两个: size=" + letters.size());
        letters.remove(0);
        System.out.println("删一个: size=" + letters.size());

        section("is-empty");
        ArrayList<String> box = new ArrayList<String>();
        System.out.println("刚造出来: " + box.isEmpty());
        box.add("东西");
        System.out.println("放了一个之后: " + box.isEmpty());
        box.clear();
        System.out.println("clear 之后: " + box.isEmpty());

        section("clear");
        ArrayList<Integer> nums = new ArrayList<Integer>(Arrays.asList(1, 2, 3));
        nums.clear();
        System.out.println("清空后: " + nums + "，size=" + nums.size());
        nums.add(9);
        System.out.println("还能接着用: " + nums);
    }
}
