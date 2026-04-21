package Parser.statements;
import Parser.*;
import Tokenizer.*;
import Visitor.Visitor;

public class ContinueStatementNode extends StatementNode {
    public ContinueStatementNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("KW_CONTINUE", "continue"));
    }
    @Override
    public AstNode parse() {
        consume("KW_CONTINUE");
        consume("SEMICOLON"); 
        return this;
    }
    @Override
    public Object accept(Visitor visitor) {
        return visitor.visitContinue(this);
    }
}
