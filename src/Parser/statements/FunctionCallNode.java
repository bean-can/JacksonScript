package Parser.statements;
import Parser.*;
import Tokenizer.*;
import Visitor.Visitor;

public class FunctionCallNode extends StatementNode {
    public FunctionCallNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("LPAREN", "("));
    }
    @Override
    public AstNode parse() {
        consume("LPAREN"); 
        while (parser.tokenIndex < parser.tokens.size() && !parser.tokens.get(parser.tokenIndex).equals(new Token("RPAREN", ")"))) {
            addChild(new ExpressionNode(parser).parse());
            if (parser.tokens.get(parser.tokenIndex).equals(new Token("COMMA", ","))) {
                consume("COMMA"); 
            } else {
                break;
            }
        }
        consume("RPAREN");
        consume("SEMICOLON");
        return this;
    }
    @Override
    public Object accept(Visitor visitor) {
        return visitor.visitFunctionCall(this);
    }
}
