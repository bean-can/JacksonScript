package Parser.statements;
import Parser.*;
import Tokenizer.*;
import Visitor.Visitor;

public class BreakStatementNode extends StatementNode {
    public BreakStatementNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("KW_BREAK", "break"));
    }
    @Override
    public AstNode parse() {
        consume("KW_BREAK");
        consume("SEMICOLON");
        return this;
    }
    @Override
    public Object accept(Visitor visitor) {
        return visitor.visitBreak(this);
    }
}
