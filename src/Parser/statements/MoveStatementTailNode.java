package Parser.statements;
import Parser.*;
import Tokenizer.*;
import Visitor.Visitor;

public class MoveStatementTailNode extends StatementNode{

    public MoveStatementTailNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("KW_move1", "move1"));
        FIRST.add(new Token("KW_move2", "move2"));
        FIRST.add(new Token("KW_move3", "move3"));
        FIRST.add(new Token("KW_move4", "move4"));
    }
    @Override
    public AstNode parse() {
        if (parser.tokens.get(parser.tokenIndex).equals(new Token("KW_move1", "move1"))) {
            consume("KW_move1");
        } else if (parser.tokens.get(parser.tokenIndex).equals(new Token("KW_move2", "move2"))) {
            consume("KW_move2");
        } else if (parser.tokens.get(parser.tokenIndex).equals(new Token("KW_move3", "move3"))) {
            consume("KW_move3");
        } else if (parser.tokens.get(parser.tokenIndex).equals(new Token("KW_move4", "move4"))) {
            consume("KW_move4");
        } else {
            parser.errorCount++;
            System.err.println("Expected move statement but found: " + parser.tokens.get(parser.tokenIndex));
        }
        consume("IDENTIFIER"); 
        consume("SEMICOLON");
        return this;
    }
    @Override
    public Object accept(Visitor visitor) {
        return visitor.visitMove(this);
    }
}
