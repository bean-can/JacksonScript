package Parser.statements;
import Parser.*;
import Tokenizer.*;
import Visitor.Visitor;

public class VariableAssignTailNode extends StatementNode {
    public VariableAssignTailNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("OP_ASSIGN", "="));
    }
    @Override
public AstNode parse() {
    String op = parser.tokens.get(parser.tokenIndex).getTokenName();
    if (op.equals("OP_ASSIGN") || op.equals("OP_PLUS_ASSIGN") || op.equals("OP_MINUS_ASSIGN")) {
        parser.tokenIndex++;
    } else {
        parser.errorCount++;
        System.err.println("Syntax error: expected assignment operator but got " + op);
    }
    addChild(new ExpressionNode(parser).parse());
    consume("SEMICOLON");
    return this;
}
@Override
    public Object accept(Visitor visitor) {
        return visitor.visitVariableAssign(this);
    }
}
