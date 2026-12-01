import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * 課題 10-2 Slime クラス多態性単体テスト
 * 
 * @version (20220609)
 * @version (20261202) revised for strict output validation, narrow exception handling, and polymorphism check
 **/
public class SlimeTest {
    private PrintStream originalOut;
    private ByteArrayOutputStream bos;

    @BeforeEach
    void before() {
        originalOut = System.out;
        bos = new ByteArrayOutputStream();
        System.setOut(new PrintStream(bos));
    }

    @AfterEach
    void after() {
        System.setOut(originalOut);
    }

    /**
     * Slime.attack(Character) による Hero / Cleric 双方へのダメージ処理および出力検証
     */
    @Test
    public void testAttack() {
        // action
        Hero hr = new Hero("ソウタ", 80);
        Cleric clr = new Cleric("ミナ", 20, 15);
        Slime slm = new Slime('B');

        slm.attack(hr);
        slm.attack(clr);

        // 1. HP変化の検証
        assertEquals(75, hr.hp,
            "Slime.attack() による Hero の hp 変化（5ダメージ）が正しくありません!");
        assertEquals(15, clr.hp,
            "Slime.attack() による Cleric の hp 変化（5ダメージ）が正しくありません!");

        String rawOutput = bos.toString().replace("\r\n", "\n");

        // 2. 末尾改行のチェック
        assertTrue(rawOutput.endsWith("\n"),
            "Slime.attack() の出力末尾に改行がありません! print ではなく println を使用しているか確認してください。"
        );

        // 3. 行数チェック (2回攻撃 × 2行 = 全4行 + 末尾改行 = 要素数5)
        String[] prints = rawOutput.split("\n", -1);
        assertEquals(5, prints.length,
            "Slime.attack() の出力行数が不正です!（1回の攻撃につき2行の出力になっているか確認してください）"
        );

        // 4. 各行のメッセージ検証
        assertEquals("スライムBの攻撃！", prints[0], "1回目の攻撃（1行目）の出力メッセージが正しくありません!");
        assertEquals("5のダメージでHPが75になった", prints[1], "1回目の攻撃（2行目）の出力メッセージが正しくありません!");
        assertEquals("スライムBの攻撃！", prints[2], "2回目の攻撃（1行目）の出力メッセージが正しくありません!");
        assertEquals("5のダメージでHPが15になった", prints[3], "2回目の攻撃（2行目）の出力メッセージが正しくありません!");
    }

    /**
     * 多態性の設計検証（オーバーロードではなく attack(Character) のみが定義されているか）
     */
    @Test
    public void testAttackParameter() {
        // 1. attack(Hero) が定義されていないことを検証
        try {
            Slime.class.getMethod("attack", Hero.class);
            fail("Slimeクラスに attack(Hero 変数名) が定義されています! オーバーロードではなく Character 型で受け取るように変更してください。");
        } catch (NoSuchMethodException expected) {
            // 正常（定義されていない）
        }

        // 2. attack(Cleric) が定義されていないことを検証
        try {
            Slime.class.getMethod("attack", Cleric.class);
            fail("Slimeクラスに attack(Cleric 変数名) が定義されています! オーバーロードではなく Character 型で受け取るように変更してください。");
        } catch (NoSuchMethodException expected) {
            // 正常（定義されていない）
        }

        // 3. attack(Character) が定義されていることを検証
        try {
            Method m = Slime.class.getMethod("attack", Character.class);
            assertNotNull(m);
        } catch (NoSuchMethodException e) {
            fail("Slimeクラスの attack メソッドの引数型が Character になっていません!（attack(Character 変数名) にしてください）");
        }

        // 4. 任意の Character サブクラスに対しても多態性で攻撃できるか検証
        Character dummy = new Character() {
            @Override
            public void attack(Slime s) {
                // テスト用ダミーサブクラス
            }
        };
        dummy.name = "ダミー";
        dummy.hp = 50;

        Slime slm = new Slime('B');
        slm.attack(dummy);
        assertEquals(45, dummy.hp, "Character を継承した任意のサブクラスに対して Slime.attack() が正しく機能していません!");
    }
}
