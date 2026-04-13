package parser.expressions;
import java.util.ArrayList;
import Tokenizer.*;
import parser.*;

public class ExpressionNode extends AstNode {
    ArrayList<ExpressionNode> children = new ArrayList<ExpressionNode>();
    ArrayList<Token> FIRST = new ArrayList<Token>();
    ArrayList<Token> FOLLOW = new ArrayList<Token>();
    public ExpressionNode(Parser parser){
        super(parser);
    }
    @Override
    public AstNode createChild() {
        return null;
    }
}
