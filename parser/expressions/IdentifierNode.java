package parser.expressions;
import java.util.ArrayList;
import Tokenizer.Token;

public class IdentifierNode extends ExpressionNode {
    ArrayList<Token> FIRST = new ArrayList<Token>();
    ArrayList<Token> FOLLOW = new ArrayList<Token>();
    public IdentifierNode(){
        FIRST.add(new Token("IDENTIFIER","[a-zA-Z][a-zA-Z0-9]*"));
    }
}
