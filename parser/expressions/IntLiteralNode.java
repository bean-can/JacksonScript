package parser.expressions;
import java.util.ArrayList;
import Tokenizer.Token;

public class IntLiteralNode extends LiteralNode {
    ArrayList<Token> FIRST = new ArrayList<Token>();
    ArrayList<Token> FOLLOW = new ArrayList<Token>();
    public IntLiteralNode(){
        FIRST.add(new Token("INT_LITERAL","0|[1-9][0-9]*"));
    }
}
