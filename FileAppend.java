import java.io.*;
class FileAppend {
    public static void main(String args[]) throws Exception {
        FileWriter fw = new FileWriter("sample.txt", true);
        fw.write("Java Programming Lab\n");
        fw.close();
        System.out.println("Text Appended");
    }
}
