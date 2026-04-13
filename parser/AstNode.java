package parser;
import java.util.ArrayList;
import Tokenizer.Token;

public abstract class AstNode {
    protected ArrayList<Token> FIRST = new ArrayList<Token>();
    protected ArrayList<Token> FOLLOW = new ArrayList<Token>();
    public ArrayList<Token> getFIRST() {return FIRST;}
    public ArrayList<Token> getFOLLOW() {return FOLLOW;}
    public abstract AstNode createChild();
    public Parser parser;
    public ArrayList<AstNode> children = new ArrayList<AstNode>();
    
    public AstNode(Parser parser){
        this.parser = parser;
    }
    
    public void addChild(AstNode child) {
        children.add(child);
    }
    
    public AstNode parse() {
        while (true) {
            if (parser.tokenIndex >= parser.tokens.size()) return this;
            Token current = parser.tokens.get(parser.tokenIndex);
            if (getFIRST().contains(current)) {
                AstNode child = createChild();
                addChild(child);
                child.parse();
                parser.tokenIndex++;
            } else if (getFOLLOW().contains(current)) {
                return this;
            } else {
                System.err.println("Syntax error: unexpected token " + current.getTokenName());
                return null;
            }
        }
    }
}