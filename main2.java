abstract class Objects {
    abstract void showshape();
    public void shape() {
        System.out.println("Hi, I'm from abstract class.");
    }
}

class Sphere extends Objects {
    void showshape() {
        System.out.println("Object type is shape.");
    }
}

class Cuboid extends Objects {
    void showshape() {
        System.out.println("Object type is cuboid.");
    }
}

class Prism extends Objects {
    void showshape() {
        System.out.println("Object type is prism.");
    }
}

class main2 {
    public static void main(String[] args) {
        Objects s = new Sphere();
        Objects c = new Cuboid();
        Objects p = new Prism();
        
        s.shape();
        s.showshape();

        c.shape();
        c.showshape();

        p.shape();
        p.showshape();
        
    }
}