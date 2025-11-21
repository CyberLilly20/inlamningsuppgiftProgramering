//Logik klass
public class TextCounter {
    private int antalRader = 0;
    private int antalTecken = 0;
    private int antalOrd = 0;
    private String längstaOrd = "";
    private boolean stop = false;

    public void läggTillRad(String ord) {
        if (ord == null) return;

        if (ord.equalsIgnoreCase("stop")) {
            stop = true;
            return;

        }
        antalRader++;
        antalTecken += ord.length();

        String[] ordLista = ord.trim().split("\\s+");
        for (String ordet : ordLista) {
            if (!ordet.isEmpty()) {
                antalOrd++;
                if (ordet.length() > längstaOrd.length()) {
                    längstaOrd = ordet;
                }
            }


        }


    }

    public boolean ärStop() {
        return stop;
    }

    public int getAntalRader() {
        return antalRader;
    }

    public int getAntalTecken() {
        return antalTecken;
    }

    public int getAntalOrd() {
        return antalOrd;
    }

    public String getLängstaOrd() {
        return längstaOrd.isEmpty() ? "***Inga ord inmatade!Du avslutade programmet direkt!***" : längstaOrd;
    }
}
