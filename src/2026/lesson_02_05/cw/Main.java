
class Main{
    public static void main(String[] args) {
        Flamey fl1 = new Flamey("Flamey 167", 67);
        Squishy sq1 = new Squishy("Squishy 222", 76);
        Splashy sp1 = new Splashy("Splashy 999", 13);

        sq1.ability3(fl1);
        sp1.ability3(sp1);
    }
}