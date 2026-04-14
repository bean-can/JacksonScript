package Parser.statements;
import Parser.*;
import Tokenizer.*;

public class ShowStatementNode extends StatementNode {
    public ShowStatementNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("KW_SHOW", "show"));
    }
    @Override
    public AstNode parse() {
        consume("KW_SHOW");
        consume("IDENTIFIER"); 
        consume("SEMICOLON"); 
        return this;
    }

}
