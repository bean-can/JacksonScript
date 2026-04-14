package Parser;
import java.util.ArrayList;
import Tokenizer.*;

public class Parser {
    public ArrayList<Token> tokens;
    public int tokenIndex = 0;
    public int errorCount = 0;
    public int statementCount = 0;
    public Parser(String path) {
        tokens = Tokenizer.main(new String[]{path});
    }
    
    public static AstNode parse(String path) {
        Parser parser = new Parser(path);
        // print all tokens
        for (Token t : parser.tokens) {
            System.out.println(t.getTokenName() + " : " + t.getRegex());
        }
        AstNode root = new ProgramNode(parser);
        System.out.println("\nStarting parser...\n");
        return root.parse();
    }
}