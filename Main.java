public class Main {

    public static void main(String[] args) {

        Document pdf = DocumentFactory.createDocument("pdf");
        pdf.open();

        Document word = DocumentFactory.createDocument("word");
        word.open();
    }
}