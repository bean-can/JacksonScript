package Parser.statements;
import Parser.*;
import Tokenizer.*;
import Visitor.Visitor;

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
    @Override
    public Object accept(Visitor visitor) {
        return visitor.visitPrint(this);
    }
}
