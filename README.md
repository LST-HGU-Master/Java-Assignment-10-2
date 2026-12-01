# 課題 10-2: 多態性

### 課題の説明
課題10-1で使用した`Slime`クラスは、引数の型が`Hero`になっているため勇者にしか攻撃できない。
そこで`Hero`クラスと`Cleric`クラスがともに`Character`クラスを継承していること（多態性）を利用し、`Slime`クラスの`attack`メソッドの引数の型を変更して、勇者と聖職者の両方に攻撃できるようにしなさい。

変更後、`ProgA2.main()`を実行し、実行例と同じ結果になることを確認しなさい。

---
#### 【修正対象と提出ファイル】

| ファイル名 | 扱い | 内容・注意事項 |
| :--- | :--- | :--- |
| `Slime.java` | **編集・提出対象** | `attack` メソッドの引数の型を `Hero` から **`Character`** に変更し、処理内の変数名等も適切に修正する。<br>※ダメージ量（`5`）および出力メッセージの形式は変更しないこと。 |
| `Hero.java`<br>`Cleric.java` | **提出対象** | 課題 10-1で作成したクラスを使用する（仕様変更は不要）。 |
| `Character.java`<br>`ProgA2.java` | **変更・提出不要** | テンプレートのコードをそのまま使用する。 |

> **ヒント**
> `Slime.attack` を 親クラスである `Character` 型を1つ受け取るように変更することで、両方のインスタンスを引数に渡せるようになります。

---

### 【ProgA2.java】 (変更・提出不要)
※ `Slime.attack()` を正しく修正するまではコンパイルエラー（型不一致）になります。

```java
public class ProgA2 {
    public static void main(String[] args) {
        Hero hr = new Hero("ソウタ", 100);
        Cleric clr = new Cleric("ミナ", 30, 4);
        Slime slm = new Slime('B');
        hr.attack(slm);
        clr.attack(slm);
        slm.attack(hr);
        slm.attack(clr);
        slm.run();
        clr.run();
    }
}
```

### ProgA2.main()の実行例
※ `Slime`の初期HPが`18` の場合（`18 - 7 - 4 = 7`）

```
勇者ソウタの攻撃！
スライムBに7ポイントのダメージをあたえた！
聖職者ミナの攻撃！
スライムBに4ポイントのダメージをあたえた！
スライムBの攻撃！
5のダメージでHPが95になった
スライムBの攻撃！
5のダメージでHPが25になった
スライムBは逃げ出した！(HP:7)
ミナは逃げ出した。
最終HPは25でした。
```
