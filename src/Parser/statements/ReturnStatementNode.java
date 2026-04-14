package Parser.statements;
import Parser.*;
import Tokenizer.*;

public class ReturnStatementNode extends StatementNode {
    public ReturnStatementNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("KW_RETURN", "return"));
    }
    @Override
    public AstNode parse() {
        consume("KW_RETURN"); // Consume the 'return' token
        if (parser.tokenIndex < parser.tokens.size() && !parser.tokens.get(parser.tokenIndex).equals(new Token("SEMICOLON", ";"))) {
            addChild(new ExpressionNode(parser).parse());
        }
        consume("SEMICOLON"); // Consume the ';' token
        return this;
    }
}
