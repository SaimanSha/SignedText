
public class Main {
    public static void main(String[] args) {
        SignedText st1 = new SignedText("", "Wong");
        System.out.println(st1.getSignature());
        SignedText st2 = new SignedText("henri", "dubois");
        System.out.println(st2.getSignature());
        SignedText st3 = new SignedText("GRACE", "LOPEZ");
        System.out.println(st3.getSignature());
        SignedText st4 = new SignedText("", "FOX");
        System.out.println(st4.getSignature());
        String text = "Dear";
        System.out.println(st4.addSignature(text));
        text = "Best wishesFOX";
        System.out.println(st4.addSignature(text));
        text = "FOXThanks";
        System.out.println(st4.addSignature(text));
        text = "G-LOPEZHello";
        System.out.println(st3.addSignature(text));
    }
}
