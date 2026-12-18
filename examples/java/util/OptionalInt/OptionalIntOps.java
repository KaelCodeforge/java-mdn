import java.util.NoSuchElementException;
import java.util.OptionalInt;
import java.util.function.IntSupplier;

/** OptionalInt 的成员示例：创建、判断、取值、默认值、异常与比较 */
public class OptionalIntOps {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("overview");
        OptionalInt port = OptionalInt.of(8080);
        System.out.println("有值: isPresent=" + port.isPresent() + "，getAsInt=" + port.getAsInt());
        OptionalInt missing = OptionalInt.empty();
        System.out.println("空值: isPresent=" + missing.isPresent() + "，orElse=" + missing.orElse(-1));
        final StringBuilder overviewSeen = new StringBuilder();
        port.ifPresent(v -> overviewSeen.append(v));
        missing.ifPresent(v -> overviewSeen.append("不该执行"));
        System.out.println("ifPresent 收到: " + overviewSeen);

        section("empty");
        OptionalInt emptyA = OptionalInt.empty();
        OptionalInt emptyB = OptionalInt.empty();
        System.out.println("isPresent: " + emptyA.isPresent());
        System.out.println("两个 empty 用 equals 比较: " + emptyA.equals(emptyB));
        String gotEmpty;
        try {
            gotEmpty = "getAsInt: " + emptyA.getAsInt();
        } catch (NoSuchElementException e) {
            gotEmpty = "getAsInt 抛 " + e.getClass().getSimpleName() + "，消息: " + e.getMessage();
        }
        System.out.println(gotEmpty);

        section("of");
        OptionalInt ofValue = OptionalInt.of(42);
        System.out.println("isPresent: " + ofValue.isPresent() + "，值: " + ofValue.getAsInt());
        OptionalInt zero = OptionalInt.of(0);
        System.out.println("0 也是「有值」: " + zero.isPresent() + "，getAsInt: " + zero.getAsInt());

        section("is-present");
        OptionalInt ispPresent = OptionalInt.of(7);
        OptionalInt ispAbsent = OptionalInt.empty();
        System.out.println("of(7).isPresent() -> " + ispPresent.isPresent());
        System.out.println("empty().isPresent() -> " + ispAbsent.isPresent());
        System.out.println("能安全取值吗: " + (ispPresent.isPresent() ? "可以" : "不可以"));

        section("get-as-int");
        OptionalInt getPresent = OptionalInt.of(13);
        System.out.println("有值: " + getPresent.getAsInt());
        OptionalInt getMissing = OptionalInt.empty();
        String gotGet;
        try {
            gotGet = "返回: " + getMissing.getAsInt();
        } catch (NoSuchElementException e) {
            gotGet = "空时抛 " + e.getClass().getName() + "，消息: " + e.getMessage();
        }
        System.out.println(gotGet);

        section("if-present");
        OptionalInt ifpPresent = OptionalInt.of(21);
        final StringBuilder ifpSeen = new StringBuilder();
        ifpPresent.ifPresent(v -> ifpSeen.append(v));
        System.out.println("有值: 回调收到 " + ifpSeen);
        OptionalInt ifpEmpty = OptionalInt.empty();
        ifpEmpty.ifPresent(v -> ifpSeen.append("不该执行"));
        System.out.println("空值: 回调后的内容仍是 " + ifpSeen);
        String ifpNullGot = "没有抛异常";
        try {
            ifpPresent.ifPresent(null);
        } catch (NullPointerException e) {
            ifpNullGot = "抛 " + e.getClass().getSimpleName();
        }
        System.out.println("有值时传 null consumer: " + ifpNullGot);
        String ifpEmptyNull = "没有抛异常";
        try {
            ifpEmpty.ifPresent(null);
        } catch (NullPointerException e) {
            ifpEmptyNull = "抛 " + e.getClass().getSimpleName();
        }
        System.out.println("空值时传 null consumer: " + ifpEmptyNull);

        section("or-else");
        OptionalInt orPresent = OptionalInt.of(7);
        OptionalInt orAbsent = OptionalInt.empty();
        System.out.println("有值: " + orPresent.orElse(0));
        System.out.println("空值: " + orAbsent.orElse(0));
        System.out.println("空值时换一个默认值: " + orAbsent.orElse(-1));

        section("or-else-get");
        final int[] ogCalls = {0};
        IntSupplier supplier = () -> {
            ogCalls[0]++;
            return -1;
        };
        OptionalInt ogPresent = OptionalInt.of(5);
        OptionalInt ogAbsent = OptionalInt.empty();
        int ogGotPresent = ogPresent.orElseGet(supplier);
        System.out.println("有值: 结果 " + ogGotPresent + "，supplier 调用 " + ogCalls[0] + " 次");
        int ogGotAbsent = ogAbsent.orElseGet(supplier);
        System.out.println("空值: 结果 " + ogGotAbsent + "，supplier 调用 " + ogCalls[0] + " 次");
        String ogGotNull;
        try {
            ogGotNull = "结果 " + ogAbsent.orElseGet(null);
        } catch (NullPointerException e) {
            ogGotNull = "空值传 null supplier 抛 " + e.getClass().getSimpleName();
        }
        System.out.println(ogGotNull);
        OptionalInt ogPresentNull = OptionalInt.of(8);
        String ogWithNull = "没有抛异常";
        try {
            ogWithNull = "结果 " + ogPresentNull.orElseGet(null);
        } catch (NullPointerException e) {
            ogWithNull = "抛 " + e.getClass().getSimpleName();
        }
        System.out.println("有值传 null supplier: " + ogWithNull);

        section("or-else-throw");
        OptionalInt otPresent = OptionalInt.of(9);
        System.out.println("有值: " + otPresent.orElseThrow(IllegalStateException::new));
        OptionalInt otAbsent = OptionalInt.empty();
        String otMsg;
        try {
            otAbsent.orElseThrow(() -> new IllegalStateException("缺少端口号"));
            otMsg = "没有抛异常";
        } catch (IllegalStateException e) {
            otMsg = "空值抛 " + e.getClass().getSimpleName() + "，消息: " + e.getMessage();
        }
        System.out.println(otMsg);
        String otNullMsg;
        try {
            otAbsent.orElseThrow(null);
            otNullMsg = "没有抛异常";
        } catch (NullPointerException e) {
            otNullMsg = "空值传 null supplier 抛 " + e.getClass().getSimpleName();
        }
        System.out.println(otNullMsg);

        section("equals");
        OptionalInt eqAbsent1 = OptionalInt.empty();
        OptionalInt eqAbsent2 = OptionalInt.empty();
        System.out.println("两个空值: " + eqAbsent1.equals(eqAbsent2));
        OptionalInt eqPresent1 = OptionalInt.of(42);
        OptionalInt eqPresent2 = OptionalInt.of(42);
        System.out.println("相同值: " + eqPresent1.equals(eqPresent2));
        System.out.println("不同值: " + eqPresent1.equals(OptionalInt.of(43)));
        System.out.println("有值与空值: " + eqPresent1.equals(eqAbsent1));
        System.out.println("值为 0 与空值: " + OptionalInt.of(0).equals(eqAbsent1));
        System.out.println("与其他类型: " + eqPresent1.equals(Integer.valueOf(42)));
        System.out.println("与 null: " + eqPresent1.equals(null));

        section("hash-code");
        OptionalInt hcPresent = OptionalInt.of(42);
        System.out.println("有值: " + hcPresent.hashCode() + "，与 Integer.hashCode(42) 相同: " + (hcPresent.hashCode() == Integer.hashCode(42)));
        System.out.println("相同值的两个实例哈希一致: " + (hcPresent.hashCode() == OptionalInt.of(42).hashCode()));
        OptionalInt hcAbsent = OptionalInt.empty();
        System.out.println("空值: " + hcAbsent.hashCode());

        section("to-string");
        OptionalInt tsPresent = OptionalInt.of(42);
        OptionalInt tsAbsent = OptionalInt.empty();
        System.out.println("有值: " + tsPresent);
        System.out.println("空值: " + tsAbsent);
        System.out.println("都不为空串: " + (!tsPresent.toString().isEmpty() && !tsAbsent.toString().isEmpty()));
        System.out.println("两者不同: " + !tsPresent.toString().equals(tsAbsent.toString()));
    }
}
