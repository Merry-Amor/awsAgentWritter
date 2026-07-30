package sample.jackson;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.awt.*;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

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

        // システムで使用可能なフォントファミリー名の配列を取得
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        String[] fontNames = ge.getAvailableFontFamilyNames();

        JComboBox<String> fontCombo = new JComboBox<>(fontNames); // フォントリストのコンボボックスを作成

        SpinnerNumberModel fontSizeSpinnerModel = new SpinnerNumberModel(11, 11, 100, 1);
        JSpinner  fontSizeSpinner= new JSpinner(fontSizeSpinnerModel);

        JButton rubyButton = new JButton("ルビ"); // ルビボタンを追加
        JButton pointButton = new JButton("傍点"); // 傍点ボタンを追加

        JLabel textnumLabel = new JLabel("0文字");

        // タイトルパネルの配置
        JPanel titlePanel = new JPanel();
        titlePanel.add(titleLabel);
        titlePanel.add(titleText);

        // 本文メニューパネルの配置
        JPanel novelMenuPanel = new JPanel();
        novelMenuPanel.add(fontCombo);
        novelMenuPanel.add(fontSizeSpinner);
        novelMenuPanel.add(rubyButton);
        novelMenuPanel.add(pointButton);

        // 本文パネルの配置
        JPanel novelPanel = new JPanel(new BorderLayout());
        novelPanel.add(novelLabel, BorderLayout.NORTH);
        novelPanel.add(novelTextScrollPane1, BorderLayout.CENTER);

        // 本文末パネルの配置
        JPanel novelEndPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        novelEndPanel.add(textnumLabel);

        // 本文メニューと本文と本文末パネルをまとめるパネルを配置
        JPanel centerPanel = new JPanel(new BorderLayout());

        centerPanel.add(novelMenuPanel, BorderLayout.NORTH);
        centerPanel.add(novelPanel, BorderLayout.CENTER);
        centerPanel.add(novelEndPanel, BorderLayout.SOUTH);

        // フレームに配置
        frame.setLayout(new BorderLayout());

        frame.add(titlePanel, BorderLayout.NORTH);
        frame.add(centerPanel, BorderLayout.CENTER);

        JMenuBar menubar = new JMenuBar(); // メニューバーを作成
        JMenu newMenu = new JMenu("新規作成"); // メニューバーに「新規作成」を作成
        JMenu saveMenu = new JMenu("保存"); // メニューバーに「保存」を作成
        JMenu generateMenu = new JMenu("出力"); // メニューバーに「出力」を作成
        JMenu openMenu = new JMenu("開く"); // メニューバーに「開く」を作成

        JMenuItem updateMenuItem = new JMenuItem("上書き保存"); // 「保存」メニュー内に「上書き保存」を作成
        JMenuItem nameMenuItem = new JMenuItem("名前をつけて保存"); // 「保存」メニュー内に「名前をつけて保存」を作成
        JMenuItem configMenuItem = new JMenuItem("コンフィグ情報の保存"); // 「保存」メニュー内に「コンフィグ情報の保存」を作成

        menubar.add(newMenu); // メニューバーに「新規作成」を設置
        menubar.add(saveMenu); // メニューバーに「保存」を設置
        menubar.add(generateMenu); // メニューバーに「出力」を設置
        menubar.add(openMenu); // メニューバーに「開く」を設置

        saveMenu.add(updateMenuItem); // 「保存」メニュー内に「上書き保存」を設置
        saveMenu.add(nameMenuItem); // 「保存」メニュー内に「名前をつけて保存保存」を設置
        saveMenu.add(configMenuItem); // 「保存」メニュー内に「コンフィグ情報の保存」を設置

        frame.setJMenuBar(menubar); // メニューバーを設置

        frame.setVisible(true); // フレームを表示

        configMenuItem.addActionListener(e ->
            configSave(frame, fontCombo, fontSizeSpinner)
        );

        nameMenuItem.addActionListener(e ->
            nameSave(titleText, fontCombo, fontSizeSpinner, novelTextArea)
        );

        fontCombo.addActionListener(e ->
            updateFont(fontCombo, fontSizeSpinner, novelTextArea));

        fontSizeSpinner.addChangeListener(e ->
            updateFont(fontCombo, fontSizeSpinner, novelTextArea));

        novelTextArea.getDocument().addDocumentListener(new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                updateCount();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateCount();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                // JTextAreaでは呼ばれないので空でOK
            }

            private void updateCount() {
                textnumLabel.setText(
                    novelTextArea.getDocument().getLength() + "文字"
                );
            }
        });

    }

    private static void configSave(
        JFrame frame,
        JComboBox<String> fontCombo,
        JSpinner fontSizeSpinner
    ) {
        Dimension windowSize = frame.getSize();
        int x = frame.getX();
        int y = frame.getY();

    }

    private static void nameSave(
        JTextField titleText,
        JComboBox<String> fontCombo,
        JSpinner fontSizeSpinner,
        JTextArea novelTextArea
    ) {

    }

    private static void updateFont(
        JComboBox<String> fontCombo,
        JSpinner fontSizeSpinner,
        JTextArea novelTextArea) {

    String selectedFont = (String) fontCombo.getSelectedItem();
    int selectedFontSize = (Integer) fontSizeSpinner.getValue();

    if (selectedFont != null) {
        novelTextArea.setFont(
            new Font(selectedFont, Font.PLAIN, selectedFontSize)
        );
    }
}
}

public class configData {
    private Dimension windowSize;
    private int x;
    private int y;
    private String font;
    private int fontSize;
}