package parser.expressions;
import java.util.ArrayList;
import Tokenizer.Token;

public class BooleanLiteralNode extends LiteralNode {
    ArrayList<Token> FIRST = new ArrayList<Token>();
    ArrayList<Token> FOLLOW = new ArrayList<Token>();
    public BooleanLiteralNode(){
        FIRST.add(new Token("BOOLEAN_LITERAL","true|false"));
    }
}
