import java.util.function.BooleanSupplier;

/** BooleanSupplier：不接收参数、每次调用返回一个 boolean 的供应者。 */
public class BooleanSupplierBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("intro");
        BooleanSupplier alwaysTrue = () -> true;
        System.out.println("alwaysTrue.getAsBoolean(): " + alwaysTrue.getAsBoolean());
        System.out.println("再调一次仍是: " + alwaysTrue.getAsBoolean());

        section("get-as-boolean-constants");
        BooleanSupplier yes = () -> true;
        BooleanSupplier no = () -> false;
        System.out.println("yes -> " + yes.getAsBoolean());
        System.out.println("no -> " + no.getAsBoolean());

        section("get-as-boolean-stateful");
        BooleanSupplier toggle = new BooleanSupplier() {
            private boolean state;

            @Override
            public boolean getAsBoolean() {
                state = !state;
                return state;
            }
        };
        System.out.println("toggle 连续四次: " + toggle.getAsBoolean() + ", "
                + toggle.getAsBoolean() + ", " + toggle.getAsBoolean() + ", " + toggle.getAsBoolean());

        section("get-as-boolean-loop");
        final int[] attempts = {0};
        BooleanSupplier thirdTry = new BooleanSupplier() {
            @Override
            public boolean getAsBoolean() {
                attempts[0]++;
                return attempts[0] == 3;
            }
        };
        int loops = 0;
        while (!thirdTry.getAsBoolean()) {
            loops++;
        }
        System.out.println("返回 true 前循环了: " + loops + " 次，共调用 " + attempts[0] + " 次");

        section("get-as-boolean-capture");
        String text = "";
        BooleanSupplier isBlank = () -> text.trim().isEmpty();
        System.out.println("捕获外部变量 text 判空 -> " + isBlank.getAsBoolean());

        section("get-as-boolean-exception");
        BooleanSupplier broken = () -> {
            throw new IllegalStateException("supplier 内部出错");
        };
        try {
            broken.getAsBoolean();
        } catch (IllegalStateException e) {
            System.out.println("实现抛出的异常原样传给调用方 -> "
                    + e.getClass().getName() + ": " + e.getMessage());
        }
    }
}
