import Parser.*;
import Visitor.ASTPrintVisitor;

import java.util.Scanner;
public class driver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the path to the file: ");
        String path = scanner.next();
        AstNode root = Parser.parse(path);
        if (root != null) root.print(0);
        System.out.println("Total statements parsed: " + ((Parser)root.parser).statementCount);
        System.out.println("Parsing completed with " + ((Parser)root.parser).errorCount + " error(s).");
        ASTPrintVisitor visitor = new ASTPrintVisitor();
        visitor.visit(root);
    }
}
