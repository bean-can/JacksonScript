package Parser.statements;

import Parser.*;
import Tokenizer.*;
import Visitor.Visitor;

public class IdentifierStartNode extends StatementNode {
    public IdentifierStartNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("IDENTIFIER", "[a-zA-Z][a-zA-Z0-9]*"));
    }
    @Override
public AstNode parse() {
    consume("IDENTIFIER");
    
    // handle dot access chain first
    while (parser.tokens.get(parser.tokenIndex).equals(new Token("DOT", ""))) {
        consume("DOT");
        consume("IDENTIFIER");
    }
    
    if (parser.tokens.get(parser.tokenIndex).equals(new Token("KW_move1", "")) ||
        parser.tokens.get(parser.tokenIndex).equals(new Token("KW_move2", "")) ||
        parser.tokens.get(parser.tokenIndex).equals(new Token("KW_move3", "")) ||
        parser.tokens.get(parser.tokenIndex).equals(new Token("KW_move4", ""))) {
        addChild(new MoveStatementTailNode(parser).parse());
    } else if (parser.tokens.get(parser.tokenIndex).equals(new Token("OP_ASSIGN", "")) ||
               parser.tokens.get(parser.tokenIndex).equals(new Token("OP_PLUS_ASSIGN", "")) ||
               parser.tokens.get(parser.tokenIndex).equals(new Token("OP_MINUS_ASSIGN", ""))) {
        addChild(new VariableAssignTailNode(parser).parse());
    } else if (parser.tokens.get(parser.tokenIndex).equals(new Token("LPAREN", ""))) {
        addChild(new FunctionCallNode(parser).parse());
    } else if (parser.tokens.get(parser.tokenIndex).equals(new Token("OP_INCREMENT", ""))) {
    consume("OP_INCREMENT");
    consume("SEMICOLON");
} else if (parser.tokens.get(parser.tokenIndex).equals(new Token("OP_DECREMENT", ""))) {
    consume("OP_DECREMENT");
    consume("SEMICOLON");
}
    
    return this;
}
@Override
    public Object accept(Visitor visitor) {
        return visitor.visitIdentifier(this);
    }
}