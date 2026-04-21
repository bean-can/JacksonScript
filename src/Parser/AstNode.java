package Parser;
import java.util.ArrayList;
import Tokenizer.Token;
import Visitor.Visitor;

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
    public void print(int depth) {
    System.out.println(" ".repeat(depth * 2) + getClass().getSimpleName());
    for (AstNode child : children) {
        if (child != null) child.print(depth + 1);
    }
}
    public AstNode parse() {
        while (true) {
            if (parser.tokenIndex >= parser.tokens.size()) return this;
            Token current = parser.tokens.get(parser.tokenIndex);
            if (getFIRST().contains(current)) {
                AstNode child = createChild();
                addChild(child);
                AstNode result = child.parse();
                if (result == null) return null;
            } else if (getFOLLOW().contains(current)) {
                return this;
            } else {
                parser.errorCount++;
                System.err.println("Syntax error: unexpected token " + current.getTokenName());
                return null;
            }
        }
    }
    protected void consume(String expectedType) {
        if (parser.tokenIndex >= parser.tokens.size()) {
            parser.errorCount++;
            System.err.println("Syntax error: expected " + expectedType + " but reached end of input");
        }
        Token current = parser.tokens.get(parser.tokenIndex);
        if (!current.getTokenName().equals(expectedType)) {
            parser.errorCount++;
            System.err.println("Syntax error: expected " + expectedType + " but got " + current.getTokenName());
        }
        parser.tokenIndex++;
    }
    public abstract Object accept(Visitor visitor);
}