package Parser.statements;
import Parser.*;
import Tokenizer.*;
import Visitor.Visitor;
public class ForStatementNode extends StatementNode {
    public ForStatementNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("KW_FOR", "for"));
    }
    @Override
public AstNode parse() {
    consume("KW_FOR");
    consume("LPAREN");
    addChild(new VariableDeclarationNode(parser).parse());
    addChild(new ExpressionNode(parser).parse());
    consume("SEMICOLON");
    consume("IDENTIFIER");
    if (parser.tokens.get(parser.tokenIndex).equals(new Token("OP_INCREMENT", ""))) {
        consume("OP_INCREMENT");
    } else if (parser.tokens.get(parser.tokenIndex).equals(new Token("OP_DECREMENT", ""))) {
        consume("OP_DECREMENT");
    } else {
        parser.errorCount++;
        System.err.println("Expected '++' or '--' but found: " + parser.tokens.get(parser.tokenIndex));
    }
    consume("RPAREN");
    addChild(new BlockNode(parser).parse());
    return this;
}
    @Override
    public AstNode createChild() {
        return null;
    }
    @Override
    public Object accept(Visitor visitor) {
        return visitor.visitFor(this);
    }
}
