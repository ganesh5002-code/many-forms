class Seven_Wonders {
    void lfa() {
        System.out.println("Location is: \n Famous for: ");
    }
}

class TajMahal extends Seven_Wonders {
    @Override
    void lfa() {
        System.out.println("Location of Taj Mahal is in India. \n Famous for being a white marble mausoleum built by Emperor Shah Jahan in memory of his wife, Mumtaz Mahal.");
    }
}

class Petra extends Seven_Wonders {
    @Override
    void lfa() {
        System.out.println("Location of Petra is in Jordan. \n Famous for being a historic city for rock-cut architecture carved into rose-red sandstone cliffs.");
    }
}

class Colosseum extends Seven_Wonders {
    @Override
    void lfa() {
        System.out.println("Location of Colosseum is in Italy. \n Famous for being a giant ancient Roman amphitheater in Rome built for public spectacles.");
    }
}

class Chichen_Itza extends Seven_Wonders {
    @Override
    void lfa() {
        System.out.println("Location of Chichen Itza is in Mexico. \n Famous for being a major Pre-Columbian Mayan City known for its stepped pyramid El Castillo.");
    }
}

class Machu_Picchu extends Seven_Wonders {
    @Override
    void lfa() {
        System.out.println("Location of Machu Picchu is in Peru. \n Famous for being a High-altitude 15th-century Inca citadel set in the Andes Mountains.");
    }
}

class Christ_the_Reedemer extends Seven_Wonders {
    @Override
    void lfa() {
        System.out.println("Location of Christ the Reedemer is in Brazil. \n Famous for being a Iconic Art Deco statue of Jesus overlooking Rio de Janeiro from Mount Corcovado.");
    }
}

class main3 {
    public static void main(String[] args) {
        Seven_Wonders w = new Seven_Wonders();
        TajMahal tj = new TajMahal();
        Petra p = new Petra();
        Colosseum c = new Colosseum();
        Chichen_Itza ci = new Chichen_Itza();
        Machu_Picchu mp = new Machu_Picchu();
        Christ_the_Reedemer ctr = new Christ_the_Reedemer();

        w.lfa();
        tj.lfa();
        p.lfa();
        c.lfa();
        ci.lfa();
        mp.lfa();
        ctr.lfa();
    }
}

