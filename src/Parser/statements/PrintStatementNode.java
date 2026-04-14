package Parser.statements;
import Parser.*;
import Tokenizer.*;

public class PrintStatementNode extends StatementNode {
    public PrintStatementNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("KW_PRINT", "print"));
    }
    @Override
    public AstNode parse() {
        consume("KW_PRINT"); 
        addChild(new ExpressionNode(parser).parse());
        consume("SEMICOLON"); 
        return this;
    }
}
