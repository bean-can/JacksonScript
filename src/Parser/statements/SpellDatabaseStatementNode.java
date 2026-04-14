package Parser.statements;
import Parser.*;
import Tokenizer.*;

public class SpellDatabaseStatementNode extends StatementNode {
    public SpellDatabaseStatementNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("KW_SPELLDATABASE", "spelldatabase"));
    }
    @Override
public AstNode parse() {
    consume("KW_SPELLDATABASE");
    consume("STRING_LITERAL");
    consume("SEMICOLON");
    return this;
}
}
