package Generics.wildcards;

import java.util.ArrayList;
import java.util.List;

//wildcard with upper bound
public class second {

    void main() {
        List<VSCODE> vscodes = new ArrayList<>();
        vscodes.add(new VSCODE());
        vscodes.add(new VSCODE());
        write(vscodes);

    }

    static void write(List<? extends IDE> values) {
        for (Object obj : values) {
            System.out.println(values.getClass().getName());
        }

    }

}

class IDE {

    void use() {
        System.out.println("IDE using");
    }

    void close() {
        System.out.println("Closing IDE");
    }
}

class VSCODE extends IDE {

    void code() {
        System.out.println("Coding in VS Code");
    }
}
