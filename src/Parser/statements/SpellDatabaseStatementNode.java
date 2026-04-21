package Parser.statements;
import Parser.*;
import Tokenizer.*;
import Visitor.Visitor;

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
@Override
    public Object accept(Visitor visitor) {
        return visitor.visitSpellDB(this);
    }
}
