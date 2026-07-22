import java.awt.*;
import javax.swing.*;

class Main {
    public static void main(String[] args) {

        JFrame frame = new JFrame("AWsConnecterWritter"); // メインフレームの作成
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 閉じるボタンを押した時にアプリを終了する

        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize(); // モニタサイズを取得
        frame.setSize(
            (int)(screen.width * 0.6),
            (int)(screen.height * 0.8)
        ); // ウィンドウサイズを決定。モニタサイズに対して横は60%、縦は80%
        frame.setLocationRelativeTo(null); // 画面中央にウィンドウを表示

        JLabel titleLabel = new JLabel("タイトル");
        JTextField titleText = new JTextField(20); // タイトルを入力するテキストフィールドを作成

        JLabel novelLabel = new JLabel("本文");
        JTextArea novelTextArea = new JTextArea(); // 小説を書くテキストエリアを作成

        novelTextArea.setLineWrap(true); // 本文のテキストエリアの折り返しを有効化
        JScrollPane novelTextScrollPane1 = new JScrollPane(novelTextArea); // 本文のテキストエリアにスクロールバーを追加

        // 上部パネル（タイトル）の配置
        JPanel topPanel = new JPanel();
        topPanel.add(titleLabel);
        topPanel.add(titleText);

        // 中央パネル（本文）の配置
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(novelLabel, BorderLayout.NORTH);
        centerPanel.add(novelTextScrollPane1, BorderLayout.CENTER);

        // フレームに配置
        frame.setLayout(new BorderLayout());

        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(centerPanel, BorderLayout.CENTER);

        frame.setVisible(true); // フレームを表示
    }
}

