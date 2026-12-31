package Generics.anotherOne;

public class first {

    void main() {
        Data d1 = new PostgreSQL();
        d1.ConnectionBuild();
        d1.ConnectionFailed();
        PostgreSQL p1 = new PostgreSQL();
        p1.buildFailed();
        p1.ConnectionBuild();
        //List<Data> datas = new ArrayList();
    }

}

abstract class Data {

    void ConnectionBuild() {
        System.out.println("Connection build successful");
    }

    void ConnectionFailed() {
        System.out.println("Connection failed");
    }

    abstract void Connect();
}

class PostgreSQL extends Data {

    @Override
    public void Connect() {
        System.out.println("Connected to PostgreSQL");
    }

    void buildFailed() {
        System.out.println("Build failed");
    }
}

class MYSQL extends Data {

    @Override
    public void Connect() {
        System.out.println("Connected to MYSQL Workbench");
    }

}
