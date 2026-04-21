package Parser;
import Parser.statements.StatementNode;
import Tokenizer.Token;
import Visitor.Visitor;

public class ProgramNode extends AstNode {
    public ProgramNode(Parser parser){ 
        super(parser);
        FIRST.add(new Token("KW_POKEMON","Pokemon"));
        FIRST.add(new Token("KW_INT","int"));
        FIRST.add(new Token("KW_STRING","String"));
        FIRST.add(new Token("KW_BOOLEAN","Boolean"));
        FIRST.add(new Token("KW_FUNCTION","function"));
        FIRST.add(new Token("KW_IF","if"));
        FIRST.add(new Token("KW_WHILE","while"));
        FIRST.add(new Token("KW_FOR","for"));
        FIRST.add(new Token("KW_BREAK","break"));
        FIRST.add(new Token("KW_CONTINUE","continue"));
        FIRST.add(new Token("KW_RETURN","return"));
        FIRST.add(new Token("KW_PRINT","print"));
        FIRST.add(new Token("KW_SHOW","show"));
        FIRST.add(new Token("KW_SPELLDATABASE","spelldatabase"));
        FIRST.add(new Token("KW_move1","move1"));
        FIRST.add(new Token("KW_move2","move2"));
        FIRST.add(new Token("KW_move3","move3"));
        FIRST.add(new Token("KW_move4","move4"));
        FIRST.add(new Token("IDENTIFIER","[a-zA-Z][a-zA-Z0-9]*"));
    }
@Override
public AstNode parse() {
    while (parser.tokenIndex < parser.tokens.size()) {
        StatementNode stmt = new StatementNode(parser);
        AstNode child = stmt.createChild();
        if (child == null) {
            parser.errorCount++;
            System.err.println("Unexpected token at top level: " + 
                parser.tokens.get(parser.tokenIndex).getTokenName());
            break;
        }
        addChild(child.parse());
    }
    return this;
}
    @Override
    public AstNode createChild() {
        return new StatementNode(parser);
    }
    @Override
    public Object accept(Visitor visitor) {
        return visitor.visitProgram(this);
    }
}
