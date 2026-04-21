package Parser.statements;
import Parser.AstNode;
import Parser.Parser;
import Tokenizer.Token;
import Visitor.Visitor;
public class IfStatementNode extends StatementNode {
    public IfStatementNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("KW_IF","if"));
    }
    @Override
    public AstNode parse() {
        consume("KW_IF"); 
        consume("LPAREN"); 
        addChild(new ExpressionNode(parser).parse());
        consume("RPAREN"); 
        addChild(new BlockNode(parser).parse());
        while (parser.tokenIndex < parser.tokens.size() && parser.tokens.get(parser.tokenIndex).equals(new Token("KW_ELSEIF", "elseif"))) {
            consume("KW_ELSEIF"); 
            consume("LPAREN"); 
            addChild(new ExpressionNode(parser).parse());
            consume("RPAREN"); 
            addChild(new BlockNode(parser).parse());
        }
        if (parser.tokenIndex < parser.tokens.size() && parser.tokens.get(parser.tokenIndex).equals(new Token("KW_ELSE", "else"))) {
            consume("KW_ELSE"); 
            addChild(new BlockNode(parser).parse());
        }
        return this;
    }
    @Override
    public Object accept(Visitor visitor) {
        return visitor.visitIf(this);
    }
}
