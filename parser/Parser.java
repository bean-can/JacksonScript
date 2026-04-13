package parser;
import java.util.ArrayList;
import Tokenizer.*;

public class Parser {
    public ArrayList<Token> tokens = Tokenizer.main(null);
    public int tokenIndex = 0;
    AstNode root = new ProgramNode(this);
    
    public AstNode parse() {
        return root.parse();
    }
}