package Parser.statements;
import Parser.*;
import Tokenizer.*;

public class WhileStatementNode extends StatementNode {
    public WhileStatementNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("KW_WHILE", "while"));
    }

    @Override
public AstNode parse() {
    consume("KW_WHILE");
    consume("LPAREN");
    addChild(new ExpressionNode(parser).parse());
    consume("RPAREN");
    addChild(new BlockNode(parser).parse());
    return this;
}
}
