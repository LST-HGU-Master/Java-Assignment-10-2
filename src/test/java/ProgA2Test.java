import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * 課題 10-2 (改訂版) ProgA2 メイン処理統合テスト
 * 
 * @version (20220605)
 * @version (20261202) revised for lifecycle management, safe main invocation, and strict 11-line output validation
 **/
public class ProgA2Test {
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
     * ProgA2.main() の実行結果・出力行数・各行メッセージ（全11行）の検証
     */
    @Test
    public void testMain() {
        ProgA2.main(new String[]{});

        String rawOutput = bos.toString().replace("\r\n", "\n");

        // 1. 末尾改行のチェック
        assertTrue(rawOutput.endsWith("\n"),
            "ProgA2.main() の出力末尾に改行がありません! 各行の出力直後に改行（println）を入れているか確認してください。"
        );

        // 2. 行数・余分な改行のチェック (全11行出力 + 末尾改行1個 = 要素数12)
        String[] prints = rawOutput.split("\n", -1);
        assertEquals(12, prints.length,
            "ProgA2.main() の出力行数が不正です!（全11行の出力になっているか、不要な改行が入っていないか確認してください）"
        );

        // 3. 各行のメッセージ検証
        assertEquals("勇者ソウタの攻撃！", prints[0], "1行目の出力メッセージが正しくありません!");
        assertEquals("スライムBに7ポイントのダメージをあたえた！", prints[1], "2行目の出力メッセージが正しくありません!");
        assertEquals("聖職者ミナの攻撃！", prints[2], "3行目の出力メッセージが正しくありません!");
        assertEquals("スライムBに4ポイントのダメージをあたえた！", prints[3], "4行目の出力メッセージが正しくありません!");
        assertEquals("スライムBの攻撃！", prints[4], "5行目の出力メッセージが正しくありません!");
        assertEquals("5のダメージでHPが95になった", prints[5], "6行目の出力メッセージが正しくありません!");
        assertEquals("スライムBの攻撃！", prints[6], "7行目の出力メッセージが正しくありません!");
        assertEquals("5のダメージでHPが25になった", prints[7], "8行目の出力メッセージが正しくありません!");
        assertEquals("スライムBは逃げ出した！(HP:7)", prints[8], "9行目の出力メッセージが正しくありません!");
        assertEquals("ミナは逃げ出した。", prints[9], "10行目の出力メッセージが正しくありません!");
        assertEquals("最終HPは25でした。", prints[10], "11行目（最終行）の出力メッセージが正しくありません!");
    }
}