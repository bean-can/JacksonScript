package parser.expressions;
import java.util.ArrayList;
import Tokenizer.Token;

public class StringLiteralNode extends LiteralNode {
    ArrayList<Token> FIRST = new ArrayList<Token>();
    ArrayList<Token> FOLLOW = new ArrayList<Token>();
    public StringLiteralNode(){
        FIRST.add(new Token("STRING_LITERAL","\"[^\"]*\""));
    }
    
}
