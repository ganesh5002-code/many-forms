class HillStations {
    void location() {
        System.out.println("Location is: ");
    }
    void famousfor() {
        System.out.println("Famous for: ");
    }
}

class Manali extends HillStations {
    @Override
    void location() {
        System.out.println("The location for Manali Hillstation is in Himachal Pradesh.");
    }
    @Override
    void famousfor() {
        System.out.println("The Manali Hillstation is famous for Hadimba Temple and Adventure Sports.");
    }
}

class Mussorie extends HillStations {
    @Override
    void location() {
        System.out.println("The location for Mussorie Hillstation is in Uttarkhand.");
    }
    @Override
    void famousfor() {
        System.out.println("The Mussorie Hillstation is famous for education institutes.");
    }
}

class Gulmag extends HillStations {
    @Override
    void location() {
        System.out.println("The location for Gulmag Hillstation is in Jammu and Kashmir.");
    }
    @Override
    void famousfor() {
        System.out.println("The Gulmag Hillstation is famous for skiing.");
    }
}

class main {
    public static void main(String[] args) {
        HillStations h = new HillStations();
        HillStations m = new Manali();
        HillStations mu = new Mussorie();
        HillStations g = new Gulmag();

        h.location();
        h.famousfor();

        m.location();
        m.famousfor();

        mu.location();
        mu.famousfor();

        g.location();
        g.famousfor();
    }
}