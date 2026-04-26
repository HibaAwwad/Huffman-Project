package com.example.algo2project;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.fxml.FXMLLoader;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        try {
            AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("Sample.fxml"));

            Scene scene = new Scene(root, 1300, 650);
            scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
            primaryStage.setScene(scene);
            primaryStage.show();
            primaryStage.setTitle("HUFFMAN PROJECT");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}






















//import javafx.scene.layout.HBox;
//import javafx.geometry.Pos;
//import javafx.geometry.Insets;
//import javafx.scene.control.Button;
//import javafx.scene.control.TableColumn;
//import javafx.scene.control.TableView;
//import javafx.scene.control.TextArea;
//import javafx.scene.control.TextField;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
//import javafx.scene.text.Font;
//
//import javax.swing.*;
//import java.io.*;
//import java.util.ArrayList;
//import java.util.PriorityQueue;
//import java.util.Stack;
//
//public class Main extends Application {
//    int[] countArr; // Array to Frequency count of each character
//    int allChars = 256;
//    int numOfChars; // in the inFile
//    int uniqueChars;
//
//    String inputName;
//    String outputPathC;
//    String outputPathD;
//
//    File inFile;
//    File outFile;
//    int buffer;
//    BufferedInputStream b1; //Used for reading the original file during compression
//    BufferedInputStream b2; //Used for reading the compressed (.huff) file during decompression
//    BufferedOutputStream a1; //Used for writing the compressed output during compression
//    BufferedOutputStream a2; //Used for writing the decompressed output during decompression
//    ArrayList<Boolean>[] aCoBool;// 2  aCoBool: Binary representation of Huffman codes
//    String[] ar; //Huffman codes for each character
//    int cc;
//
//    String header;
//    String statics;
//    int n;
//    String headerH;
//    ArrayList<Boolean> outBitStreem; // Compressed bit stream
//
//    // UI Components
//    private TextArea staticsArea;
//    private TableView<Data> tableView;
//    private TableColumn<Data, String> column1;
//    private TableColumn<Data, String> column2;
//    private TableColumn<Data, Integer> column3;
//    private TextArea textArea;
//
//    @Override
//    public void start(Stage primaryStage) {
//        // Initialize UI components
//        staticsArea = new TextArea();
//        tableView = new TableView<>();
//        column1 = new TableColumn<>("Char");
//        column2 = new TableColumn<>("Huff. Code");
//        column3 = new TableColumn<>("Repeat");
//        textArea = new TextArea();
//
//        AnchorPane root = new AnchorPane();
//        root.setPrefSize(1000, 700);
//        root.setStyle("-fx-background-color: #F2D1C8; -fx-border-color: white;");
//
//        // Image at top-left
//        ImageView imageView = new ImageView(new Image(getClass().getResourceAsStream("/img1.png")));
//        imageView.setFitWidth(200);
//        imageView.setFitHeight(200);
//        imageView.setLayoutX(10);
//        imageView.setLayoutY(10);
//
//        // Header TextField in center top
//        Text headerText = new Text("Encode And Decode Files Program");
//        headerText.setFont(Font.font("System Bold", 50));
//        headerText.setLayoutX(300);
//        headerText.setLayoutY(90);
//
//        // TextArea (top-right)
//        textArea.setLayoutX(300);
//        textArea.setLayoutY(110);
//        textArea.setPrefSize(700, 100);
//        textArea.setStyle("-fx-border-color: white;");
//
//        // TableView (middle)
//        tableView.setLayoutX(300);
//        tableView.setLayoutY(230);
//        tableView.setPrefSize(700, 330);
//        tableView.setStyle("-fx-border-color: white;");
//
//        column1.setPrefWidth(145);
//        column3.setPrefWidth(171);
//        column2.setPrefWidth(380);
//
//        tableView.getColumns().addAll(column1, column3, column2);
//
//        // HBox with buttons at bottom
//        Button selectButton = new Button("Select File");
//        Button encodeButton = new Button("Encode");
//        Button staticsButton = new Button("Statistics");
//        Button decodeButton = new Button("Decode");
//
//        // Styling for all buttons
//        for (Button btn : new Button[]{selectButton, encodeButton, staticsButton, decodeButton}) {
//            btn.setPrefSize(150, 40);
//            btn.setFont(Font.font("System Bold", 12));
//        }
//
//        // Button actions
//        selectButton.setOnAction(this::readFile);
//        encodeButton.setOnAction(event -> {
//            try {
//                compressF(event);
//            } catch (IOException ex) {
//                ex.printStackTrace();
//            }
//        });
//        staticsButton.setOnAction(this::writeStatics);
//        decodeButton.setOnAction(event -> {
//            try {
//                deComp(event);
//            } catch (IOException ex) {
//                ex.printStackTrace();
//            }
//        });
//
//        HBox buttonBox = new HBox(20);
//        buttonBox.getChildren().addAll(selectButton, encodeButton, staticsButton, decodeButton);
//        buttonBox.setAlignment(Pos.CENTER);
//        buttonBox.setLayoutX(300);
//        buttonBox.setLayoutY(580);
//        buttonBox.setPadding(new Insets(10, 0, 0, 0));
//
//        root.getChildren().addAll(imageView, headerText, textArea, tableView, buttonBox);
//
//        Scene scene = new Scene(root);
//        primaryStage.setScene(scene);
//        primaryStage.setWidth(1300);
//        primaryStage.setHeight(700);
//        primaryStage.setTitle("Huffman Project");
//        primaryStage.show();
//    }
//
//    void readFile(ActionEvent event) {
//        FileChooser file = new FileChooser();
//        file.setTitle("Choose a file to De/COMPRESS");
//        inFile = file.showOpenDialog(new Stage());
//
//        if (inFile == null) {
//            JOptionPane.showMessageDialog(null, "PLEASE ENTER FILE ");
//        } else {
//            inputName = inFile.getName();
//            textArea.setText("Selected file: " + inputName);
//        }
//    }
//
//    void compressF(ActionEvent event) throws IOException {
//        outputPathC = inFile.getPath().substring(0, inFile.getPath().lastIndexOf('.')) + ".huff";
//
//        if (inputName.substring(inputName.indexOf(".") + 1).equals("huff")) {
//            JOptionPane.showMessageDialog(null, "YOU CAN'T Comp a file with a .huff exe");
//            return;
//        }
//
//        buffer = 0;
//        b1 = new BufferedInputStream(new FileInputStream(inFile));
//        a1 = new BufferedOutputStream(new FileOutputStream(outputPathC));
//        countArr = new int[allChars];
//        numOfChars = 0;
//        uniqueChars = 0;
//
//        // Chars Counting
//        while (b1.available() != 0) {
//            byte[] ar = new byte[1];
//            b1.read(ar);
//            countArr[ar[0] & 0xFF]++;
//            numOfChars++;
//            if (countArr[ar[0] & 0xFF] == 1) {
//                uniqueChars++;
//            }
//        }
//        b1.close();
//
//        CharTree root = makeTree(countArr);
//        writeString(inputName.substring(inputName.indexOf(".") + 1));
//        writeInt(uniqueChars);
//        writeInt(numOfChars);
//        String x = printInorder(root);
//
//        for (int k = 0; k < x.length(); k++) {
//            if (x.charAt(k) == '1') {
//                writeBit(true);
//                cc++;
//                k++;
//                char q = x.charAt(k);
//                cc += 8;
//                byte b = (byte) q;
//                String aaa = String.format("%8s", Integer.toBinaryString(b & 0xFF)).replace(' ', '0');
//
//                for (int y = 0; y < aaa.length(); y++) {
//                    if (aaa.charAt(y) == '1') {
//                        writeBit(true);
//                    } else if (aaa.charAt(y) == '0') {
//                        writeBit(false);
//                    }
//                }
//            } else if (x.charAt(k) == '0') {
//                writeBit(false);
//                cc++;
//            }
//        }
//
//        boolean c1 = checkBit(cc);
//        ar = new String[allChars];
//        String s = "";
//        makeHuffCodes(root, ar, s);
//        aCoBool = new ArrayList[allChars];
//        stToBool(ar, aCoBool);
//
//        header = ("File Extention:" + inputName.substring(inputName.indexOf(".") + 1) + "\n");
//        header += ("Exisited chars -from the 256 chars in this file=" + uniqueChars + "\n");
//        header += ("All chars # = " + numOfChars + "\n");
//        header += ("Header key:" + x + "\n");
//
//        int headLength;
//        if (c1) {
//            headLength = (((cc + (8 - cc % 8)) / 8) + 8 + inputName.substring(inputName.indexOf(".") + 1).length());
//        } else {
//            headLength = (((cc) / 8) + 8 + inputName.substring(inputName.indexOf(".") + 1).length());
//        }
//
//        outBitStreem = new ArrayList<Boolean>();
//        b1 = new BufferedInputStream(new FileInputStream(inFile));
//        while (b1.available() != 0) {
//            byte[] nxt = new byte[1];
//            b1.read(nxt);
//            for (int i = 0; i < aCoBool[(nxt[0] & 0xFF)].size(); i++) {
//                outBitStreem.add(aCoBool[(nxt[0] & 0xFF)].get(i));
//            }
//        }
//
//        for (int i = 0; i < outBitStreem.size(); i++) {
//            writeBit(outBitStreem.get(i));
//        }
//
//        boolean v = checkBit(outBitStreem.size());
//        int outDataSize;
//        double ra;
//        if (v) {
//            outDataSize = (outBitStreem.size() + (8 - outBitStreem.size() % 8)) / 8;
//            ra = (headLength + outDataSize) * 100 / numOfChars;
//            statics = "header length: " + headLength + "(byte) \n out data size:" + outDataSize + "(byte)\n ";
//            statics += " compress ratio " + ra + "%  \n";
//        } else {
//            outDataSize = (outBitStreem.size()) / 8;
//            ra = (headLength + outDataSize) * 100 / numOfChars;
//            statics = "header length: " + headLength + "(byte) \n out data size:" + outDataSize + "(byte)\n ";
//            statics += " compress ratio " + ra + "%  \n";
//        }
//
//        a1.flush();
//        b1.close();
//        a1.close();
//
//        textArea.setText("File compressed successfully to: " + outputPathC);
//    }
//
//    private boolean checkBit(int cc2) throws IOException {
//        if (cc2 % 8 == 0) {
//            return false;
//        } else {
//            int j = (8 - (cc2 % 8));
//            for (int k = j; k > 0; k--) {
//                writeBit(false);
//            }
//            return true;
//        }
//    }
//
//    String printInorder(CharTree node) throws IOException {
//        Stack<CharTree> stk = new Stack<>();
//        stk.push(node);
//        headerH = "";
//
//        CharTree temp;
//        while (!stk.isEmpty()) {
//            temp = stk.pop();
//            if (temp.isLeaf()) {
//                headerH += "1";
//                headerH += temp.getC();
//            } else {
//                headerH += "0";
//            }
//
//            if (temp.getRight() != null) {
//                stk.push(temp.getRight());
//            }
//            if (temp.getLeft() != null) {
//                stk.push(temp.getLeft());
//            }
//        }
//        return headerH;
//    }
//
//    void writeStatics(ActionEvent event) {
//        try {
//            staticsArea.setText("File name: " + inputName + "\n");
//            staticsArea.appendText("InFile size: " + numOfChars + " (byte)\n");
//            try {
//                staticsArea.appendText(statics);
//
//                column1.setCellValueFactory(new PropertyValueFactory<>("c1"));
//                column3.setCellValueFactory(new PropertyValueFactory<>("c3"));
//                column2.setCellValueFactory(new PropertyValueFactory<>("c2"));
//                ObservableList<Data> data = FXCollections.observableArrayList();
//
//                for (int i = 0; i < allChars; i++) {
//                    if (countArr[i] != 0)
//                        data.add(new Data(Character.toString(((char) (i & 0xFF))), countArr[i], ar[i]));
//                }
//
//                tableView.setItems(data);
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        } catch (Exception e1) {
//            e1.printStackTrace();
//        }
//    }
//
//    private void makeHuffCodes(CharTree root, String[] ar, String s) {
//        if (!root.isLeaf()) {
//            if (root.left != null) {
//                makeHuffCodes(root.left, ar, s + '0');
//            }
//            makeHuffCodes(root.right, ar, s + '1');
//        } else {
//            ar[root.getC()] = s;
//        }
//    }
//
//    private CharTree makeTree(int[] countArr2) {
//        PriorityQueue<CharTree> pq = new PriorityQueue<CharTree>();
//        for (char i = 0; i < allChars; i++) {
//            if (countArr2[i] > 0)
//                pq.offer(new CharTree(i, countArr2[i]));
//        }
//
//        if (pq.size() == 1) {
//            CharTree right = pq.poll();
//            CharTree parent = new CharTree('\0', right.getFreq(), new CharTree('\0'), right);
//            pq.offer(parent);
//        }
//
//        while (pq.size() > 1) {
//            CharTree left = pq.poll();
//            CharTree right = pq.poll();
//            CharTree parent = new CharTree('\0', left.getFreq() + right.getFreq(), left, right);
//            pq.offer(parent);
//        }
//
//        return pq.poll();
//    }
//
//    public static void stToBool(String[] coSt, ArrayList<Boolean>[] aCoBool) {
//        for (int i = 0; i < coSt.length; i++) {
//            if (coSt[i] != null) {
//                aCoBool[i] = new ArrayList<Boolean>();
//                char[] ch = coSt[i].toCharArray();
//                for (int j = 0; j < ch.length; j++) {
//                    if (ch[j] == '1')
//                        aCoBool[i].add(true);
//                    else
//                        aCoBool[i].add(false);
//                }
//            }
//        }
//    }
//
//    void deComp(ActionEvent event) throws IOException {
//        b2 = new BufferedInputStream(new FileInputStream(inFile));
//
//        if (!inputName.substring(inputName.indexOf(".") + 1).equals("huff")) {
//            JOptionPane.showMessageDialog(null, "YOU CAN'T Deco a file with not .huf exe");
//            return;
//        }
//
//        outputPathD = inFile.getPath().substring(0, inFile.getPath().lastIndexOf('.')) + ".";
//        byte[] bytes = new byte[4];
//        byte[] finalDD = new byte[1];
//        boolean hSi = true;
//        int qq = 0;
//        CharTree ratoie = null;
//        int bitInH = 0;
//        int bytoe = 0;
//        boolean x = false;
//        boolean headaro = true;
//        boolean path = true;
//        boolean noc = true;
//        String hekoda = "";
//        int numOfOriginalChar = 0;
//        String kayto = "";
//        String kayto2 = "";
//        int numberOfCharaters = 0;
//
//        while (b2.available() != 0) {
//            if (path) {
//                outputPathD += (char) b2.read();
//                outputPathD += (char) b2.read();
//                outputPathD += (char) b2.read();
//                a2 = new BufferedOutputStream(new FileOutputStream(outputPathD));
//                path = false;
//            }
//
//            if (hSi) {
//                b2.read(bytes);
//                int e = readInt(bytes);
//                qq = e;
//                bitInH = qq * 10 - 1;
//                x = findClosestByte(bitInH);
//                if (x) {
//                    bytoe = (bitInH + (8 - bitInH % 8));
//                } else {
//                    bytoe = bitInH;
//                }
//                hSi = false;
//            }
//
//            if (noc) {
//                b2.read(bytes);
//                numberOfCharaters = readInt(bytes);
//                noc = false;
//            } else {
//                if (headaro) {
//                    byte[] ae = new byte[1];
//                    for (int i = 0; i < bytoe / 8; i++) {
//                        b2.read(ae);
//                        hekoda += String.format("%8s", Integer.toBinaryString(ae[0] & 0xFF)).replace(' ', '0');
//                    }
//                    numOfOriginalChar = hekoda.length() - bitInH;
//                    ratoie = reBuildTree(hekoda, numOfOriginalChar);
//                    headaro = false;
//                }
//
//                b2.read(finalDD);
//                kayto += String.format("%8s", Integer.toBinaryString(finalDD[0] & 0xFF)).replace(' ', '0');
//                kayto2 = kayto;
//                CharTree cu = ratoie;
//
//                for (int j = 0; j < kayto.length() && numberOfCharaters != 0; j++) {
//                    if (kayto.charAt(j) == '0') {
//                        cu = cu.getLeft();
//                    } else {
//                        cu = cu.getRight();
//                    }
//
//                    if (cu.left == null && cu.right == null) {
//                        a2.write(cu.getC());
//                        numberOfCharaters--;
//                        if (j + 1 <= kayto.length()) {
//                            kayto2 = kayto.substring(j + 1);
//                        }
//                        cu = ratoie;
//                    }
//                }
//
//                if (kayto2 != null) {
//                    kayto = kayto2;
//                }
//            }
//        }
//
//        JOptionPane.showMessageDialog(null, "DONE DECOMPRESS IN SAME LOCATION");
//        textArea.setText("File decompressed successfully to: " + outputPathD);
//        a2.flush();
//        b2.close();
//        a2.close();
//    }
//
//    private CharTree reBuildTree(String hekoda, int x) throws IOException {
//        CharTree root = new CharTree('\0');
//        String hekoda2 = "";
//
//        for (int i = 0; i < hekoda.length() - x; ) {
//            if (hekoda.charAt(i) == '0') {
//                hekoda2 += "0";
//                i++;
//            } else {
//                hekoda2 += "1";
//                i++;
//                if (i + 8 <= hekoda.length() - x) {
//                    int cc = Integer.parseInt(hekoda.substring(i, i + 8), 2);
//                    hekoda2 += (char) (cc & 0xFF);
//                    i = i + 8;
//                }
//            }
//        }
//
//        Stack<CharTree> stack = new Stack<>();
//        stack.push(root);
//
//        for (int i = 0; i < hekoda2.length(); i++) {
//            CharTree curr = new CharTree('\0');
//            if (!stack.isEmpty()) {
//                curr = stack.pop();
//            }
//
//            if (hekoda2.charAt(i) == '0') {
//                curr.setRight(new CharTree('\0'));
//                curr.setLeft(new CharTree('\0'));
//                stack.push(curr.getRight());
//                stack.push(curr.getLeft());
//            } else {
//                if (i + 1 <= hekoda2.length())
//                    curr.setC(hekoda2.charAt(i + 1));
//                i++;
//            }
//        }
//
//        return root;
//    }
//
//    protected int readInt(byte[] bytes) {
//        if (bytes != null) {
//            int value = 0;
//            value += (bytes[3] & 0x000000FF) << 24;
//            value += (bytes[2] & 0x000000FF) << 16;
//            value += (bytes[1] & 0x000000FF) << 8;
//            value += (bytes[0] & 0x000000FF);
//            return value;
//        }
//        return 0;
//    }
//
//    private boolean findClosestByte(int bitInH) {
//        if (bitInH % 8 == 0)
//            return false;
//        else {
//            return true;
//        }
//    }
//
//    public void writeString(String str) throws IOException {
//        for (int i = 0; i < str.length(); i++)
//            a1.write((byte) str.charAt(i));
//    }
//
//    public void writeInt(int ii) throws IOException {
//        for (int i = 0; i < 4; i++) {
//            a1.write((byte) ii);
//            ii >>= 8;
//        }
//    }
//
//    public void writeByte(byte b) throws IOException {
//        a1.write(b);
//    }
//
//    public void writeBit(boolean bit) throws IOException {
//        buffer <<= 1;
//        if (bit)
//            buffer |= 1;
//
//        n++;
//        if (n == 8) {
//            a1.write((byte) buffer);
//            buffer = 0;
//            n = 0;
//        }
//    }
//
//    void inOrder(CharTree node) {
//        if (node == null) {
//            return;
//        }
//        inOrder(node.left);
//        inOrder(node.right);
//    }
//
//    public static void main(String[] args) {
//        launch(args);
//    }
//}